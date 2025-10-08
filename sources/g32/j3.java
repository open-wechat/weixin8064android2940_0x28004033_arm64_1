package g32;

import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.xm2;
import wq4.xq2;
import wq4.yq2;

/* loaded from: classes2.dex */
public final class j3 extends qp2.j {

    /* renamed from: t */
    public final y6 f235524t;

    /* renamed from: u */
    public final String f235525u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(y6 params, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(params, "params");
        this.f235524t = params;
        this.f235525u = "Finder.CgiFinderThank";
        xq2 xq2Var = new xq2();
        String str = params.f235820b;
        xq2Var.set(2, str);
        xq2Var.set(3, Integer.valueOf(params.f235822d));
        xq2Var.set(6, Integer.valueOf(params.f235819a ? 1 : 2));
        String str2 = params.f235821c;
        xq2Var.set(4, str2);
        xq2Var.set(7, Integer.valueOf(params.f235823e));
        Long l16 = params.f235824f;
        if (l16 != null) {
            xq2Var.set(5, Long.valueOf(l16.longValue()));
        }
        Long l17 = params.f235825g;
        if (l17 != null) {
            xq2Var.set(8, Long.valueOf(l17.longValue()));
        }
        xm2 xm2Var = params.f235826h;
        if (xm2Var != null) {
            xq2Var.set(9, xm2Var);
        }
        xq2Var.set(1, i4.f235504a.b(3867, al2Var));
        rq0 rq0Var = (rq0) xq2Var.getCustom(1);
        if (rq0Var != null) {
            al2 al2Var2 = this.f338750n;
            rq0Var.set(1, Integer.valueOf(al2Var2 != null ? al2Var2.getInteger(5) : 0));
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xq2Var;
        yq2 yq2Var = new yq2();
        yq2Var.set(0, new kd());
        kd kdVar = (kd) yq2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = yq2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderthank";
        lVar.f66577d = 7283;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderThank init, username=");
        sb6.append(str);
        sb6.append(" opType=");
        sb6.append(xq2Var.getInteger(6));
        sb6.append(" scene=");
        rq0 rq0Var2 = (rq0) xq2Var.getCustom(1);
        sb6.append(rq0Var2 != null ? Integer.valueOf(rq0Var2.getInteger(1)) : null);
        sb6.append(" wxUsername=");
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderThank", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r5, int r6, java.lang.String r7, com.tencent.mm.protobuf.f r8, com.tencent.mm.modelbase.n1 r9) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4 = this;
            wq4.yq2 r8 = (wq4.yq2) r8
            java.lang.String r9 = "resp"
            kotlin.jvm.internal.o.g(r8, r9)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "onCgiEnd errType "
            r8.<init>(r9)
            r8.append(r5)
            java.lang.String r9 = ", errCode "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = ", errMsg "
            r8.append(r9)
            r8.append(r7)
            r7 = 32
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = r4.f235525u
            r9 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r9)
            if (r5 != 0) goto Lca
            if (r6 != 0) goto Lca
            g32.y6 r5 = r4.f235524t
            java.lang.Long r6 = r5.f235824f
            if (r6 == 0) goto L8f
            long r6 = r6.longValue()
            java.lang.Class<dz0.w6> r0 = dz0.w6.class
            bv4.m r0 = bv4.n0.c(r0)
            dz0.w6 r0 = (dz0.w6) r0
            r1 = 2
            ht4.l0 r0 = r0.Rd(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = gl.r4.T2
            java.lang.String r2 = "SELECT rowid, * FROM "
            java.lang.String r3 = "FinderIdentityMsg"
            java.lang.String r2 = r2.concat(r3)
            r1.append(r2)
            java.lang.String r2 = " WHERE svrMentionId = "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r7 = 0
            java.lang.String[] r7 = new java.lang.String[r7]
            android.database.Cursor r6 = r0.rawQuery(r6, r7)
            if (r6 == 0) goto L8f
            boolean r7 = r6.moveToNext()     // Catch: java.lang.Throwable -> L88
            if (r7 == 0) goto L84
            gl.dd r7 = new gl.dd     // Catch: java.lang.Throwable -> L88
            r7.<init>()     // Catch: java.lang.Throwable -> L88
            r7.convertFrom(r6)     // Catch: java.lang.Throwable -> L88
            ai5.b.a(r6, r9)
            goto L90
        L84:
            ai5.b.a(r6, r9)
            goto L8f
        L88:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L8a
        L8a:
            r7 = move-exception
            ai5.b.a(r6, r5)
            throw r7
        L8f:
            r7 = r9
        L90:
            if (r7 == 0) goto Lca
            int r6 = r7.field_extFlag
            boolean r5 = r5.f235819a
            if (r5 == 0) goto L9b
            r5 = r6 | 32
            goto L9d
        L9b:
            r5 = r6 & (-33)
        L9d:
            r7.field_extFlag = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "CgiFinderThank updateExtFlag mentionId="
            r5.<init>(r0)
            long r0 = r7.field_svrMentionId
            r5.append(r0)
            java.lang.String r0 = " originalFlag="
            r5.append(r0)
            r5.append(r6)
            java.lang.String r6 = " newFlag="
            r5.append(r6)
            int r6 = r7.field_extFlag
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r5, r9)
            dl2.x r5 = dl2.y.f214881a
            r6 = 1
            r5.l(r7, r6)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.j3.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
