package w72;

import com.tencent.mm.R;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.q2;
import qd2.m0;
import s72.l2;
import wq4.cu2;
import wq4.ri1;

/* loaded from: classes2.dex */
public final class m extends b {

    /* renamed from: b, reason: collision with root package name */
    public final String f389557b;

    /* renamed from: c, reason: collision with root package name */
    public long f389558c;

    /* renamed from: d, reason: collision with root package name */
    public String f389559d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f389560e;

    /* renamed from: f, reason: collision with root package name */
    public ri1 f389561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f389557b = "LiveExpOneItem";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w72.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(android.view.View r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w72.m.a(android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // w72.b
    public int c() {
        return R.layout.aqs;
    }

    @Override // w72.b
    public int e() {
        return 2;
    }

    @Override // w72.b
    public String f() {
        cu2 cu2Var;
        i2 i2Var;
        l2 l2Var = (l2) this.f389527a.a(l2.class);
        String string = null;
        qd2.t tVar = (l2Var == null || (i2Var = l2Var.f353095f) == null) ? null : (qd2.t) ((g3) i2Var).getValue();
        m0 m0Var = tVar instanceof m0 ? (m0) tVar : null;
        if (m0Var != null && (cu2Var = m0Var.f335606v) != null) {
            string = cu2Var.getString(1);
        }
        return string == null ? "" : string;
    }

    @Override // w72.b
    public String g() {
        return this.f389557b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof w72.f
            if (r0 == 0) goto L13
            r0 = r6
            w72.f r0 = (w72.f) r0
            int r1 = r0.f389538g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f389538g = r1
            goto L18
        L13:
            w72.f r0 = new w72.f
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f389536e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f389538g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f389535d
            w72.m r0 = (w72.m) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            wq4.ri1 r6 = r5.f389561f
            if (r6 != 0) goto L52
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            w72.g r2 = new w72.g
            r4 = 0
            r2.<init>(r5, r4)
            r0.f389535d = r5
            r0.f389538g = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r0 = r5
        L4e:
            wq4.ri1 r6 = (wq4.ri1) r6
            r0.f389561f = r6
        L52:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w72.m.i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(android.view.View r29, wq4.an0 r30, wq4.cu2 r31, kotlin.coroutines.Continuation r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w72.m.j(android.view.View, wq4.an0, wq4.cu2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
