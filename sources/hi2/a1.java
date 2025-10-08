package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import sf2.j5;

/* loaded from: classes2.dex */
public final class a1 extends d05.e implements y {

    /* renamed from: r */
    public static final g0 f261753r = new g0(null);

    /* renamed from: s */
    public static final oh5.g f261754s = oh5.h.a(f0.f261801d);

    /* renamed from: d */
    public final List f261755d = new ArrayList();

    /* renamed from: e */
    public final zk5.w f261756e;

    /* renamed from: f */
    public a0 f261757f;

    /* renamed from: g */
    public a0 f261758g;

    /* renamed from: h */
    public a0 f261759h;

    /* renamed from: i */
    public a0 f261760i;

    /* renamed from: m */
    public a0 f261761m;

    /* renamed from: n */
    public s65.m1 f261762n;

    /* renamed from: o */
    public final oh5.g f261763o;

    /* renamed from: p */
    public final kotlinx.coroutines.flow.j f261764p;

    /* renamed from: q */
    public final oh5.g f261765q;

    public a1() {
        zk5.w wVarA = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
        this.f261756e = wVarA;
        this.f261763o = oh5.h.a(new q0(this));
        this.f261764p = new kotlinx.coroutines.flow.e(wVarA, false, null, 0, null, 28, null);
        this.f261765q = oh5.h.a(new k0(this));
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new e0(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object A3(hi2.a1 r5, di5.l r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof hi2.h0
            if (r0 == 0) goto L16
            r0 = r7
            hi2.h0 r0 = (hi2.h0) r0
            int r1 = r0.f261811g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f261811g = r1
            goto L1b
        L16:
            hi2.h0 r0 = new hi2.h0
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r5 = r0.f261809e
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f261811g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            long r6 = r0.f261808d
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            long r3 = nt0.kc.c()
            r0.f261808d = r3
            r0.f261811g = r2
            java.lang.Object r5 = r6.invoke(r0)
            if (r5 != r7) goto L46
            goto L51
        L46:
            r6 = r3
        L47:
            long r0 = nt0.kc.c()
            long r0 = r0 - r6
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r0)
        L51:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.a1.A3(hi2.a1, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List B3() {
        return this.f261755d;
    }

    public final List C3(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f261755d) {
            if (clazz.isInstance(j5Var)) {
                arrayList.add(j5Var);
            }
        }
        return arrayList;
    }

    public void D3(j5 data, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        arrayList.add(data);
        d05.e.launch$default(this, null, null, new l0(this, new b0(arrayList, i16, 0L, z16, 4, null), null), 3, null);
    }

    public final void E3(di5.l observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        d05.e.launch$default(this, null, null, new t0(this, observer, null), 3, null);
    }

    public void F3(u event) {
        kotlin.jvm.internal.o.g(event, "event");
        d05.e.launch$default(this, null, null, new u0(this, event, null), 3, null);
    }

    public final Object G3(x xVar, Continuation continuation) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zk5.y0 y0Var = this.f261756e;
        boolean zK = ((zk5.o) y0Var).k();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zK) {
            m2.j("Finder.NewLoader", "send is closed", null);
            return f0Var;
        }
        Object objP = ((zk5.o) y0Var).p(xVar, continuation);
        return objP == uh5.a.f373049d ? objP : f0Var;
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        jq1.d dVarA;
        super.onCleared();
        z[] zVarArr = new z[4];
        a0 a0Var = this.f261758g;
        zVarArr[0] = a0Var != null ? a0Var.getF116354h() : null;
        a0 a0Var2 = this.f261759h;
        zVarArr[1] = a0Var2 != null ? a0Var2.getF116354h() : null;
        a0 a0Var3 = this.f261761m;
        zVarArr[2] = a0Var3 != null ? a0Var3.getF116354h() : null;
        a0 a0Var4 = this.f261760i;
        zVarArr[3] = a0Var4 != null ? a0Var4.getF116354h() : null;
        m2.j("Finder.NewLoader", "clearFutureCache:4", null);
        for (int i16 = 0; i16 < 4; i16++) {
            z zVar = zVarArr[i16];
            if (zVar != null && (dVarA = jq1.c.f282100b.a().a(zVar)) != null) {
            }
        }
    }
}
