package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.ef;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.t4;
import wq4.ao5;
import wq4.ho5;
import wq4.oa0;

/* loaded from: classes6.dex */
public class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oa0 f81012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f81013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h7 f81014f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81015g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f81016h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f81017i;

    public k(m mVar, oa0 oa0Var, Context context, h7 h7Var, String str, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f81017i = mVar;
        this.f81012d = oa0Var;
        this.f81013e = context;
        this.f81014f = h7Var;
        this.f81015g = str;
        this.f81016h = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        LinkedList linkedList = this.f81012d.f406392e;
        if (linkedList != null && !linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ao5 ao5Var = (ao5) it.next();
                if (i17 == menuItem.getItemId()) {
                    boolean z16 = ao5Var.f394951e;
                    m mVar = this.f81017i;
                    h7 h7Var = this.f81014f;
                    if (z16) {
                        if (ao5Var.f394950d == 2) {
                            m2.j("MicroMsg.MenuDelegate_DeveloperService", "do copy url:%s", h7Var.e1());
                            d dVar = m.f81021b;
                            dVar.f80924a = this.f81015g;
                            dVar.f80925b = h7Var.e1();
                            ef.f76078a.b(com.tencent.mm.plugin.appbrand.jsapi.c1.f75641e, 10000L, dVar);
                            new com.tencent.mm.plugin.appbrand.jsapi.s0(false).x(h7Var.M0(), h7Var.c1());
                        } else {
                            ho5 ho5Var = ao5Var.f394953g;
                            if (ho5Var == null || x8.K0(ho5Var.f400932d)) {
                                m2.e("MicroMsg.MenuDelegate_DeveloperService", "wxa_item or appId invalid!!", null);
                                mVar.d(h7Var, "" + ao5Var.f394955i, 2);
                            } else {
                                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                                appBrandStatObject.f82713f = com.tencent.mm.plugin.appbrand.ad.jsapi.r.CTRL_INDEX;
                                appBrandStatObject.f82714g = "" + ao5Var.f394950d + ":" + i17;
                                if (x8.K0(ao5Var.f394953g.f400933e)) {
                                    str = "";
                                } else {
                                    str = ao5Var.f394953g.f400933e + "&target_path=" + Uri.encode(h7Var.e1());
                                }
                                ho5 ho5Var2 = ao5Var.f394953g;
                                m2.j("MicroMsg.MenuDelegate_DeveloperService", "appId:%s, versionType:%d, path:%s", ho5Var2.f400932d, Integer.valueOf(ho5Var2.f400934f), str);
                                b5 b5Var = (b5) bv4.n0.c(b5.class);
                                Context context = this.f81013e;
                                ho5 ho5Var3 = ao5Var.f394953g;
                                ((oc) b5Var).Fa(context, "", ho5Var3.f400932d, ho5Var3.f400934f, -1, str, appBrandStatObject);
                            }
                        }
                        mVar.d(h7Var, "" + ao5Var.f394955i, 1);
                    } else {
                        m2.e("MicroMsg.MenuDelegate_DeveloperService", "has_auth is false", null);
                        Context context2 = this.f81013e;
                        co.a.makeText(context2, context2.getString(R.string.mjv), 1).show();
                        mVar.d(h7Var, "" + ao5Var.f394955i, 1);
                    }
                } else {
                    i17++;
                }
            }
        }
        this.f81016h.t();
    }
}
