package ki3;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;

/* loaded from: classes3.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f290120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ui3.z f290121e;

    public l1(o1 o1Var, ui3.z zVar) {
        this.f290120d = o1Var;
        this.f290121e = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMRecordUI", "onTextureUpdate", null);
        VideoPlayerTextureView videoPlayerTextureView = this.f290120d.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.setAlpha(1.0f);
        }
        ui3.z.p(this.f290121e, ui3.y.D, null, 2, null);
    }
}
