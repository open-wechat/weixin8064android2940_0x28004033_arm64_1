package i1;

import android.content.Context;
import android.graphics.Canvas;
import j1.d4;
import j1.d5;
import j1.p4;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.x0;
import ph5.h0;
import q2.o0;

/* loaded from: classes12.dex */
public final class b extends w implements d4 {

    /* renamed from: e */
    public final boolean f266078e;

    /* renamed from: f */
    public final float f266079f;

    /* renamed from: g */
    public final d5 f266080g;

    /* renamed from: h */
    public final d5 f266081h;

    /* renamed from: i */
    public final t f266082i;

    /* renamed from: m */
    public final u2 f266083m;

    /* renamed from: n */
    public final u2 f266084n;

    /* renamed from: o */
    public long f266085o;

    /* renamed from: p */
    public int f266086p;

    /* renamed from: q */
    public final di5.a f266087q;

    public b(boolean z16, float f16, d5 d5Var, d5 d5Var2, t tVar, kotlin.jvm.internal.i iVar) {
        super(z16, d5Var2);
        this.f266078e = z16;
        this.f266079f = f16;
        this.f266080g = d5Var;
        this.f266081h = d5Var2;
        this.f266082i = tVar;
        this.f266083m = r4.c(null, null, 2, null);
        this.f266084n = r4.c(Boolean.TRUE, null, 2, null);
        this.f266085o = z1.k.f441025b;
        this.f266086p = -1;
        this.f266087q = new a(this);
    }

    @Override // j1.d4
    public void a() {
    }

    @Override // w0.s1
    public void b(c2.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        o0 o0Var = (o0) fVar;
        this.f266085o = o0Var.a();
        float f16 = this.f266079f;
        this.f266086p = Float.isNaN(f16) ? fi5.d.b(s.a(fVar, this.f266078e, o0Var.a())) : o0Var.J(f16);
        long j16 = ((a2.y) this.f266080g.getValue()).f779a;
        float f17 = ((j) this.f266081h.getValue()).f266127d;
        o0Var.b();
        f(fVar, f16, j16);
        a2.u uVarA = ((c2.b) o0Var.f332451d.f19074e).a();
        ((Boolean) ((p4) this.f266084n).getValue()).booleanValue();
        v vVar = (v) ((p4) this.f266083m).getValue();
        if (vVar != null) {
            vVar.e(o0Var.a(), this.f266086p, j16, f17);
            Canvas canvas = a2.c.f688a;
            kotlin.jvm.internal.o.g(uVarA, "<this>");
            vVar.draw(((a2.b) uVarA).f684a);
        }
    }

    @Override // j1.d4
    public void c() {
        h();
    }

    @Override // j1.d4
    public void d() {
        h();
    }

    @Override // i1.w
    public void e(y0.r interaction, x0 scope) {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        kotlin.jvm.internal.o.g(scope, "scope");
        t tVar = this.f266082i;
        tVar.getClass();
        u uVar = tVar.f266160g;
        uVar.getClass();
        v rippleHostView = (v) ((LinkedHashMap) uVar.f266162a).get(this);
        if (rippleHostView == null) {
            rippleHostView = (v) h0.B(tVar.f266159f);
            Map map = uVar.f266163b;
            if (rippleHostView == null) {
                int i16 = tVar.f266161h;
                List list = tVar.f266158e;
                if (i16 > ph5.c0.h(list)) {
                    Context context = tVar.getContext();
                    kotlin.jvm.internal.o.f(context, "context");
                    rippleHostView = new v(context);
                    tVar.addView(rippleHostView);
                    ((ArrayList) list).add(rippleHostView);
                } else {
                    rippleHostView = (v) ((ArrayList) list).get(tVar.f266161h);
                    kotlin.jvm.internal.o.g(rippleHostView, "rippleHostView");
                    b bVar = (b) ((LinkedHashMap) map).get(rippleHostView);
                    if (bVar != null) {
                        ((p4) bVar.f266083m).setValue(null);
                        uVar.a(bVar);
                        rippleHostView.c();
                    }
                }
                int i17 = tVar.f266161h;
                if (i17 < tVar.f266157d - 1) {
                    tVar.f266161h = i17 + 1;
                } else {
                    tVar.f266161h = 0;
                }
            }
            uVar.f266162a.put(this, rippleHostView);
            map.put(rippleHostView, this);
        }
        rippleHostView.b(interaction, this.f266078e, this.f266085o, this.f266086p, ((a2.y) this.f266080g.getValue()).f779a, ((j) this.f266081h.getValue()).f266127d, this.f266087q);
        ((p4) this.f266083m).setValue(rippleHostView);
    }

    @Override // i1.w
    public void g(y0.r interaction) {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        v vVar = (v) ((p4) this.f266083m).getValue();
        if (vVar != null) {
            vVar.d();
        }
    }

    public final void h() {
        t tVar = this.f266082i;
        tVar.getClass();
        ((p4) this.f266083m).setValue(null);
        u uVar = tVar.f266160g;
        uVar.getClass();
        v vVar = (v) ((LinkedHashMap) uVar.f266162a).get(this);
        if (vVar != null) {
            vVar.c();
            uVar.a(this);
            ((ArrayList) tVar.f266159f).add(vVar);
        }
    }
}
