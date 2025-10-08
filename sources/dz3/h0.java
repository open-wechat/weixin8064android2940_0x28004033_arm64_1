package dz3;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kk3.u0;

/* loaded from: classes4.dex */
public final class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f217601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f217602f;

    public h0(di5.l lVar, boolean z16, Activity activity) {
        this.f217600d = lVar;
        this.f217601e = z16;
        this.f217602f = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance$handleSelect$2");
        this.f217600d.invoke(Boolean.TRUE);
        boolean z16 = this.f217601e;
        Activity context = this.f217602f;
        if (z16) {
            u0 u0Var = u0.f291005a;
            int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_phoneix_video_duration, 30);
            m2.j("MicroMsg.SecondCutConfig", "ShareVideoDuration: " + iSa, null);
            u0Var.h(context, u0Var.d("moments", iSa, ""));
        } else {
            String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
            m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
            kotlin.jvm.internal.o.d(strFa);
            String downloadUrl = strFa.concat("1101");
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
            m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
            ((yi4.l) ((zi4.g) n0.c(zi4.g.class))).aa(fVar, null);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance$handleSelect$2");
    }
}
