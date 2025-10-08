package com.tencent.mm.plugin.appbrand.page;

import java.util.Iterator;

/* loaded from: classes8.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f82006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f82007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f82008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g3 f82009g;

    public t3(g3 g3Var, String str, String str2, int[] iArr) {
        this.f82009g = g3Var;
        this.f82006d = str;
        this.f82007e = str2;
        this.f82008f = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        g3 g3Var = this.f82009g;
        String str = this.f82006d;
        String str2 = this.f82007e;
        int[] iArr = this.f82008f;
        synchronized (g3Var.f81555o) {
            Iterator it = g3Var.f81556p.iterator();
            while (it.hasNext()) {
                ((u2) it.next()).s(str, str2, iArr);
            }
            Iterator it5 = g3Var.f81557q.iterator();
            while (it5.hasNext()) {
                ((u2) it5.next()).s(str, str2, iArr);
            }
        }
        p5 p5Var = g3Var.f81560t;
        if (p5Var != null && iArr != null && xn.a.a(iArr, p5Var.getComponentId())) {
            g3Var.f81560t.e(str, str2, 0);
        }
        p5 p5Var2 = g3Var.f81561u;
        if (p5Var2 != null && iArr != null && xn.a.a(iArr, p5Var2.getComponentId())) {
            g3Var.f81561u.e(str, str2, 0);
        }
        u2 u2Var = g3Var.f81562v;
        if (u2Var != null) {
            u2Var.s(str, str2, iArr);
        }
    }
}
