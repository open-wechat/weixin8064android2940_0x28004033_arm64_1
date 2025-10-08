package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class n7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p7 f112595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f112596e;

    public n7(p7 p7Var, View view) {
        this.f112595d = p7Var;
        this.f112596e = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p7 p7Var = this.f112595d;
        od2.g1 g1Var = p7Var.P;
        Context context = p7Var.f111497e;
        if (g1Var.v(context)) {
            od2.g1 g1Var2 = p7Var.P;
            Iterator it = g1Var2.f318174i.iterator();
            boolean z16 = true;
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
                String str = ((qb2.ee) next).f334311a;
                ((dz0.d2) paVar).getClass();
                kotlin.jvm.internal.o.g(str, "str");
                ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).getClass();
                if (com.tencent.mm.smiley.w1.ga().da(str)) {
                    g1Var2.notifyItemChanged(i16, g1Var2.f318172g);
                    z16 = false;
                } else {
                    g1Var2.notifyItemChanged(i16, g1Var2.f318173h);
                }
                i16 = i17;
            }
            if (z16) {
                p7Var.I.R3(false);
                d0.h(p7Var, false, 1, null);
                Object systemService = context.getSystemService("input_method");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(p7Var.u().getWindowToken(), 0);
                g1Var2.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it5 = g1Var2.f318174i.iterator();
                while (it5.hasNext()) {
                    qb2.ee eeVar = (qb2.ee) it5.next();
                    if ((eeVar.f334311a.length() > 0) && eeVar.f334313c != 1) {
                        arrayList.add(eeVar.f334311a);
                    }
                }
                tb2.e eVar = p7Var.H;
                long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
                long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                String userName = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
                m7 m7Var = new m7(p7Var, this.f112596e);
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(userName, "userName");
                ma5.g gVarJ = new rb2.l2(arrayList, System.currentTimeMillis(), j16, j17, userName, null, 32, null).j();
                gVarJ.K(new jd2.b(m7Var));
                if (context instanceof MMActivity) {
                    gVarJ.m((c65.b) context);
                }
            }
        }
    }
}
