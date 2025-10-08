package q23;

import android.os.SystemClock;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f332659e;

    public y0(b1 b1Var, List list) {
        this.f332658d = b1Var;
        this.f332659e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b1 b1Var = this.f332658d;
        AppBrandCommonBindingJni appBrandCommonBindingJni = b1Var.f332569t;
        j23.t tVar = b1Var.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        appBrandCommonBindingJni.notifyRuntimeReady(b1Var.A, tVar.d(), "");
        m2.j(b1Var.L, "ready to evaluate main scripts", null);
        List list = this.f332659e;
        if (list.isEmpty()) {
            y33.i.Lb(y33.j.f429387e, b1Var.A, "descriptors not found", "", null, 1.0f, 8, null);
            b1Var.K();
            return;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b1Var.I((l23.g0) it.next()));
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((s23.g) b1Var.F()).q0(new ArrayList(arrayList), (String) ((oh5.n) b1Var.H).getValue(), new x0(b1Var, jElapsedRealtime));
    }
}
