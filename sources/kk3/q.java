package kk3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f290982d;

    public q(RecordConfigProvider recordConfigProvider) {
        this.f290982d = recordConfigProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true);
        m2.j("MicroMsg.MediaFileUtil", "handleDaemonNoNeedRemuxCaptureVideo videoState : " + zO + ' ', null);
        RecordConfigProvider recordConfigProvider = this.f290982d;
        if (zO) {
            String strH = s63.d.h("mp4");
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, recordConfigProvider.B, strH);
            mt4.c.f(strH, a3.f181960a);
        }
        c0.f290904a.j(recordConfigProvider.A);
    }
}
