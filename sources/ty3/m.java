package ty3;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kk3.u0;

/* loaded from: classes4.dex */
public final class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f368185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f368186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f368187f;

    public m(boolean z16, String str, p pVar) {
        this.f368185d = z16;
        this.f368186e = str;
        this.f368187f = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1$1");
        boolean z16 = this.f368185d;
        p pVar = this.f368187f;
        if (z16) {
            u0 u0Var = u0.f291005a;
            u0Var.h(pVar.getContext(), u0Var.e("moments", this.f368186e, kk3.j0.f290940a.b()));
        } else {
            Activity context = pVar.getContext();
            String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
            m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
            kotlin.jvm.internal.o.d(strFa);
            String downloadUrl = strFa.concat("1106");
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
            m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
            ((yi4.l) ((zi4.g) n0.c(zi4.g.class))).aa(fVar, null);
        }
        pVar.getActivity().onBackPressed();
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SnsMethodCalculate.markStartTimeMs("access$getMPublishId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        String str = pVar.f368198i;
        SnsMethodCalculate.markEndTimeMs("access$getMPublishId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        l0Var.g(str, 3);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1$1");
    }
}
