package com.eclipsesource.mmv8;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes8.dex */
class V8ContextWrapper implements InvocationHandler {
    private static final String TAG = "V8ContextWrapper";
    private final MultiContextV8 multiContextV8;
    private final V8Context proxy;
    private final V8ContextImpl v8ContextImpl;
    private final long v8ContextPtr;

    public final class V8ContextImpl extends V8Object implements V8Context {
        private final long ptr;

        public V8ContextImpl(long j16) {
            super(V8ContextWrapper.this.multiContextV8.getV8());
            this.objectHandle = this.f25625v8.getGlobalObject();
            this.ptr = j16;
        }

        private void shareObjectImpl(String str, V8Context v8Context, String str2) {
            checkReleased();
            this.f25625v8.checkThread();
            if (str == null || str.isEmpty() || v8Context == null) {
                return;
            }
            V8Object object = getObject(str);
            if (str2 != null && !str2.isEmpty()) {
                str = str2;
            }
            v8Context.add(str, object);
            object.release();
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void batchCompileAndGenCodeCacheForScripts(ArrayList<V8ScriptEvaluateRequest> arrayList, String str) {
            this.f25625v8.batchCompileAndGenCodeCacheForScripts(arrayList, str);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public Object batchExecuteScripts(ArrayList<V8ScriptEvaluateRequest> arrayList, String str, ExecuteDetails executeDetails) {
            return this.f25625v8.batchExecuteScripts(arrayList, str, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Array executeArrayScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeArrayScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public boolean executeBooleanScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeBooleanScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public String executeDebugScript(String str, String str2) {
            return this.f25625v8.executeDebugScript(str, str2);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public double executeDoubleScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeDoubleScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public Object executeFileScript(V8ScriptFileDescriptor v8ScriptFileDescriptor, String str, int i16, String str2, String str3, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeFileScript(v8ScriptFileDescriptor, str, i16, str2, str3, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public int executeIntegerScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeIntegerScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Object executeObjectScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeObjectScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public Object executeScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public String executeStringScript(String str, ExecuteDetails executeDetails) {
            return this.f25625v8.executeStringScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void executeVoidScript(String str, ExecuteDetails executeDetails) {
            this.f25625v8.executeVoidScript(str, null, 0, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Object getGlobalObject() {
            return this;
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public long getPtr() {
            return this.ptr;
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public SharedV8ArrayBuffer newSharedV8ArrayBuffer(InSandboxByteBuffer inSandboxByteBuffer) {
            V8 v86 = this.f25625v8;
            ByteBuffer byteBufferAsByteBuffer = inSandboxByteBuffer.asByteBuffer();
            Objects.requireNonNull(byteBufferAsByteBuffer);
            return new SharedV8ArrayBuffer(v86, byteBufferAsByteBuffer);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Array newV8Array() {
            return new V8Array(this.f25625v8);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8ArrayBuffer newV8ArrayBuffer(int i16) {
            return new V8ArrayBuffer(this.f25625v8, i16);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Function newV8Function(JavaCallback javaCallback) {
            return new V8Function(this.f25625v8, javaCallback);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Object newV8Object() {
            return new V8Object(this.f25625v8);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8TypedArray newV8TypedArray(V8ArrayBuffer v8ArrayBuffer, int i16, int i17, int i18) {
            return new V8TypedArray(this.f25625v8, v8ArrayBuffer, i16, i17, i18);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void precompile(String str, String str2) {
            this.f25625v8.precompile(str, str2);
        }

        @Override // com.eclipsesource.mmv8.V8Value, com.eclipsesource.mmv8.Releasable
        public void release() {
            if (isReleased()) {
                return;
            }
            this.f25625v8.releaseObjRef(this);
            V8ContextWrapper.this.multiContextV8.releaseContext(V8ContextWrapper.this);
            this.released = true;
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void saveEntryPagePathToCachePath() {
            this.f25625v8.saveEntryPagePathToCachePath();
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void shareObject(String str, V8Context v8Context) {
            shareObjectImpl(str, v8Context, null);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Array executeArrayScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeArrayScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public boolean executeBooleanScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeBooleanScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public double executeDoubleScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeDoubleScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public int executeIntegerScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeIntegerScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Object executeObjectScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeObjectScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public Object executeScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public String executeStringScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            return this.f25625v8.executeStringScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void executeVoidScript(String str, String str2, int i16, ExecuteDetails executeDetails) {
            this.f25625v8.executeVoidScript(str, str2, i16, null, null, 0, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public SharedV8ArrayBuffer newSharedV8ArrayBuffer(V8ArrayBuffer v8ArrayBuffer) {
            return new SharedV8ArrayBuffer(this.f25625v8, v8ArrayBuffer.getBackingStore());
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8ArrayBuffer newV8ArrayBuffer(ByteBuffer byteBuffer) {
            return new V8ArrayBuffer(this.f25625v8, byteBuffer);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void shareObject(String str, V8Context v8Context, String str2) {
            shareObjectImpl(str, v8Context, str2);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Array executeArrayScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeArrayScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public boolean executeBooleanScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeBooleanScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public double executeDoubleScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeDoubleScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public int executeIntegerScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeIntegerScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public V8Object executeObjectScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeObjectScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public Object executeScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public String executeStringScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            return this.f25625v8.executeStringScript(str, str2, i16, str3, str4, i17, executeDetails);
        }

        @Override // com.eclipsesource.mmv8.V8Context
        public void executeVoidScript(String str, String str2, int i16, String str3, String str4, int i17, ExecuteDetails executeDetails) {
            this.f25625v8.executeVoidScript(str, str2, i16, str3, str4, i17, executeDetails);
        }
    }

    public V8ContextWrapper(MultiContextV8 multiContextV8, long j16) {
        this.multiContextV8 = multiContextV8;
        this.v8ContextPtr = j16;
        enterContext();
        this.v8ContextImpl = new V8ContextImpl(j16);
        this.proxy = (V8Context) Proxy.newProxyInstance(V8ContextWrapper.class.getClassLoader(), new Class[]{V8Context.class}, this);
    }

    private void enterContext() {
        this.multiContextV8.enterContext(this);
    }

    public V8Context context() {
        return this.proxy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.v8ContextPtr == ((V8ContextWrapper) obj).v8ContextPtr;
    }

    public long getPtr() {
        return this.v8ContextPtr;
    }

    public int hashCode() {
        long j16 = this.v8ContextPtr;
        return (int) (j16 ^ (j16 >>> 32));
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("isReleased")) {
            this.v8ContextImpl.checkReleased();
            enterContext();
        }
        try {
            return method.invoke(this.v8ContextImpl, objArr);
        } catch (InvocationTargetException e16) {
            throw e16.getCause();
        }
    }
}
