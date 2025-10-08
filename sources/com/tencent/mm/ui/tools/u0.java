package com.tencent.mm.ui.tools;

import android.app.Activity;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f197430a;

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f197431b;

    public static void a(vj.o oVar, Activity activity, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        if (oVar == null || activity == null || d3Var == null) {
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(oVar == null);
            objArr[1] = Boolean.valueOf(activity == null);
            objArr[2] = Boolean.valueOf(d3Var == null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDeleteUtil", "error args, %b, %b, %b", objArr);
            return;
        }
        f197430a = false;
        f197431b = new WeakReference(tw4.e1.P(activity, activity.getString(R.string.f46545yv), activity.getString(R.string.f46576zq), true, true, new r0()));
        WeakReference weakReference = new WeakReference(activity);
        String strH1 = d3Var.h1();
        d3Var.s3();
        ti1.n nVar = (ti1.n) ((op4.g) rg0.j1.s(op4.g.class));
        nVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeleteContactService", "delete contact %s", strH1);
        nVar.a(strH1, true);
        ((ArrayList) ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).f364719d).add(new s0(d3Var, oVar, weakReference, z16));
    }

    public static void b(vj.o oVar, Activity activity, com.tencent.mm.storage.d3 d3Var, boolean z16, Runnable runnable, int i16) {
        if (oVar != null && activity != null && d3Var != null) {
            tw4.e1.A(activity, oVar.O0() ? activity.getString(R.string.ap5) : activity.getString(R.string.ap6, d3Var.l2()), "", activity.getString(R.string.bgp), activity.getString(R.string.bgo), new q0(oVar, activity, d3Var, z16, i16, runnable), null, R.color.a2y);
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(oVar == null);
        objArr[1] = Boolean.valueOf(activity == null);
        objArr[2] = Boolean.valueOf(d3Var == null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDeleteUtil", "bizInfo null : %s, context null : %s, ct null : %s", objArr);
    }
}
