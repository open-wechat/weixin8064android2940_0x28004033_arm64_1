package vz4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class a0 implements d8 {

    /* renamed from: d, reason: collision with root package name */
    public final int f387592d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.model.app.d f387593e;

    public a0(i8 i8Var) {
        com.tencent.mm.pluginsdk.model.app.e eVarAa;
        this.f387592d = b45.z.f12482a.a(i8Var);
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = null;
        if (i8Var != null && (eVarAa = l5.aa()) != null) {
            dVarR0 = eVarAa.R0(i8Var.getMsgId(), i8Var.V0());
        }
        this.f387593e = dVarR0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Override // com.tencent.mm.storage.d8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U(java.lang.Object r4) {
        /*
            r3 = this;
            vz4.a0 r4 = (vz4.a0) r4
            java.lang.String r0 = "other"
            kotlin.jvm.internal.o.g(r4, r0)
            int r0 = r3.f387592d
            int r1 = r4.f387592d
            r2 = 0
            if (r0 != r1) goto L26
            r0 = 1
            com.tencent.mm.pluginsdk.model.app.d r1 = r3.f387593e
            if (r1 == 0) goto L22
            com.tencent.mm.pluginsdk.model.app.d r4 = r4.f387593e
            boolean r4 = r1.compareContent(r4)
            if (r4 != r0) goto L1d
            r4 = r0
            goto L1e
        L1d:
            r4 = r2
        L1e:
            if (r4 != r0) goto L22
            r4 = r0
            goto L23
        L22:
            r4 = r2
        L23:
            if (r4 == 0) goto L26
            r2 = r0
        L26:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.a0.U(java.lang.Object):boolean");
    }
}
