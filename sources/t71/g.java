package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;

/* loaded from: classes14.dex */
public class g extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m71.e f361970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoTextureView f361971e;

    public g(AbstractVideoTextureView abstractVideoTextureView, m71.e eVar) {
        this.f361971e = abstractVideoTextureView;
        this.f361970d = eVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        m71.e eVar = this.f361970d;
        if (eVar != null) {
            try {
                int i16 = AbstractVideoTextureView.Q;
                this.f361971e.e("MicroMsg.Video.AbstractVideoTextureView", "another thread to release player[%s]", eVar);
                eVar.stop();
                eVar.release();
            } catch (Exception unused) {
            }
        }
    }
}
