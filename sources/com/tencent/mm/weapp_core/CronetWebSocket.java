package com.tencent.mm.weapp_core;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0007H\u0004J\t\u0010\t\u001a\u00020\u0005H\u0082 J\u0011\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J!\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082 JS\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0082 J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\rH\u0082 J!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001dH\u0082 J)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rH\u0082 J\u0019\u0010\"\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0082 J\u0016\u0010#\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJH\u0010$\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\rJ\u0016\u0010&\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001dJ\u001e\u0010'\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\rH$J\u0018\u0010*\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001dH$J$\u0010+\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0012H$J \u0010,\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\rH$J \u0010/\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rH$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/weapp_core/CronetWebSocket;", "", "<init>", "()V", "nativePtr", "", "dispose", "", "finalize", "nativeInit", "nativeDispose", "Jao2P8qG5", "ua", "", "cacheDir", "JV0Jl3X71", "url", "headers", "", "protocols", "", "enableProfile", "", "enablePerMessageDeflate", "timeoutMs", "JIjozgSOq", "connectId", StateEvent.Name.MESSAGE, "JUXpkcleF", "Ljava/nio/ByteBuffer;", "Jl8J6LA12", "code", "", TPReportKeys.PlayerStep.PLAYER_REASON, "J37nULrgI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "connectSocket", "sendTextMessage", "sendBinaryMessage", "closeConnect", "disposeConnect", "onMessageText", "onMessageBinary", "onConnectOpen", "onConnectError", "errCode", "errMsg", "onConnectClose", "weapp_core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class CronetWebSocket {
    private long nativePtr;

    public CronetWebSocket() {
        long jNativeInit = nativeInit();
        this.nativePtr = jNativeInit;
        if (!(jNativeInit != 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    private final native void J37nULrgI(long nativePtr, long connectId);

    private final native void JIjozgSOq(long nativePtr, long connectId, String message);

    private final native void JUXpkcleF(long nativePtr, long connectId, ByteBuffer message);

    private final native long JV0Jl3X71(long nativePtr, String url, Map<String, String> headers, List<String> protocols, boolean enableProfile, boolean enablePerMessageDeflate, long timeoutMs);

    private final native void Jao2P8qG5(long nativePtr, String ua6, String cacheDir);

    private final native void Jl8J6LA12(long nativePtr, long connectId, int code, String reason);

    private final native void nativeDispose(long nativePtr);

    private final native long nativeInit();

    public final void closeConnect(long connectId, int code, String reason) {
        o.g(reason, "reason");
        Jl8J6LA12(this.nativePtr, connectId, code, reason);
    }

    public final long connectSocket(String url, Map<String, String> headers, List<String> protocols, boolean enableProfile, boolean enablePerMessageDeflate, long timeoutMs) {
        o.g(url, "url");
        o.g(headers, "headers");
        o.g(protocols, "protocols");
        return JV0Jl3X71(this.nativePtr, url, headers, protocols, enableProfile, enablePerMessageDeflate, timeoutMs);
    }

    public final void dispose() {
        long j16 = this.nativePtr;
        if (j16 != 0) {
            nativeDispose(j16);
            this.nativePtr = 0L;
        }
    }

    public final void disposeConnect(long connectId) {
        J37nULrgI(this.nativePtr, connectId);
    }

    public final void finalize() {
        dispose();
    }

    public final void init(String ua6, String cacheDir) {
        o.g(ua6, "ua");
        o.g(cacheDir, "cacheDir");
        Jao2P8qG5(this.nativePtr, ua6, cacheDir);
    }

    public abstract void onConnectClose(long connectId, int code, String reason);

    public abstract void onConnectError(long connectId, long errCode, String errMsg);

    public abstract void onConnectOpen(long connectId, Map<String, String> headers);

    public abstract void onMessageBinary(long connectId, ByteBuffer message);

    public abstract void onMessageText(long connectId, String message);

    public final void sendBinaryMessage(long connectId, ByteBuffer message) {
        o.g(message, "message");
        JUXpkcleF(this.nativePtr, connectId, message);
    }

    public final void sendTextMessage(long connectId, String message) {
        o.g(message, "message");
        JIjozgSOq(this.nativePtr, connectId, message);
    }
}
