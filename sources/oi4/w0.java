package oi4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;
import mh4.d2;

/* loaded from: classes13.dex */
public final class w0 implements xm3.q {

    /* renamed from: a */
    public final /* synthetic */ WebSearchImageLoadingUI f320075a;

    /* renamed from: b */
    public final /* synthetic */ String f320076b;

    public w0(WebSearchImageLoadingUI webSearchImageLoadingUI, String str) {
        this.f320075a = webSearchImageLoadingUI;
        this.f320076b = str;
    }

    @Override // xm3.q
    public final void a(long j16, xm3.p result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j(this.f320075a.f171644e, "uploadImageForSearch callback %s filePath:%s isSucess:%b, session: %s, %s, mBackPressCancel: %s.", result.f425363h, result.f425362g, Boolean.valueOf(result.f425358c), Long.valueOf(j16), es2.p.c(j16), Boolean.valueOf(this.f320075a.f171652p));
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320075a;
        if (webSearchImageLoadingUI.f171652p) {
            return;
        }
        webSearchImageLoadingUI.f171655s = 0L;
        if (result.f425358c) {
            if (result.f425364i == 3) {
                d2 d2Var = new d2();
                WebSearchImageLoadingUI webSearchImageLoadingUI2 = this.f320075a;
                d2Var.f305075a = webSearchImageLoadingUI2;
                d2Var.f305076b = 67;
                d2Var.f305078d = result.f425365j;
                d2Var.f305079e = webSearchImageLoadingUI2.f171648i;
                d2Var.f305083i = false;
                d2Var.f305080f = true;
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
            } else {
                d2 d2Var2 = new d2();
                WebSearchImageLoadingUI webSearchImageLoadingUI3 = this.f320075a;
                d2Var2.f305075a = webSearchImageLoadingUI3;
                d2Var2.f305076b = 67;
                d2Var2.f305078d = "";
                d2Var2.f305079e = webSearchImageLoadingUI3.f171648i;
                d2Var2.f305080f = true;
                d2Var2.f305082h = true;
                d2Var2.f305083i = false;
                d2Var2.f305095u = true;
                d2Var2.f305089o = is4.a.d(webSearchImageLoadingUI3, R.color.aaw);
                d2Var2.f305090p = true;
                Map extParams = d2Var2.f305081g;
                kotlin.jvm.internal.o.f(extParams, "extParams");
                ((HashMap) extParams).put("chatSearch", "2");
                try {
                    Map extParams2 = d2Var2.f305081g;
                    kotlin.jvm.internal.o.f(extParams2, "extParams");
                    ((HashMap) extParams2).put("reqKey", eo.r0.b(result.f425363h, "utf8"));
                } catch (Exception unused) {
                }
                String str = "weixin://fts/image?path=" + w6.i(result.f425362g, false);
                try {
                    Map extParams3 = d2Var2.f305081g;
                    kotlin.jvm.internal.o.f(extParams3, "extParams");
                    ((HashMap) extParams3).put("cacheImageSrc", eo.r0.b(str, "utf8"));
                } catch (Exception unused2) {
                }
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var2);
                WebSearchImageLoadingUI webSearchImageLoadingUI4 = this.f320075a;
                String imagePath = result.f425362g;
                kotlin.jvm.internal.o.f(imagePath, "imagePath");
                webSearchImageLoadingUI4.L6(8, imagePath, this.f320075a.f171648i, 0, System.currentTimeMillis());
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            u0 u0Var2 = new u0(this.f320075a);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(u0Var2, 500L, false);
        } else {
            ah0.v.V(new v0(webSearchImageLoadingUI));
        }
        WebSearchImageLoadingUI webSearchImageLoadingUI5 = this.f320075a;
        webSearchImageLoadingUI5.L6(5, this.f320076b, webSearchImageLoadingUI5.f171648i, result.f425360e, System.currentTimeMillis());
    }
}
