package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes12.dex */
public abstract class a1 {

    /* renamed from: a */
    public static final j1.g3 f6186a = new j1.b2(j1.v2.f275822a, m0.f6314d);

    /* renamed from: b */
    public static final j1.g3 f6187b = j1.n1.c(n0.f6343d);

    /* renamed from: c */
    public static final j1.g3 f6188c = j1.n1.c(o0.f6360d);

    /* renamed from: d */
    public static final j1.g3 f6189d = j1.n1.c(p0.f6367d);

    /* renamed from: e */
    public static final j1.g3 f6190e = j1.n1.c(q0.f6374d);

    /* renamed from: f */
    public static final j1.g3 f6191f = j1.n1.c(r0.f6396d);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    public static final void a(AndroidComposeView owner, di5.p content, j1.o oVar, int i16) {
        ?? r06;
        LinkedHashMap linkedHashMap;
        boolean z16;
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1396852028);
        Context context = owner.getContext();
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = j1.r4.b(context.getResources().getConfiguration(), j1.v2.f275822a);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        y0Var.U(1157296644);
        boolean zE = y0Var.e(u2Var);
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj2) {
            objY2 = new s0(u2Var);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        owner.setConfigurationChangeObserver((di5.l) objY2);
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj2) {
            kotlin.jvm.internal.o.f(context, "context");
            objY3 = new n1(context);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        n1 n1Var = (n1) objY3;
        m viewTreeOwners = owner.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        y0Var.U(-492369756);
        Object objY4 = y0Var.y();
        h5.f owner2 = viewTreeOwners.f6313b;
        if (objY4 == obj2) {
            kotlin.jvm.internal.o.g(owner2, "owner");
            Object parent = owner.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view = (View) parent;
            Object tag = view.getTag(R.id.c8z);
            String id6 = tag instanceof String ? (String) tag : null;
            if (id6 == null) {
                id6 = String.valueOf(view.getId());
            }
            kotlin.jvm.internal.o.g(id6, "id");
            String str = s1.s.class.getSimpleName() + ':' + id6;
            h5.b savedStateRegistry = owner2.getSavedStateRegistry();
            Bundle bundleA = savedStateRegistry.a(str);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                Set<String> setKeySet = bundleA.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "this.keySet()");
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    String key = (String) it.next();
                    Iterator it5 = it;
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(key);
                    if (parcelableArrayList == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                    }
                    kotlin.jvm.internal.o.f(key, "key");
                    linkedHashMap.put(key, parcelableArrayList);
                    it = it5;
                    bundleA = bundleA;
                }
            } else {
                linkedHashMap = null;
            }
            t2 t2Var = t2.f6422d;
            j1.g3 g3Var = s1.w.f351421a;
            s1.u uVar = new s1.u(linkedHashMap, t2Var);
            try {
                savedStateRegistry.b(str, new s2(uVar));
                z16 = true;
            } catch (IllegalArgumentException unused) {
                z16 = false;
            }
            q2 q2Var = new q2(uVar, new r2(z16, savedStateRegistry, str));
            y0Var.g0(q2Var);
            objY4 = q2Var;
            r06 = 0;
        } else {
            r06 = 0;
        }
        y0Var.o(r06);
        q2 q2Var2 = (q2) objY4;
        j1.c2.a(oh5.f0.f319900a, new u0(q2Var2), y0Var, r06);
        kotlin.jvm.internal.o.f(context, "context");
        Object obj3 = (Configuration) u2Var.getValue();
        y0Var.U(-485908294);
        y0Var.U(-492369756);
        Object objY5 = y0Var.y();
        if (objY5 == obj2) {
            objY5 = new t2.c();
            y0Var.g0(objY5);
        }
        y0Var.o(false);
        t2.c cVar = (t2.c) objY5;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        y0Var.U(-492369756);
        Object objY6 = y0Var.y();
        if (objY6 == obj2) {
            y0Var.g0(obj3);
        } else {
            obj3 = objY6;
        }
        y0Var.o(false);
        h0Var.f292782d = obj3;
        y0Var.U(-492369756);
        Object objY7 = y0Var.y();
        if (objY7 == obj2) {
            objY7 = new z0(h0Var, cVar);
            y0Var.g0(objY7);
        }
        y0Var.o(false);
        j1.c2.a(cVar, new y0(context, (z0) objY7), y0Var, 8);
        y0Var.o(false);
        j1.g3 g3Var2 = f6186a;
        Configuration configuration = (Configuration) u2Var.getValue();
        kotlin.jvm.internal.o.f(configuration, "configuration");
        j1.n1.a(new j1.h3[]{g3Var2.b(configuration), f6187b.b(context), f6189d.b(viewTreeOwners.f6312a), f6190e.b(owner2), s1.w.f351421a.b(q2Var2), f6191f.b(owner.getView()), f6188c.b(cVar)}, q1.i.b(y0Var, 1471621628, true, new v0(owner, n1Var, content, i16)), y0Var, 56);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new w0(owner, content, i16);
        }
        Object obj4 = j1.e1.f275590a;
    }

    public static final Void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
