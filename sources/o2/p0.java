package o2;

import android.view.ViewGroup;
import androidx.compose.ui.platform.x5;
import j1.p4;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class p0 {

    /* renamed from: a */
    public final q2.w f316028a;

    /* renamed from: b */
    public j1.g1 f316029b;

    /* renamed from: c */
    public l2 f316030c;

    /* renamed from: d */
    public int f316031d;

    /* renamed from: e */
    public final Map f316032e;

    /* renamed from: f */
    public final Map f316033f;

    /* renamed from: g */
    public final k0 f316034g;

    /* renamed from: h */
    public final Map f316035h;

    /* renamed from: i */
    public final k2 f316036i;

    /* renamed from: j */
    public int f316037j;

    /* renamed from: k */
    public int f316038k;

    /* renamed from: l */
    public final String f316039l;

    public p0(q2.w root, l2 slotReusePolicy) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(slotReusePolicy, "slotReusePolicy");
        this.f316028a = root;
        this.f316030c = slotReusePolicy;
        this.f316032e = new LinkedHashMap();
        this.f316033f = new LinkedHashMap();
        this.f316034g = new k0(this);
        this.f316035h = new LinkedHashMap();
        this.f316036i = new k2(null, 1, null);
        this.f316039l = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing,, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public final void a(int i16) {
        this.f316037j = 0;
        q2.w wVar = this.f316028a;
        int i17 = (((k1.f) wVar.l()).f285534d.f285542f - this.f316038k) - 1;
        if (i16 <= i17) {
            k2 k2Var = this.f316036i;
            k2Var.clear();
            Map map = this.f316032e;
            if (i16 <= i17) {
                int i18 = i16;
                while (true) {
                    Object obj = ((LinkedHashMap) map).get((q2.w) ((k1.f) wVar.l()).get(i18));
                    kotlin.jvm.internal.o.d(obj);
                    k2Var.f316003d.add(((j0) obj).f315994a);
                    if (i18 == i17) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            this.f316030c.b(k2Var);
            while (i17 >= i16) {
                q2.w wVar2 = (q2.w) ((k1.f) wVar.l()).get(i17);
                Object obj2 = ((LinkedHashMap) map).get(wVar2);
                kotlin.jvm.internal.o.d(obj2);
                j0 j0Var = (j0) obj2;
                Object obj3 = j0Var.f315994a;
                if (k2Var.contains(obj3)) {
                    q2.e0 e0Var = q2.e0.NotUsed;
                    wVar2.getClass();
                    wVar2.E = e0Var;
                    this.f316037j++;
                    ((p4) j0Var.f315998e).setValue(Boolean.FALSE);
                } else {
                    wVar.f332492q = true;
                    map.remove(wVar2);
                    j1.f1 f1Var = j0Var.f315996c;
                    if (f1Var != null) {
                        f1Var.dispose();
                    }
                    wVar.F(i17, 1);
                    wVar.f332492q = false;
                }
                this.f316033f.remove(obj3);
                i17--;
            }
        }
        b();
    }

    public final void b() {
        Map map = this.f316032e;
        int size = map.size();
        q2.w wVar = this.f316028a;
        if (!(size == wVar.l().size())) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + wVar.l().size() + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if (!((wVar.l().size() - this.f316037j) - this.f316038k >= 0)) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + wVar.l().size() + ". Reusable children " + this.f316037j + ". Precomposed children " + this.f316038k).toString());
        }
        Map map2 = this.f316035h;
        if (map2.size() == this.f316038k) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f316038k + ". Map size " + map2.size()).toString());
    }

    public final void c(q2.w container, Object obj, di5.p pVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f316032e;
        Object j0Var = linkedHashMap.get(container);
        if (j0Var == null) {
            di5.p pVar2 = j.f315993a;
            j0Var = new j0(obj, j.f315993a, null, 4, null);
            linkedHashMap.put(container, j0Var);
        }
        j0 j0Var2 = (j0) j0Var;
        j1.f1 f1Var = j0Var2.f315996c;
        boolean zC = f1Var != null ? f1Var.c() : true;
        if (j0Var2.f315995b != pVar || zC || j0Var2.f315997d) {
            kotlin.jvm.internal.o.g(pVar, "<set-?>");
            j0Var2.f315995b = pVar;
            t1.m mVarG = t1.z.g((t1.m) t1.z.f360213a.a(), null);
            try {
                t1.m mVarI = mVarG.i();
                try {
                    q2.w wVar = this.f316028a;
                    wVar.f332492q = true;
                    di5.p pVar3 = j0Var2.f315995b;
                    j1.f1 f1VarA = j0Var2.f315996c;
                    j1.g1 g1Var = this.f316029b;
                    if (g1Var == null) {
                        throw new IllegalStateException("parent composition reference not set".toString());
                    }
                    q1.a aVarC = q1.i.c(-34810602, true, new o0(j0Var2, pVar3));
                    if (f1VarA == null || f1VarA.a()) {
                        ViewGroup.LayoutParams layoutParams = x5.f6509a;
                        kotlin.jvm.internal.o.g(container, "container");
                        f1VarA = j1.k1.a(new q2.c2(container), g1Var);
                    }
                    f1VarA.b(aVarC);
                    j0Var2.f315996c = f1VarA;
                    wVar.f332492q = false;
                    mVarG.c();
                    j0Var2.f315997d = false;
                } finally {
                    mVarG.o(mVarI);
                }
            } catch (Throwable th6) {
                mVarG.c();
                throw th6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final q2.w d(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.p0.d(java.lang.Object):q2.w");
    }
}
