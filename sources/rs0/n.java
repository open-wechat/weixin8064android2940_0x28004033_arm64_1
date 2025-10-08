package rs0;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kk3.u0;

/* loaded from: classes4.dex */
public final class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f348917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f348918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f348919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f348920g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f348921h;

    public n(boolean z16, String str, int i16, String str2, Context context) {
        this.f348917d = z16;
        this.f348918e = str;
        this.f348919f = i16;
        this.f348920g = str2;
        this.f348921h = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        lp1.f fVar = lp1.g.f299044a;
        fVar.i("SnsPublishProcess", "ifEgExit", 1);
        boolean z16 = this.f348917d;
        Context context = this.f348921h;
        if (z16) {
            u0 u0Var = u0.f291005a;
            u0Var.h(context, u0Var.d(this.f348918e, this.f348919f, this.f348920g));
            fVar.i("SnsTemplate", "goToMJAppResult", 1);
            return;
        }
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
        m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
        kotlin.jvm.internal.o.d(strFa);
        String downloadUrl = strFa.concat("1101");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
        zi4.f fVar2 = new zi4.f(context);
        fVar2.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
        ((yi4.l) ((zi4.g) n0.c(zi4.g.class))).aa(fVar2, null);
        fVar.i("SnsTemplate", "goToMJAppResult", 2);
    }
}
