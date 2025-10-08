package x63;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f421078d;

    public i(j jVar) {
        this.f421078d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f421078d;
        if (jVar.f421084f != null) {
            m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "delay to stop decoder", null);
            try {
                jVar.f421084f.y();
                jVar.f421084f.q();
                jVar.f421084f = null;
            } catch (Exception e16) {
                m2.n("MicroMsg.MMSightRemuxMediaCodecDecoder", e16, "delay to stop decoder error: %s", e16.getMessage());
            }
        }
    }
}
