package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.i1;
import h21.s0;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public final class v implements ba1.b {
    public static final void d(v vVar, Context context, h7 h7Var, int i16, String str) {
        vVar.getClass();
        r4 r4Var = s0.f258367a;
        s0.f258367a.putInt(str + "_FrameCaptureMode", i16);
        zs4.b.g(new q(context, h7Var));
    }

    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        int canvasId;
        MagicBrushView magicBrushView;
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (str == null) {
            return;
        }
        r4 r4Var = s0.f258367a;
        int i16 = s0.f258367a.getInt(str.concat("_FrameCaptureMode"), 0);
        boolean zC = AppBrandRuntimeWCAccessible.c(pageView);
        if (i16 == 0) {
            LayoutInflater.from(context);
            i1 i1Var = new i1(context, 1, false);
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            r rVar = new r(zC);
            s sVar = new s(this, context, pageView, str);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h4 h4Var = (h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList.clear();
            g4 g4Var = new g4(context);
            rVar.onCreateMMMenu(g4Var);
            if (g4Var.z()) {
                m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                return;
            }
            i1Var.f198461i = rVar;
            i1Var.f198469q = sVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
            return;
        }
        hd.q qVar = (hd.q) pageView.c1().H0(hd.q.class);
        if (qVar == null) {
            return;
        }
        if (zC) {
            jd.g gVar = (jd.g) pageView.P0(jd.g.class);
            if (gVar == null || (magicBrushView = ((jd.o) gVar).f279266g) == null) {
                return;
            } else {
                canvasId = magicBrushView.getCanvasId();
            }
        } else {
            canvasId = 0;
        }
        int iG = qVar.g();
        LayoutInflater.from(context);
        i1 i1Var2 = new i1(context, 1, false);
        ArrayList arrayList2 = new ArrayList();
        new ArrayList();
        t tVar = new t(zC, iG);
        u uVar = new u(this, context, pageView, str, qVar, canvasId);
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            h4 h4Var2 = (h4) ((MenuItem) it5.next());
            h4Var2.f367668x = null;
            h4Var2.f367669y = null;
        }
        arrayList2.clear();
        g4 g4Var2 = new g4(context);
        tVar.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            return;
        }
        i1Var2.f198461i = tVar;
        i1Var2.f198469q = uVar;
        i1Var2.f198453d = null;
        i1Var2.E = null;
        i1Var2.u();
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "Frame Capture";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        int i16 = MBRuntime.f30016i;
        return false;
    }
}
