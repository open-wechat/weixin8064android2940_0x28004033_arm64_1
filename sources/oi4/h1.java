package oi4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;
import mh4.d2;

/* loaded from: classes13.dex */
public final class h1 implements xm3.q {

    /* renamed from: a */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320028a;

    /* renamed from: b */
    public final /* synthetic */ String f320029b;

    public h1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI, String str) {
        this.f320028a = webSearchSnsImageLoadingUI;
        this.f320029b = str;
    }

    @Override // xm3.q
    public final void a(long j16, xm3.p result) {
        int i16;
        kotlin.jvm.internal.o.g(result, "result");
        m2.j(this.f320028a.f171657e, "uploadImageForSearch callback %s filePath:%s isSuccess:%b, session: %s, mBackPressCancel: %s, mScene: %s, useCdnOpt: %s.", result.f425363h, result.f425362g, Boolean.valueOf(result.f425358c), Long.valueOf(j16), Boolean.valueOf(this.f320028a.f171667r), Integer.valueOf(this.f320028a.f171661i), Boolean.valueOf(this.f320028a.f171663n));
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI = this.f320028a;
        if (webSearchSnsImageLoadingUI.f171667r) {
            return;
        }
        webSearchSnsImageLoadingUI.f171669t = 0L;
        if (result.f425358c) {
            d2 d2Var = new d2();
            WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI2 = this.f320028a;
            d2Var.f305075a = webSearchSnsImageLoadingUI2;
            d2Var.f305079e = webSearchSnsImageLoadingUI2.f171660h;
            int i17 = webSearchSnsImageLoadingUI2.f171661i;
            d2Var.f305094t = !(i17 == 83 && i17 == 100) && ((i16 = webSearchSnsImageLoadingUI2.f171662m) == 15 || i16 == 16);
            int i18 = webSearchSnsImageLoadingUI2.f171662m;
            if (i18 == 17) {
                d2Var.f305094t = true;
            }
            if (i18 == 12 || i18 == 11 || i18 == 13 || i18 == 14) {
                d2Var.f305076b = 83;
            } else if (i18 == 18 || i18 == 19 || i18 == 20 || i18 == 21) {
                d2Var.f305076b = 100;
            } else if (i18 == 15 || i18 == 16 || i18 == 17) {
                d2Var.f305076b = i17;
            } else {
                d2Var.f305076b = 81;
            }
            d2Var.f305080f = true;
            if (result.f425364i == 3) {
                d2Var.f305078d = result.f425365j;
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
            } else {
                Map extParams = d2Var.f305081g;
                kotlin.jvm.internal.o.f(extParams, "extParams");
                ((HashMap) extParams).put("chatSearch", "2");
                try {
                    Map extParams2 = d2Var.f305081g;
                    kotlin.jvm.internal.o.f(extParams2, "extParams");
                    ((HashMap) extParams2).put("reqKey", eo.r0.b(result.f425363h, "utf8"));
                } catch (Exception unused) {
                }
                String str = "weixin://fts/image?path=" + w6.i(result.f425362g, false);
                try {
                    Map extParams3 = d2Var.f305081g;
                    kotlin.jvm.internal.o.f(extParams3, "extParams");
                    ((HashMap) extParams3).put("cacheImageSrc", eo.r0.b(str, "utf8"));
                } catch (Exception unused2) {
                }
                d2Var.f305082h = true;
                d2Var.f305083i = false;
                d2Var.f305095u = true;
                d2Var.f305089o = is4.a.d(this.f320028a, R.color.aaw);
                d2Var.f305090p = true;
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
                WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI3 = this.f320028a;
                String imagePath = result.f425362g;
                kotlin.jvm.internal.o.f(imagePath, "imagePath");
                webSearchSnsImageLoadingUI3.K6(8, imagePath, this.f320028a.f171660h, 0, System.currentTimeMillis());
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            f1 f1Var = new f1(this.f320028a);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(f1Var, 500L, false);
        } else {
            ah0.v.V(new g1(webSearchSnsImageLoadingUI));
        }
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI4 = this.f320028a;
        webSearchSnsImageLoadingUI4.K6(5, this.f320029b, webSearchSnsImageLoadingUI4.f171660h, result.f425360e, System.currentTimeMillis());
    }
}
