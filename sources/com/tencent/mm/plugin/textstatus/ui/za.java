package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class za extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cb f164488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f164489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(cb cbVar, t1 t1Var) {
        super(1);
        this.f164488d = cbVar;
        this.f164489e = t1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            com.tencent.mm.plugin.textstatus.ui.cb r0 = r8.f164488d
            java.lang.String r1 = r0.f163851d
            r2 = 1
            r3 = 0
            r4 = 0
            if (r9 > 0) goto L5c
            com.tencent.mm.plugin.textstatus.ui.t1 r9 = r8.f164489e
            if (r9 == 0) goto L1b
            r5 = 2131320709(0x7f095f85, float:1.826002E38)
            java.lang.Object r9 = r9.getTag(r5)
            goto L1c
        L1b:
            r9 = r3
        L1c:
            boolean r5 = r9 instanceof java.lang.Integer
            if (r5 == 0) goto L23
            java.lang.Integer r9 = (java.lang.Integer) r9
            goto L24
        L23:
            r9 = r3
        L24:
            if (r9 == 0) goto L2b
            int r9 = r9.intValue()
            goto L2c
        L2b:
            r9 = r4
        L2c:
            java.util.ArrayList r5 = r0.f163855h
            int r5 = r5.size()
            if (r9 < 0) goto L5c
            java.util.ArrayList r6 = r0.f163855h
            int r6 = r6.size()
            if (r9 >= r6) goto L5c
            java.util.ArrayList r6 = r0.f163855h
            r6.remove(r9)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "checkRefreshMultiCardViewAfterDelete: willDeleteMultiCardView, oldConvertDataSize="
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = ", remove pos="
            r6.append(r5)
            r6.append(r9)
            java.lang.String r9 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r3)
            r9 = r2
            goto L5d
        L5c:
            r9 = r4
        L5d:
            java.util.ArrayList r5 = r0.f163855h
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.L0(r5)
            if (r5 != 0) goto L82
            java.util.ArrayList r5 = r0.f163855h
            int r5 = r5.size()
            if (r5 != r2) goto L78
            java.util.ArrayList r5 = r0.f163855h
            java.lang.Object r5 = r5.get(r4)
            boolean r5 = r5 instanceof x54.a
            if (r5 == 0) goto L78
            goto L82
        L78:
            if (r9 == 0) goto L8f
            androidx.recyclerview.widget.c2 r9 = r0.f163853f
            if (r9 == 0) goto L8e
            r9.notifyDataSetChanged()
            goto L8e
        L82:
            java.lang.String r9 = "checkRefreshMultiCardViewAfterDelete: finish"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r3)
            androidx.appcompat.app.AppCompatActivity r9 = r0.getActivity()
            r9.finish()
        L8e:
            r2 = r4
        L8f:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.za.invoke(java.lang.Object):java.lang.Object");
    }
}
