package rc2;

import qb2.y8;

/* loaded from: classes3.dex */
public final class i1 extends y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f344217b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var, Class cls) {
        super(cls);
        this.f344217b = j1Var;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344217b.f344223m, "[polling] failed. retCode = " + i16 + ", errMsg = " + errMsg, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    @Override // qb2.y8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.protobuf.f r6) {
        /*
            r5 = this;
            wq4.u42 r6 = (wq4.u42) r6
            java.lang.String r0 = "result"
            kotlin.jvm.internal.o.g(r6, r0)
            rc2.j1 r0 = r5.f344217b
            java.lang.String r1 = r0.f344223m
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[polling] success , need replace = "
            r2.<init>(r3)
            r3 = 1
            int r4 = r6.getInteger(r3)
            r2.append(r4)
            java.lang.String r4 = ",result = "
            r2.append(r4)
            org.json.JSONObject r4 = ah0.b0.g(r6)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r4)
            r1 = 0
            com.tencent.mm.protobuf.g r1 = r6.getByteString(r1)
            r0.f344224n = r1
            r1 = 2
            java.util.LinkedList r1 = r6.getList(r1)
            if (r1 == 0) goto L63
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.jx1 r1 = (wq4.jx1) r1
            if (r1 == 0) goto L63
            int r2 = r1.getInteger(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer[] r3 = r0.f344225o
            boolean r2 = ph5.z.E(r3, r2)
            if (r2 == 0) goto L55
            goto L56
        L55:
            r1 = r4
        L56:
            if (r1 == 0) goto L63
            rc2.h1 r2 = new rc2.h1
            r2.<init>(r0, r1, r6)
            ah0.v.V(r2)
            oh5.f0 r6 = oh5.f0.f319900a
            goto L64
        L63:
            r6 = r4
        L64:
            if (r6 != 0) goto L6d
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData r6 = r0.f344227q
            r6.postValue(r4)
            r0.f344226p = r4
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rc2.i1.b(com.tencent.mm.protobuf.f):void");
    }
}
