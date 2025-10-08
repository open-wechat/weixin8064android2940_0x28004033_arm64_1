package kk3;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f290992d;

    /* renamed from: e */
    public final /* synthetic */ boolean f290993e;

    /* renamed from: f */
    public final /* synthetic */ Activity f290994f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f290995g;

    /* renamed from: h */
    public final /* synthetic */ String f290996h;

    /* renamed from: i */
    public final /* synthetic */ int f290997i;

    /* renamed from: m */
    public final /* synthetic */ l0 f290998m;

    public s0(di5.l lVar, boolean z16, Activity activity, di5.l lVar2, String str, int i16, l0 l0Var) {
        this.f290992d = lVar;
        this.f290993e = z16;
        this.f290994f = activity;
        this.f290995g = lVar2;
        this.f290996h = str;
        this.f290997i = i16;
        this.f290998m = l0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.l lVar = this.f290992d;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        if (this.f290993e) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r0(this.f290995g, this.f290996h, this.f290997i, this.f290998m, this.f290994f, null), 3, null);
        } else {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
            m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
            kotlin.jvm.internal.o.d(strFa);
            String downloadUrl = strFa.concat("1101");
            Activity context = this.f290994f;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
            m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        }
        u0.a(u0.f291005a, 1);
    }
}
