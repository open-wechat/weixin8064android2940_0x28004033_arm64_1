package kk3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import d80.t1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f290999d;

    public t(RecordConfigProvider recordConfigProvider) {
        this.f290999d = recordConfigProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.MediaFileUtil", "handleNoNeedRemuxCaptureVideo", null);
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true);
        m2.j("MicroMsg.MediaFileUtil", "handleNoNeedRemuxCaptureVideo videoState : " + zO + ' ', null);
        RecordConfigProvider recordConfigProvider = this.f290999d;
        if (zO) {
            String strH = s63.d.h("mp4");
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, recordConfigProvider.B, strH);
            mt4.c.f(strH, a3.f181960a);
        }
        ((t1) ((e80.t0) bv4.n0.c(e80.t0.class))).fa(recordConfigProvider.B);
        c0.f290904a.j(recordConfigProvider.A);
    }
}
