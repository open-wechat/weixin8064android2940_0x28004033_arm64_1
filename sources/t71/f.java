package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;

/* loaded from: classes14.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m71.e f361960d;

    /* renamed from: e */
    public final /* synthetic */ AbstractVideoTextureView f361961e;

    public f(AbstractVideoTextureView abstractVideoTextureView, m71.e eVar) {
        this.f361961e = abstractVideoTextureView;
        this.f361960d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m71.e eVar = this.f361960d;
        try {
            eVar.reset();
            eVar.release();
        } catch (Exception e16) {
            int i16 = AbstractVideoTextureView.Q;
            this.f361961e.f(e16, "reset media player error", new Object[0]);
        }
    }
}
