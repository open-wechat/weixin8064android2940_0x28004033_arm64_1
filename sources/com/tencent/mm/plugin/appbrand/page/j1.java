package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import java.util.List;
import wq4.oa0;
import wq4.t15;

/* loaded from: classes6.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCommentModule f81671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t15 f81673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81674g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wq4.y1 f81675h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ oa0 f81676i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k1 f81677m;

    public j1(k1 k1Var, AppCommentModule appCommentModule, String str, t15 t15Var, String str2, wq4.y1 y1Var, oa0 oa0Var) {
        this.f81677m = k1Var;
        this.f81671d = appCommentModule;
        this.f81672e = str;
        this.f81673f = t15Var;
        this.f81674g = str2;
        this.f81675h = y1Var;
        this.f81676i = oa0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        boolean z16 = true;
        k1 k1Var = this.f81677m;
        AppCommentModule appCommentModule = this.f81671d;
        if (appCommentModule != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, onGetTradeComment", null);
            n1 n1Var = k1Var.f81701c;
            n1Var.f81803c = appCommentModule;
            ((o0) k1Var.f81700b).b(appCommentModule, true, n1Var.f81804d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, onGetScore", null);
            n1 n1Var2 = k1Var.f81701c;
            String str = this.f81672e;
            n1Var2.f81802b = str;
            ((o0) k1Var.f81700b).a(str);
        }
        t15 t15Var = this.f81673f;
        if (t15Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, onGetKoubeiInfo", null);
            o0 o0Var = (o0) k1Var.f81700b;
            o0Var.getClass();
            o0Var.f81837e.post(new m0(o0Var, t15Var));
        }
        String str2 = this.f81674g;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            k1Var.f81701c.f81805e = str2;
            TextView textView = ((o0) k1Var.f81700b).f81836d;
            textView.setText(str2);
            textView.setVisibility(0);
        }
        wq4.y1 y1Var = this.f81675h;
        if (y1Var != null) {
            o0 o0Var2 = (o0) k1Var.f81700b;
            o0Var2.getClass();
            o0Var2.f81837e.post(new n0(o0Var2, y1Var));
        }
        oa0 oa0Var = this.f81676i;
        if (oa0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "finalDeveloperServiceInfo is null", null);
        }
        com.tencent.mm.plugin.appbrand.k6 k6Var = ((o0) k1Var.f81700b).f81834b;
        h7 h7VarG2 = k6Var.g2();
        if (h7VarG2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMenuHeader", "onDeveloperService pageViewWC is null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = h7VarG2.U0(40);
        boolean zA = cf.a(k6Var);
        boolean z17 = oa0Var == null || !oa0Var.f406391d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeader", "onDeveloperService hide:%b\uff0c isSinglePageMode:%b", Boolean.valueOf(z17), Boolean.valueOf(zA));
        if (!z17 && !zA) {
            z16 = false;
        }
        if (t0VarU0 == null) {
            if (z16) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeader", "doAddMenuInfo developer service menu", null);
            com.tencent.mm.plugin.appbrand.menu.k1.a(h7VarG2.T0(), 40, false, false);
            return;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeader", "removeMenuItem developer service menu", null);
            List listT0 = h7VarG2.T0();
            if (listT0 == null || listT0.isEmpty()) {
                return;
            }
            for (int i16 = 0; i16 < listT0.size(); i16++) {
                com.tencent.mm.plugin.appbrand.menu.t0 t0Var = (com.tencent.mm.plugin.appbrand.menu.t0) listT0.get(i16);
                if (t0Var != null && t0Var.f81029a == t0VarU0.f81029a) {
                    return;
                }
            }
        }
    }
}
