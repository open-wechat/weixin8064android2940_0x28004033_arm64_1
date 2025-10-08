package fa5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.weapp_core.CronetWebSocket;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import r03.m;
import r03.n;

/* loaded from: classes8.dex */
public final class e extends CronetWebSocket {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f227650a;

    public e(f fVar) {
        this.f227650a = fVar;
    }

    @Override // com.tencent.mm.weapp_core.CronetWebSocket
    public void onConnectClose(long j16, int i16, String reason) {
        o.g(reason, "reason");
        f fVar = this.f227650a;
        Object obj = fVar.f227651a.get(Long.valueOf(j16));
        o.d(obj);
        m2.j("LiteAppTestService", "websocket onClose, code: " + i16 + ", reason: " + reason + ", url: " + ((m) ((d) obj)).f341302a, null);
        disposeConnect(j16);
        fVar.f227651a.remove(Long.valueOf(j16));
    }

    @Override // com.tencent.mm.weapp_core.CronetWebSocket
    public void onConnectError(long j16, long j17, String errMsg) {
        o.g(errMsg, "errMsg");
        f fVar = this.f227650a;
        Object obj = fVar.f227651a.get(Long.valueOf(j16));
        o.d(obj);
        m2.j("LiteAppTestService", "websocket onError, code: " + ((int) j17) + ", reason: " + errMsg + ", url: " + ((m) ((d) obj)).f341302a, null);
        disposeConnect(j16);
        fVar.f227651a.remove(Long.valueOf(j16));
    }

    @Override // com.tencent.mm.weapp_core.CronetWebSocket
    public void onConnectOpen(long j16, Map headers) throws JSONException {
        o.g(headers, "headers");
        Object obj = this.f227650a.f227651a.get(Long.valueOf(j16));
        o.d(obj);
        m2.j("LiteAppTestService", "websocket onOpen: " + ((m) ((d) obj)).f341302a, null);
        n.b(n.f341303a);
    }

    @Override // com.tencent.mm.weapp_core.CronetWebSocket
    public void onMessageBinary(long j16, ByteBuffer message) throws JSONException {
        o.g(message, "message");
        Object obj = this.f227650a.f227651a.get(Long.valueOf(j16));
        o.d(obj);
        int iRemaining = message.remaining();
        byte[] bArr = new byte[iRemaining];
        message.get(bArr);
        m2.j("LiteAppTestService", "websocket onBinaryMessage: size: " + iRemaining + ", url: " + ((m) ((d) obj)).f341302a, null);
        n.a(n.f341303a, bArr);
    }

    @Override // com.tencent.mm.weapp_core.CronetWebSocket
    public void onMessageText(long j16, String message) throws JSONException {
        o.g(message, "message");
        Object obj = this.f227650a.f227651a.get(Long.valueOf(j16));
        o.d(obj);
        m2.j("LiteAppTestService", "websocket onMessage: size: " + message + ", url: " + ((m) ((d) obj)).f341302a, null);
        n nVar = n.f341303a;
        byte[] bytes = message.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        n.a(nVar, bytes);
    }
}
