package com.eclipsesource.mmv8.debug;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.Platform;
import com.eclipsesource.mmv8.Releasable;
import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;
import com.eclipsesource.mmv8.V8Object;
import com.eclipsesource.mmv8.V8Value;
import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class V8DebugServer {
    private static final String DEBUG_BREAK_HANDLER = "__j2v8_debug_handler";
    public static String DEBUG_OBJECT_NAME = "__j2v8_Debug";
    private static final String HEADER_EMBEDDING_HOST = "Embedding-Host: ";
    private static final String HEADER_PROTOCOL_VERSION = "Protocol-Version: ";
    private static final String HEADER_TYPE = "Type: ";
    private static final String HEADER_V8_VERSION = "V8-Version: ";
    private static final String J2V8_VERSION = "4.0.0";
    private static final String MAKE_BREAK_EVENT = "__j2v8_MakeBreakEvent";
    private static final String MAKE_COMPILE_EVENT = "__j2v8_MakeCompileEvent";
    private static final int PROTOCOL_BUFFER_SIZE = 4096;
    private static final Charset PROTOCOL_CHARSET;
    private static final byte[] PROTOCOL_CONTENT_LENGTH_BYTES;
    private static final String PROTOCOL_CONTENT_LENGTH_HEADER = "Content-Length:";
    private static final String PROTOCOL_EOL = "\r\n";
    private static final byte[] PROTOCOL_EOL_BYTES;
    private static final String PROTOCOL_VERSION = "1";
    private static final String SET_LISTENER = "setListener";
    private static final String V8_DEBUG_OBJECT = "Debug";
    private static final String V8_VERSION = "4.10.253";
    private Socket client;
    private V8Object debugObject;
    private V8Object runningStateDcp;
    private V8 runtime;
    private ServerSocket server;
    private V8Object stoppedStateDcp;
    private boolean waitForConnection;
    private Object clientLock = new Object();
    private boolean traceCommunication = false;
    private List<String> requests = new LinkedList();

    public class ClientLoop implements Runnable {
        private int from;

        private ClientLoop() {
        }

        private int indexOf(byte[] bArr, byte[] bArr2, int i16, int i17) {
            int length = bArr.length;
            while (i16 < i17) {
                for (int i18 = 0; i18 <= length; i18++) {
                    if (i18 == length) {
                        return i16;
                    }
                    int i19 = i16 + i18;
                    if (i19 >= i17 || bArr2[i19] != bArr[i18]) {
                        break;
                    }
                }
                i16++;
            }
            return -1;
        }

        private byte[] join(byte[] bArr, byte[] bArr2, int i16, int i17) {
            byte[] bArr3 = new byte[bArr.length + i17];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, i16, bArr3, bArr.length, i17);
            return bArr3;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[PHI: r8
  0x0032: PHI (r8v3 int) = (r8v2 int), (r8v7 int) binds: [B:10:0x0029, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void processClientRequests() throws java.io.IOException, java.lang.NumberFormatException {
            /*
                r11 = this;
                r0 = 0
                byte[] r1 = new byte[r0]
                r2 = 4096(0x1000, float:5.74E-42)
                byte[] r2 = new byte[r2]
                com.eclipsesource.mmv8.debug.V8DebugServer r3 = com.eclipsesource.mmv8.debug.V8DebugServer.this
                java.lang.Object r3 = com.eclipsesource.mmv8.debug.V8DebugServer.access$700(r3)
                monitor-enter(r3)
                com.eclipsesource.mmv8.debug.V8DebugServer r4 = com.eclipsesource.mmv8.debug.V8DebugServer.this     // Catch: java.lang.Throwable -> L8a
                java.net.Socket r4 = com.eclipsesource.mmv8.debug.V8DebugServer.access$800(r4)     // Catch: java.lang.Throwable -> L8a
                java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L8a
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L8a
                r3 = -1
                r5 = r0
                r6 = r5
                r7 = r1
                r8 = r3
            L1e:
                int r9 = 4096 - r5
                int r9 = r4.read(r2, r5, r9)
                if (r9 <= 0) goto L89
                int r9 = r9 + r5
                r11.from = r0
            L29:
                if (r8 >= 0) goto L32
                int r8 = r11.readContentLength(r2, r9)
                if (r8 >= 0) goto L32
                goto L79
            L32:
                if (r6 != 0) goto L3b
                boolean r6 = r11.skipToolInfo(r2, r9)
                if (r6 != 0) goto L3b
                goto L79
            L3b:
                int r5 = r7.length
                int r5 = r8 - r5
                int r10 = r11.from
                int r10 = r9 - r10
                int r5 = java.lang.Math.min(r5, r10)
                int r10 = r11.from
                byte[] r7 = r11.join(r7, r2, r10, r5)
                int r10 = r11.from
                int r10 = r10 + r5
                r11.from = r10
                int r5 = r7.length
                if (r5 != r8) goto L75
                java.lang.String r5 = new java.lang.String
                java.nio.charset.Charset r6 = com.eclipsesource.mmv8.debug.V8DebugServer.access$1100()
                r5.<init>(r7, r6)
                com.eclipsesource.mmv8.debug.V8DebugServer r6 = com.eclipsesource.mmv8.debug.V8DebugServer.this
                java.util.List r10 = com.eclipsesource.mmv8.debug.V8DebugServer.access$1200(r6)
                monitor-enter(r10)
                com.eclipsesource.mmv8.debug.V8DebugServer r6 = com.eclipsesource.mmv8.debug.V8DebugServer.this     // Catch: java.lang.Throwable -> L72
                java.util.List r6 = com.eclipsesource.mmv8.debug.V8DebugServer.access$1200(r6)     // Catch: java.lang.Throwable -> L72
                r6.add(r5)     // Catch: java.lang.Throwable -> L72
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L72
                r6 = r0
                r7 = r1
                r8 = r3
                goto L75
            L72:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L72
                throw r0
            L75:
                int r5 = r11.from
                if (r5 < r9) goto L29
            L79:
                int r5 = r11.from
                if (r5 >= r9) goto L87
                int r10 = r9 - r5
                java.lang.System.arraycopy(r2, r5, r2, r0, r10)
                int r5 = r11.from
                int r5 = r9 - r5
                goto L1e
            L87:
                r5 = r0
                goto L1e
            L89:
                return
            L8a:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L8a
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.mmv8.debug.V8DebugServer.ClientLoop.processClientRequests():void");
        }

        private int readContentLength(byte[] bArr, int i16) throws NumberFormatException, IOException {
            int length;
            int iIndexOf;
            int iIndexOf2 = indexOf(V8DebugServer.PROTOCOL_CONTENT_LENGTH_BYTES, bArr, this.from, i16);
            if (iIndexOf2 < 0 || (iIndexOf = indexOf(V8DebugServer.PROTOCOL_EOL_BYTES, bArr, (length = iIndexOf2 + V8DebugServer.PROTOCOL_CONTENT_LENGTH_BYTES.length), i16)) < 0) {
                return -1;
            }
            String str = new String(bArr, length, iIndexOf - length, V8DebugServer.PROTOCOL_CHARSET);
            try {
                int i17 = Integer.parseInt(str.trim());
                this.from = iIndexOf + V8DebugServer.PROTOCOL_EOL_BYTES.length;
                return i17;
            } catch (Exception unused) {
                throw new IOException("Invalid content length header: '" + str + "' in message" + new String(bArr, V8DebugServer.PROTOCOL_CHARSET));
            }
        }

        private boolean skipToolInfo(byte[] bArr, int i16) {
            int iIndexOf = indexOf(V8DebugServer.PROTOCOL_EOL_BYTES, bArr, this.from, i16);
            if (iIndexOf < 0) {
                return false;
            }
            this.from = iIndexOf + V8DebugServer.PROTOCOL_EOL_BYTES.length;
            return true;
        }

        private void startHandshake() {
            V8DebugServer.this.sendMessage("V8-Version: 4.10.253\r\nProtocol-Version: 1\r\nEmbedding-Host: j2v8 4.0.0\r\nType: connect\r\n", "");
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            while (true) {
                try {
                    Socket socketAccept = V8DebugServer.this.server.accept();
                    socketAccept.setTcpNoDelay(true);
                    synchronized (V8DebugServer.this.clientLock) {
                        V8DebugServer.this.client = socketAccept;
                        V8DebugServer.this.waitForConnection = false;
                        V8DebugServer.this.clientLock.notifyAll();
                    }
                    startHandshake();
                    processClientRequests();
                } catch (Exception e16) {
                    synchronized (V8DebugServer.this.clientLock) {
                        if (V8DebugServer.this.client != null) {
                            try {
                                V8DebugServer.this.client.close();
                            } catch (IOException unused) {
                            }
                            V8DebugServer.this.client = null;
                        }
                        V8DebugServer.this.logError(e16);
                    }
                }
            }
        }
    }

    public class EventHandler implements JavaVoidCallback {
        private EventHandler() {
        }

        private void safeRelease(Releasable releasable) {
            if (releasable != null) {
                releasable.release();
            }
        }

        @Override // com.eclipsesource.mmv8.JavaVoidCallback
        public void invoke(V8Object v8Object, V8Array v8Array) throws Throwable {
            Releasable releasable;
            if (v8Array == null || v8Array.isUndefined()) {
                return;
            }
            V8Object v8Object2 = null;
            try {
                int integer = v8Array.getInteger(0);
                V8Object object = v8Array.getObject(1);
                try {
                    V8Object object2 = v8Array.getObject(2);
                    if (V8DebugServer.this.traceCommunication) {
                        String str = Platform.UNKNOWN;
                        switch (integer) {
                            case 1:
                                str = "Break";
                                break;
                            case 2:
                                str = "Exception";
                                break;
                            case 3:
                                str = "NewFunction";
                                break;
                            case 4:
                                str = "BeforeCompile";
                                break;
                            case 5:
                                str = "AfterCompile";
                                break;
                            case 6:
                                str = "CompileError";
                                break;
                            case 7:
                                str = "PromiseEvent";
                                break;
                            case 8:
                                str = "AsyncTaskEvent";
                                break;
                        }
                        System.out.println("V8 has emmitted an event of type ".concat(str));
                    }
                    if (!V8DebugServer.this.isConnected()) {
                        safeRelease(object);
                        safeRelease(object2);
                        return;
                    }
                    if (integer == 1) {
                        V8DebugServer.this.enterBreakLoop(object, object2);
                    } else if (integer == 5 || integer == 6) {
                        V8DebugServer.this.sendCompileEvent(object2);
                    }
                    safeRelease(object);
                    safeRelease(object2);
                } catch (Exception e16) {
                    e = e16;
                    releasable = null;
                    v8Object2 = object;
                    try {
                        V8DebugServer.this.logError(e);
                        safeRelease(v8Object2);
                        safeRelease(releasable);
                    } catch (Throwable th6) {
                        th = th6;
                        safeRelease(v8Object2);
                        safeRelease(releasable);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    releasable = null;
                    v8Object2 = object;
                    safeRelease(v8Object2);
                    safeRelease(releasable);
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
                releasable = null;
            } catch (Throwable th8) {
                th = th8;
                releasable = null;
            }
        }
    }

    static {
        Charset charsetForName = Charset.forName(rv.f32703b);
        PROTOCOL_CHARSET = charsetForName;
        PROTOCOL_EOL_BYTES = "\r\n".getBytes(charsetForName);
        PROTOCOL_CONTENT_LENGTH_BYTES = PROTOCOL_CONTENT_LENGTH_HEADER.getBytes(charsetForName);
    }

    public V8DebugServer(V8 v86, int i16, boolean z16) {
        this.runtime = v86;
        this.waitForConnection = z16;
        V8Object object = v86.getObject(DEBUG_OBJECT_NAME);
        if (object == null) {
            System.err.println("Cannot initialize debugger server - global debug object not found.");
            return;
        }
        try {
            this.debugObject = object.getObject(V8_DEBUG_OBJECT);
            object.release();
            v86.executeVoidScript("(function() {\n " + DEBUG_OBJECT_NAME + ".Debug. __j2v8_MakeBreakEvent = function (break_id,breakpoints_hit) {\n  return new " + DEBUG_OBJECT_NAME + ".BreakEvent(break_id,breakpoints_hit);\n }\n " + DEBUG_OBJECT_NAME + ".Debug. __j2v8_MakeCompileEvent = function(script,type) {\n  var scripts = " + DEBUG_OBJECT_NAME + ".Debug.scripts()\n  for (var i in scripts) {\n   if (scripts[i].id == script.id()) {\n     return new " + DEBUG_OBJECT_NAME + ".CompileEvent(scripts[i], type);\n   }\n  }\n  return {toJSONProtocol: function() {return ''}}\n }\n})()");
            try {
                this.server = new ServerSocket(i16);
            } catch (Exception e16) {
                logError(e16);
            }
        } catch (Throwable th6) {
            object.release();
            throw th6;
        }
    }

    public static void configureV8ForDebugging() {
        try {
            V8.setFlags("-expose-debug-as=" + DEBUG_OBJECT_NAME);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterBreakLoop(V8Object v8Object, V8Object v8Object2) {
        V8Object v8ObjectExecuteObjectFunction;
        try {
            V8Array v8Array = new V8Array(this.runtime);
            try {
                v8Array.push(false);
                this.stoppedStateDcp = v8Object.executeObjectFunction("debugCommandProcessor", v8Array);
                v8Array.release();
                int integer = v8Object.getInteger("break_id");
                V8Array array = v8Object2.getArray("break_points_hit_");
                V8Array v8Array2 = new V8Array(this.runtime);
                try {
                    v8Array2.push(integer);
                    v8Array2.push((V8Value) array);
                    v8ObjectExecuteObjectFunction = this.debugObject.executeObjectFunction(MAKE_BREAK_EVENT, v8Array2);
                    try {
                        String strExecuteStringFunction = v8ObjectExecuteObjectFunction.executeStringFunction("toJSONProtocol", null);
                        if (this.traceCommunication) {
                            System.out.println("Sending event (Break):\n" + strExecuteStringFunction);
                        }
                        sendJson(strExecuteStringFunction);
                        v8Array2.release();
                        array.release();
                        v8ObjectExecuteObjectFunction.release();
                        while (isConnected() && !this.stoppedStateDcp.executeBooleanFunction("isRunning", null)) {
                            try {
                                processRequests(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        v8Array2.release();
                        array.release();
                        if (v8ObjectExecuteObjectFunction != null) {
                            v8ObjectExecuteObjectFunction.release();
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    v8ObjectExecuteObjectFunction = null;
                }
            } catch (Throwable th8) {
                v8Array.release();
                throw th8;
            }
        } finally {
            this.stoppedStateDcp.release();
            this.stoppedStateDcp = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isConnected() {
        boolean z16;
        Socket socket;
        synchronized (this.clientLock) {
            z16 = (this.server == null || (socket = this.client) == null || !socket.isConnected()) ? false : true;
        }
        return z16;
    }

    private void processRequest(String str) {
        if (this.traceCommunication) {
            System.out.println("Got message: \n" + str.substring(0, Math.min(str.length(), 1000)));
        }
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push(str);
        V8Object v8Object = this.stoppedStateDcp;
        if (v8Object == null) {
            v8Object = this.runningStateDcp;
        }
        String string = v8Object.executeFunction("processDebugJSONRequest", v8Array).toString();
        if (this.stoppedStateDcp == null && string.contains("\"running\":false")) {
            string = string.replace("\"running\":false", "\"running\":true").replace("\"success\":true", "\"success\":false").replace("{\"", "{\"message\":\"Client requested suspension is not supported on J2V8.\",\"");
            v8Object.add("running_", true);
        }
        if (this.traceCommunication) {
            System.out.println("Returning response: \n" + string.substring(0, Math.min(string.length(), 1000)));
        }
        sendJson(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCompileEvent(V8Object v8Object) throws Throwable {
        V8Object v8ObjectExecuteObjectFunction;
        if (isConnected()) {
            int integer = v8Object.getInteger("type_");
            V8Object object = v8Object.getObject("script_");
            V8Array v8Array = new V8Array(this.runtime);
            V8Object v8Object2 = null;
            try {
                v8Array.push((V8Value) object);
                v8Array.push(integer);
                v8ObjectExecuteObjectFunction = this.debugObject.executeObjectFunction(MAKE_COMPILE_EVENT, v8Array);
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                String strExecuteStringFunction = v8ObjectExecuteObjectFunction.executeStringFunction("toJSONProtocol", null);
                if (this.traceCommunication) {
                    System.out.println("Sending event (CompileEvent):\n" + strExecuteStringFunction.substring(0, Math.min(strExecuteStringFunction.length(), 1000)));
                }
                if (strExecuteStringFunction.length() > 0) {
                    sendJson(strExecuteStringFunction);
                }
                v8Array.release();
                object.release();
                v8ObjectExecuteObjectFunction.release();
            } catch (Throwable th7) {
                th = th7;
                v8Object2 = v8ObjectExecuteObjectFunction;
                v8Array.release();
                object.release();
                if (v8Object2 != null) {
                    v8Object2.release();
                }
                throw th;
            }
        }
    }

    private void sendJson(String str) {
        sendMessage("", str.replace("\\/", "/"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(String str, String str2) {
        synchronized (this.clientLock) {
            if (!isConnected()) {
                throw new IOException("There is no connected client.");
            }
            Charset charset = PROTOCOL_CHARSET;
            byte[] bytes = str2.getBytes(charset);
            this.client.getOutputStream().write((str + PROTOCOL_CONTENT_LENGTH_HEADER + Integer.toString(bytes.length) + "\r\n\r\n").getBytes(charset));
            if (bytes.length > 0) {
                this.client.getOutputStream().write(bytes);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.eclipsesource.mmv8.debug.V8DebugServer$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.eclipsesource.mmv8.V8Value] */
    /* JADX WARN: Type inference failed for: r1v4 */
    private void setupEventHandler() throws Throwable {
        V8Array v8Array;
        ?? r16 = 0;
        V8Array v8ArrayPush = null;
        this.debugObject.registerJavaMethod(new EventHandler(), DEBUG_BREAK_HANDLER);
        try {
            V8Function v8Function = (V8Function) this.debugObject.getObject(DEBUG_BREAK_HANDLER);
            try {
                v8ArrayPush = new V8Array(this.runtime).push((V8Value) v8Function);
                this.debugObject.executeFunction(SET_LISTENER, v8ArrayPush);
                if (v8Function != null && !v8Function.isReleased()) {
                    v8Function.release();
                }
                if (v8ArrayPush == null || v8ArrayPush.isReleased()) {
                    return;
                }
                v8ArrayPush.release();
            } catch (Throwable th6) {
                th = th6;
                V8Array v8Array2 = v8ArrayPush;
                r16 = v8Function;
                v8Array = v8Array2;
                if (r16 != 0 && !r16.isReleased()) {
                    r16.release();
                }
                if (v8Array != null && !v8Array.isReleased()) {
                    v8Array.release();
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            v8Array = null;
        }
    }

    public int getPort() {
        ServerSocket serverSocket = this.server;
        if (serverSocket == null || !serverSocket.isBound()) {
            return -1;
        }
        return this.server.getLocalPort();
    }

    public void logError(Throwable th6) {
        th6.getClass();
    }

    public void processRequests(long j16) throws InterruptedException {
        String[] strArr;
        if (this.server == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            synchronized (this.requests) {
                List<String> list = this.requests;
                strArr = (String[]) list.toArray(new String[list.size()]);
                this.requests.clear();
            }
            for (String str : strArr) {
                try {
                    processRequest(str);
                } catch (Exception e16) {
                    logError(e16);
                }
            }
            if (strArr.length <= 0) {
                if (j16 > 0) {
                    Thread.sleep(10L);
                }
                if (j16 <= 0 || jCurrentTimeMillis + j16 <= System.currentTimeMillis()) {
                    return;
                }
            }
        }
    }

    public void setTraceCommunication(boolean z16) {
        this.traceCommunication = z16;
    }

    public void start() throws Throwable {
        if (this.server == null) {
            return;
        }
        boolean z16 = this.waitForConnection;
        Thread thread = new Thread(new ClientLoop(), "J2V8 Debugger Server");
        thread.setDaemon(true);
        thread.start();
        setupEventHandler();
        this.runningStateDcp = this.runtime.executeObjectScript("(function() {return new " + DEBUG_OBJECT_NAME + ".DebugCommandProcessor(null, true)})()");
        if (z16) {
            synchronized (this.clientLock) {
                while (this.waitForConnection) {
                    try {
                        this.clientLock.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            try {
                processRequests(100L);
            } catch (InterruptedException unused2) {
            }
        }
    }

    public void stop() throws IOException {
        try {
            this.server.close();
            synchronized (this.clientLock) {
                Socket socket = this.client;
                if (socket != null) {
                    socket.close();
                    this.client = null;
                }
            }
        } catch (IOException e16) {
            logError(e16);
        }
        V8Object v8Object = this.runningStateDcp;
        if (v8Object != null) {
            v8Object.release();
            this.runningStateDcp = null;
        }
        V8Object v8Object2 = this.debugObject;
        if (v8Object2 != null) {
            v8Object2.release();
            this.debugObject = null;
        }
        V8Object v8Object3 = this.stoppedStateDcp;
        if (v8Object3 != null) {
            v8Object3.release();
            this.stoppedStateDcp = null;
        }
    }
}
