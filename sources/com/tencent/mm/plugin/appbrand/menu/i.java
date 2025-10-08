package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Locale;
import tw4.g4;

/* loaded from: classes6.dex */
public class i extends ba1.a {

    /* renamed from: b */
    public static final ba1.d f81008b;

    static {
        ba1.d dVar = new ba1.d();
        f81008b = dVar;
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.m());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.j0());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.n());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.w());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.d0());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.o());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.e0());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.k());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.j());
        dVar.a(com.tencent.mm.plugin.appbrand.menu.devtools.a0.f80928a);
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.p());
        dVar.a(new qe.j());
        dVar.a(new qe.o());
        dVar.a(new qe.c());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.b());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.p0());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.k0());
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.i0());
        dVar.a(com.tencent.mm.plugin.appbrand.menu.devtools.f.f80939a);
        dVar.a(new com.tencent.mm.plugin.appbrand.menu.devtools.v());
    }

    public i() {
        super(26);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 h7Var = (h7) p5Var;
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) f81008b.f13717a;
            if (i16 >= arrayList.size()) {
                break;
            }
            if (((ba1.b) arrayList.get(i16)).c(context, h7Var, str)) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            g4Var.g(26, context.getString(R.string.l6), R.raw.appbrand_menu_enable_debug);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        String string = a3.f181960a.getString(R.string.l6);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            string = a3.q() ? String.format(Locale.ENGLISH, "%s (%s)", string, "mm") : String.format(Locale.ENGLISH, "%s (%s)", string, com.tencent.mm.app.z.f51272c.substring(a3.f181961b.length()));
        }
        String str3 = string;
        ba1.d dVar = f81008b;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        while (true) {
            ArrayList arrayList3 = (ArrayList) dVar.f13717a;
            if (i16 >= arrayList3.size()) {
                break;
            }
            ba1.b bVar = (ba1.b) arrayList3.get(i16);
            if (bVar.c(context, h7Var, str)) {
                arrayList.add(bVar.b(context, h7Var, str));
                arrayList2.add(bVar);
            }
            i16++;
        }
        boolean z16 = h7Var.y() || h7Var.k1();
        nb1.g gVar = h7Var.Y;
        ba1.c cVar = new ba1.c(dVar, arrayList2, context, h7Var, str);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, false, 0);
        if (gVar.shouldInLargeScreenCompatMode()) {
            i1Var.T1 = (int) (gVar.getVDisplayMetrics().widthPixels * gVar.getScale());
        }
        i1Var.K1 = z16;
        i1Var.O1 = z16;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.gx, (ViewGroup) null);
        if (!TextUtils.isEmpty(str3)) {
            ((TextView) viewInflate.findViewById(android.R.id.title)).setText(str3);
        }
        ba1.e eVar = new ba1.e(i1Var, cVar);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.gw, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate2.findViewById(R.id.gti);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        recyclerView.setAdapter(new ba1.i(arrayList, eVar));
        i1Var.o(viewInflate2);
        i1Var.r(viewInflate, true);
        i1Var.u();
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 33, "", x8.i1(), 1, 0);
    }
}
