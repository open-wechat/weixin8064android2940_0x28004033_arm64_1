package ki3;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f290301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ui3.z f290302e;

    public w0(y0 y0Var, ui3.z zVar) {
        this.f290301d = y0Var;
        this.f290302e = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_VIDEO_NEED_CROP", false);
        this.f290301d.f290319d.setAlpha(0.99f);
        ui3.y yVar = ui3.y.D;
        ui3.z zVar = this.f290302e;
        ui3.z.p(zVar, yVar, null, 2, null);
        zVar.l(ui3.y.f373251v1, bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoToVideoPlugin", "setup fakeVideoPlayView onPrepared", null);
    }
}
