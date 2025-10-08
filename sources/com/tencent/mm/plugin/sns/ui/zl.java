package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class zl implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f161829d;

    /* renamed from: e */
    public final /* synthetic */ bm f161830e;

    public zl(bm bmVar, boolean z16) {
        this.f161830e = bmVar;
        this.f161829d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8$1");
        boolean z16 = this.f161829d;
        bm bmVar = this.f161830e;
        if (z16) {
            kk3.u0 u0Var = kk3.u0.f291005a;
            u0Var.h(bmVar.f158233e.getContext(), u0Var.e("moments", bmVar.f158232d, kk3.j0.f290940a.b()));
        } else {
            AppCompatActivity context = bmVar.f158233e.getContext();
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
            kotlin.jvm.internal.o.d(strFa);
            String downloadUrl = strFa.concat("1106");
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        }
        bmVar.f158233e.c7();
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String str = bmVar.f158233e.T;
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        l0Var.g(str, 3);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8$1");
    }
}
