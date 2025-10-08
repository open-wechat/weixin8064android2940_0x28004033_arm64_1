package com.tencent.mm.plugin.backup.roambackup.roamlite;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import androidx.lifecycle.z;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMComposeActivity;
import ct0.a;
import di5.q;
import et0.c;
import fh1.d0;
import fh1.e0;
import fh1.g0;
import fh1.h0;
import fh1.p;
import fh1.r;
import fh1.u;
import fh1.v;
import fh1.w;
import h1.i;
import h1.k;
import h1.n1;
import h1.v4;
import i3.f;
import i3.s;
import j1.c2;
import j1.e;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.n;
import j1.o;
import j1.r4;
import j1.t4;
import j1.u2;
import j1.x4;
import j1.y0;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.flow.l;
import o2.f0;
import o2.s0;
import q1.h;
import q2.g;
import th5.m;
import v1.d;
import v1.t;
import w0.b;
import z0.a2;
import z0.a3;
import z0.j0;
import z0.t0;
import z0.y;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/roamlite/RoamLitePackageListUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "Lfh1/r;", "state", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class RoamLitePackageListUI extends MMComposeActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f87283g = 0;

    /* renamed from: e, reason: collision with root package name */
    public final i2 f87284e;

    /* renamed from: f, reason: collision with root package name */
    public final e3 f87285f;

    public RoamLitePackageListUI() {
        i2 i2VarA = h3.a(p.f229286a);
        this.f87284e = i2VarA;
        this.f87285f = l.b(i2VarA);
    }

    public static final void M6(RoamLitePackageListUI roamLitePackageListUI, o oVar, int i16) {
        RoamLitePackageListUI roamLitePackageListUI2;
        boolean z16;
        roamLitePackageListUI.getClass();
        y0 y0Var = (y0) oVar;
        y0Var.V(1773484831);
        Object obj = e1.f275590a;
        e3 e3Var = roamLitePackageListUI.f87285f;
        kotlin.jvm.internal.o.g(e3Var, "<this>");
        y0Var.U(-1439883919);
        m mVar = m.f364638d;
        Object value = ((k2) e3Var).getValue();
        y0Var.U(-606625098);
        x4 x4Var = new x4(mVar, e3Var, null);
        y0Var.U(-1703169085);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        if (objY == n.f275719a) {
            objY = r4.c(value, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        c2.d(e3Var, mVar, new t4(x4Var, u2Var, null), y0Var, 72);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(false);
        v1.p pVar = v1.p.f377778d;
        t tVarE = a3.e(pVar, 0.0f, 1, null);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t tVarC = b.c(tVarE, a.b(R.color.f35330a, context), null, 2, null);
        y0Var.U(-483455358);
        s0 s0VarA = j0.a(z0.p.f440847d, v1.a.f377758k, y0Var, 0);
        y0Var.U(-1323940314);
        g3 g3Var = m2.f6320e;
        f fVar = (f) y0Var.i(g3Var);
        g3 g3Var2 = m2.f6326k;
        s sVar = (s) y0Var.i(g3Var2);
        g3 g3Var3 = m2.f6330o;
        q4 q4Var = (q4) y0Var.i(g3Var3);
        g.P0.getClass();
        di5.a aVar = q2.f.f332387b;
        q qVarA = f0.a(tVarC);
        boolean z17 = y0Var.f275858b instanceof e;
        if (!z17) {
            j1.l.a();
            throw null;
        }
        y0Var.X();
        if (y0Var.L) {
            y0Var.j(aVar);
        } else {
            y0Var.i0();
        }
        y0Var.f275881y = false;
        di5.p pVar2 = q2.f.f332390e;
        h5.a(y0Var, s0VarA, pVar2);
        di5.p pVar3 = q2.f.f332389d;
        h5.a(y0Var, fVar, pVar3);
        di5.p pVar4 = q2.f.f332391f;
        h5.a(y0Var, sVar, pVar4);
        di5.p pVar5 = q2.f.f332392g;
        h5.a(y0Var, q4Var, pVar5);
        y0Var.n();
        ((h) qVarA).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        v1.b bVar = v1.a.f377759l;
        androidx.compose.ui.platform.e3 e3Var2 = androidx.compose.ui.platform.e3.f6234d;
        c.a(fh1.t.f229301d, new t0(bVar, e3Var2), null, null, false, "\u5237\u65b0\u5df2\u7ed1\u5b9a\u7684\u8bbe\u5907", null, y0Var, 196614, 92);
        z0.e3.a(a3.g(pVar, 8), y0Var, 6);
        t tVarE2 = a3.e(pVar, 0.0f, 1, null);
        y0Var.U(733328855);
        s0 s0VarC = y.c(v1.a.f377748a, false, y0Var, 0);
        y0Var.U(-1323940314);
        f fVar2 = (f) y0Var.i(g3Var);
        s sVar2 = (s) y0Var.i(g3Var2);
        q4 q4Var2 = (q4) y0Var.i(g3Var3);
        q qVarA2 = f0.a(tVarE2);
        if (!z17) {
            j1.l.a();
            throw null;
        }
        y0Var.X();
        if (y0Var.L) {
            y0Var.j(aVar);
        } else {
            y0Var.i0();
        }
        y0Var.f275881y = false;
        h5.a(y0Var, s0VarC, pVar2);
        h5.a(y0Var, fVar2, pVar3);
        h5.a(y0Var, sVar2, pVar4);
        h5.a(y0Var, q4Var2, pVar5);
        y0Var.n();
        ((h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-2137368960);
        r rVar = (r) u2Var.getValue();
        if (kotlin.jvm.internal.o.b(rVar, p.f229286a)) {
            y0Var.U(97708281);
            n1.a(new z0.q(v1.a.f377751d, false, e3Var2), 0L, 0.0f, y0Var, 0, 6);
            z16 = false;
            y0Var.o(false);
            roamLitePackageListUI2 = roamLitePackageListUI;
        } else if (rVar instanceof fh1.o) {
            y0Var.U(97708443);
            r rVar2 = (r) u2Var.getValue();
            kotlin.jvm.internal.o.e(rVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.roamlite.PackageListDataState.Error");
            roamLitePackageListUI2 = roamLitePackageListUI;
            roamLitePackageListUI2.K6(((fh1.o) rVar2).f229280a, new u(roamLitePackageListUI2), y0Var, 512);
            z16 = false;
            y0Var.o(false);
        } else {
            roamLitePackageListUI2 = roamLitePackageListUI;
            if (rVar instanceof fh1.q) {
                y0Var.U(97708661);
                r rVar3 = (r) u2Var.getValue();
                kotlin.jvm.internal.o.e(rVar3, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.roamlite.PackageListDataState.Success");
                roamLitePackageListUI2.L6(((fh1.q) rVar3).f229289a, v.f229305d, y0Var, 568);
                z16 = false;
                y0Var.o(false);
            } else {
                z16 = false;
                y0Var.U(97709374);
                y0Var.o(false);
            }
        }
        y0Var.o(z16);
        y0Var.o(z16);
        y0Var.o(true);
        y0Var.o(z16);
        y0Var.o(z16);
        y0Var.o(z16);
        y0Var.o(z16);
        y0Var.o(true);
        y0Var.o(z16);
        y0Var.o(z16);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new w(roamLitePackageListUI2, i16);
        }
    }

    public final void K6(String error, di5.a onRetry, o oVar, int i16) {
        int i17;
        y0 y0Var;
        kotlin.jvm.internal.o.g(error, "error");
        kotlin.jvm.internal.o.g(onRetry, "onRetry");
        y0 y0Var2 = (y0) oVar;
        y0Var2.V(-1230319723);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(error) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.e(onRetry) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = e1.f275590a;
            int i18 = t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            float f16 = 16;
            t tVarE = a2.e(a3.e(pVar, 0.0f, 1, null), f16);
            z0.p pVar2 = z0.p.f440844a;
            z0.e eVar = z0.p.f440849f;
            int i19 = d.f377760a;
            v1.b bVar = v1.a.f377759l;
            y0Var2.U(-483455358);
            s0 s0VarA = j0.a(eVar, bVar, y0Var2, 54);
            y0Var2.U(-1323940314);
            f fVar = (f) y0Var2.i(m2.f6320e);
            s sVar = (s) y0Var2.i(m2.f6326k);
            q4 q4Var = (q4) y0Var2.i(m2.f6330o);
            q2.f fVar2 = g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            q qVarA = f0.a(tVarE);
            if (!(y0Var2.f275858b instanceof e)) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var2, s0VarA, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var2, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var2, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var2, q4Var, q2.f.f332392g);
            y0Var2.n();
            ((h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            v4.c("Error: ".concat(error), null, ((i) y0Var2.i(k.f257533a)).c(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var2, 0, 0, 65530);
            z0.e3.a(a3.g(pVar, f16), y0Var2, 6);
            q qVar = fh1.c.f229238a;
            y0Var = y0Var2;
            h1.h.a(onRetry, null, false, null, null, null, null, null, null, fh1.c.f229238a, y0Var2, ((i17 >> 3) & 14) | 805306368, x41.g.CTRL_INDEX);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new fh1.s(this, error, onRetry, i16);
        }
    }

    public final void L6(List list, di5.p pVar, o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.V(1640259240);
        Object obj = e1.f275590a;
        int i17 = t.f377779a1;
        float f16 = 8;
        a1.f.a(a2.i(a3.e(v1.p.f377778d, 0.0f, 1, null), f16, 0.0f, f16, 0.0f, 10, null), null, null, false, null, null, null, false, new d0(list, pVar), y0Var, 6, 254);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new e0(this, list, pVar, i16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View getLayoutView() {
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(q1.i.c(-345292663, true, new fh1.f0(this)));
        return composeView;
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new h0(this));
        kotlinx.coroutines.l.d(z.a(this), null, null, new g0(this, null), 3, null);
    }
}
