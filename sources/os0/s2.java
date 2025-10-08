package os0;

import com.tencent.maas.speech.MJAsyncTTSSubmitRequestInfo;
import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.maas.speech.MJSpeechManager;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class s2 implements zj0.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final MJSpeechManager f322030a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f322031b;

    public s2(MJSpeechManager mjSpeechManager) {
        kotlin.jvm.internal.o.g(mjSpeechManager, "mjSpeechManager");
        this.f322030a = mjSpeechManager;
    }

    public int a(String submitTaskID, MJILinkAppRequest iLinkAppRequest, String iLinkCmd, ByteBuffer contextBuff, com.tencent.maas.speech.b complete) {
        kotlin.jvm.internal.o.g(submitTaskID, "submitTaskID");
        kotlin.jvm.internal.o.g(iLinkAppRequest, "iLinkAppRequest");
        kotlin.jvm.internal.o.g(iLinkCmd, "iLinkCmd");
        kotlin.jvm.internal.o.g(contextBuff, "contextBuff");
        kotlin.jvm.internal.o.g(complete, "complete");
        synchronized (this) {
            if (this.f322031b) {
                return 0;
            }
            return this.f322030a.d(submitTaskID, iLinkAppRequest, iLinkCmd, contextBuff, complete);
        }
    }

    public int b(MJAsyncTTSSubmitRequestInfo ttsInfo, MJILinkAppRequest iLinkAppRequest, String iLinkCmd, com.tencent.maas.speech.c complete) {
        kotlin.jvm.internal.o.g(ttsInfo, "ttsInfo");
        kotlin.jvm.internal.o.g(iLinkAppRequest, "iLinkAppRequest");
        kotlin.jvm.internal.o.g(iLinkCmd, "iLinkCmd");
        kotlin.jvm.internal.o.g(complete, "complete");
        synchronized (this) {
            if (this.f322031b) {
                return 0;
            }
            return this.f322030a.i(ttsInfo, iLinkAppRequest, iLinkCmd, complete);
        }
    }
}
