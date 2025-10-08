package kk3;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes4.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f290974d;

    /* renamed from: e */
    public final /* synthetic */ boolean f290975e;

    /* renamed from: f */
    public final /* synthetic */ String f290976f;

    /* renamed from: g */
    public final /* synthetic */ List f290977g;

    /* renamed from: h */
    public final /* synthetic */ int f290978h;

    /* renamed from: i */
    public final /* synthetic */ List f290979i;

    /* renamed from: m */
    public final /* synthetic */ l0 f290980m;

    /* renamed from: n */
    public final /* synthetic */ Activity f290981n;

    public p0(di5.l lVar, boolean z16, String str, List list, int i16, List list2, l0 l0Var, Activity activity) {
        this.f290974d = lVar;
        this.f290975e = z16;
        this.f290976f = str;
        this.f290977g = list;
        this.f290978h = i16;
        this.f290979i = list2;
        this.f290980m = l0Var;
        this.f290981n = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.l lVar = this.f290974d;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        boolean z16 = this.f290975e;
        Activity context = this.f290981n;
        if (z16) {
            u0 u0Var = u0.f291005a;
            u0Var.h(context, u0Var.c(this.f290976f, this.f290977g, this.f290978h, this.f290979i, this.f290980m.a()));
            return;
        }
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_phoneix_download_url, "https://miaojian.weixin.qq.com/download/apps?channel=", true);
        m2.j("MicroMsg.SecondCutConfig", "SecondCutDownloadUrl: " + strFa, null);
        kotlin.jvm.internal.o.d(strFa);
        String downloadUrl = strFa.concat("1101");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
        zi4.f fVar = new zi4.f(context);
        fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
        ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
    }
}
