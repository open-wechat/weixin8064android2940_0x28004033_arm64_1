package kn0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f291641d;

    public k(s sVar) {
        this.f291641d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecGLInitFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 15L, 1L);
        }
        Object obj2 = s.f291688a0;
        synchronized (obj2) {
            try {
                this.f291641d.V = true;
                obj2.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.Media.MediaCodecMP4MuxRecorder", e16, "[" + hashCode() + "] initSurfaceLock notify error", new Object[0]);
            }
        }
        return null;
    }
}
