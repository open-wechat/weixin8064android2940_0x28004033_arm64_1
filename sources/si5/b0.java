package si5;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kk5.o0;
import kk5.u0;
import kk5.z0;
import kotlin.jvm.internal.i0;
import lj5.w0;
import ph5.p0;
import ph5.r0;
import ti5.t0;
import ti5.v0;
import ti5.v1;
import ti5.x1;

/* loaded from: classes14.dex */
public final class b0 implements vi5.b, vi5.f {

    /* renamed from: i */
    public static final /* synthetic */ ki5.v[] f356663i = {i0.e(new kotlin.jvm.internal.a0(i0.a(b0.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), i0.e(new kotlin.jvm.internal.a0(i0.a(b0.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), i0.e(new kotlin.jvm.internal.a0(i0.a(b0.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* renamed from: a */
    public final v0 f356664a;

    /* renamed from: b */
    public final e f356665b;

    /* renamed from: c */
    public final jk5.x f356666c;

    /* renamed from: d */
    public final o0 f356667d;

    /* renamed from: e */
    public final jk5.x f356668e;

    /* renamed from: f */
    public final jk5.a f356669f;

    /* renamed from: g */
    public final jk5.x f356670g;

    /* renamed from: h */
    public final jk5.v f356671h;

    public b0(v0 moduleDescriptor, jk5.c0 storageManager, di5.a settingsComputation) {
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(settingsComputation, "settingsComputation");
        this.f356664a = moduleDescriptor;
        this.f356665b = e.f356692a;
        jk5.u uVar = (jk5.u) storageManager;
        this.f356666c = uVar.b(settingsComputation);
        wi5.t tVar = new wi5.t(new t(moduleDescriptor, new sj5.c("java.io")), sj5.g.k("Serializable"), t0.f364912h, ti5.h.f364885e, ph5.b0.c(new u0(storageManager, new u(this))), x1.f364928a, false, storageManager);
        tVar.u0(dk5.r.f212256b, r0.f327433d, null);
        z0 z0VarK = tVar.k();
        kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
        this.f356667d = z0VarK;
        this.f356668e = uVar.b(new s(this, storageManager));
        this.f356669f = new jk5.g(uVar, new ConcurrentHashMap(3, 1.0f, 2), null);
        this.f356670g = uVar.b(new a0(this));
        this.f356671h = uVar.c(new v(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0240  */
    @Override // vi5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection a(sj5.g r20, ti5.g r21) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si5.b0.a(sj5.g, ti5.g):java.util.Collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi5.f
    public boolean b(ti5.g classDescriptor, v1 functionDescriptor) {
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        gj5.r rVarF = f(classDescriptor);
        if (rVarF == null || !((ui5.b) functionDescriptor).getAnnotations().A(vi5.g.f382937a)) {
            return true;
        }
        if (!g().f356715b) {
            return false;
        }
        String strA = w0.a(functionDescriptor, false, false, 3, null);
        gj5.e0 e0VarB = rVarF.B();
        sj5.g name = ((wi5.v) functionDescriptor).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        Collection collectionD = e0VarB.d(name, bj5.d.f16551d);
        if (!(collectionD instanceof Collection) || !collectionD.isEmpty()) {
            Iterator it = collectionD.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(w0.a((v1) it.next(), false, false, 3, null), strA)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vi5.b
    public Collection c(ti5.g classDescriptor) {
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        sj5.e eVarH = ak5.f.h(classDescriptor);
        e0 e0Var = e0.f356693a;
        boolean zA = e0Var.a(eVarH);
        o0 o0Var = this.f356667d;
        boolean zIsAssignableFrom = true;
        if (zA) {
            z0 z0Var = (z0) jk5.b0.a(this.f356668e, this, f356663i[1]);
            kotlin.jvm.internal.o.f(z0Var, "<get-cloneableType>(...)");
            return ph5.c0.i(z0Var, o0Var);
        }
        if (!e0Var.a(eVarH)) {
            sj5.b bVarG = d.f356677a.g(eVarH);
            if (bVarG == null) {
                zIsAssignableFrom = false;
            } else {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarG.b().b()));
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return zIsAssignableFrom ? ph5.b0.c(o0Var) : p0.f327427d;
    }

    @Override // vi5.b
    public Collection d(ti5.g classDescriptor) {
        gj5.r rVarF;
        Set setB;
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        boolean z16 = g().f356715b;
        r0 r0Var = r0.f327433d;
        return (!z16 || (rVarF = f(classDescriptor)) == null || (setB = rVarF.B().b()) == null) ? r0Var : setB;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0112  */
    @Override // vi5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection e(ti5.g r17) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si5.b0.e(ti5.g):java.util.Collection");
    }

    public final gj5.r f(ti5.g gVar) {
        sj5.b bVarG;
        sj5.c cVarB;
        if (gVar == null) {
            qi5.o.a(109);
            throw null;
        }
        sj5.g gVar2 = qi5.o.f337498e;
        if (qi5.o.c(gVar, qi5.w.f337528b) || !qi5.o.L(gVar)) {
            return null;
        }
        sj5.e eVarH = ak5.f.h(gVar);
        if (!eVarH.e() || (bVarG = d.f356677a.g(eVarH)) == null || (cVarB = bVarG.b()) == null) {
            return null;
        }
        ti5.g gVarB = ti5.s.b(g().f356714a, cVarB, bj5.d.f16551d);
        if (gVarB instanceof gj5.r) {
            return (gj5.r) gVarB;
        }
        return null;
    }

    public final k g() {
        return (k) jk5.b0.a(this.f356666c, this, f356663i[0]);
    }
}
