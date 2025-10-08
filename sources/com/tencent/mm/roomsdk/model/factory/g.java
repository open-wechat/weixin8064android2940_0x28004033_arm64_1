package com.tencent.mm.roomsdk.model.factory;

import com.tencent.mm.modelbase.u0;

/* loaded from: classes7.dex */
public class g implements u0 {

    /* renamed from: d */
    public final /* synthetic */ h f181783d;

    public g(h hVar) {
        this.f181783d = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0075 A[PHI: r6
  0x0075: PHI (r6v1 int) = (r6v0 int), (r6v0 int), (r6v5 int), (r6v5 int) binds: [B:48:0x0032, B:49:0x0034, B:51:0x004e, B:53:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007c  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r5, int r6, java.lang.String r7, com.tencent.mm.modelbase.n1 r8) {
        /*
            r4 = this;
            com.tencent.mm.roomsdk.model.factory.h r7 = r4.f181783d
            lv0.k r0 = r7.f181784f
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L89
            rg0.j1.i()
            rg0.y r0 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r0 = r0.f345592b
            int r1 = r8.getType()
            com.tencent.mm.modelbase.u0 r2 = r7.f181785g
            r0.s(r1, r2)
            com.tencent.mm.ui.widget.dialog.r3 r0 = r7.f181772e
            if (r0 == 0) goto L23
            r0.dismiss()
        L23:
            ns4.b r0 = r7.f181771d
            if (r0 == 0) goto L89
            lv0.j r8 = (lv0.j) r8
            lv0.g r8 = r8.f300838e
            lv0.i r8 = r8.f300834b
            wq4.nq4 r8 = r8.f300836a
            java.lang.String r0 = ""
            r1 = 0
            if (r5 != 0) goto L75
            if (r6 != 0) goto L75
            wq4.oq4 r5 = r8.f405927e     // Catch: java.lang.Exception -> L63
            java.util.LinkedList r5 = r5.f406740e     // Catch: java.lang.Exception -> L63
            java.lang.Object r5 = r5.getLast()     // Catch: java.lang.Exception -> L63
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Exception -> L63
            int r6 = r5.intValue()     // Catch: java.lang.Exception -> L63
            wq4.oq4 r5 = r8.f405927e     // Catch: java.lang.Exception -> L63
            java.util.LinkedList r5 = r5.f406741f     // Catch: java.lang.Exception -> L63
            java.lang.Object r5 = r5.getLast()     // Catch: java.lang.Exception -> L63
            wq4.lq4 r5 = (wq4.lq4) r5     // Catch: java.lang.Exception -> L63
            if (r5 == 0) goto L75
            java.lang.String r8 = r5.f404323d     // Catch: java.lang.Exception -> L63
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)     // Catch: java.lang.Exception -> L63
            if (r8 != 0) goto L75
            java.lang.String r8 = r5.f404323d     // Catch: java.lang.Exception -> L63
            java.lang.String r5 = r5.f404324e     // Catch: java.lang.Exception -> L61
            if (r5 != 0) goto L5f
            r5 = r0
        L5f:
            r1 = r5
            goto L76
        L61:
            r5 = move-exception
            goto L65
        L63:
            r5 = move-exception
            r8 = r1
        L65:
            java.lang.String r5 = r5.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r2 = "MicroMsg.RoomCallbackFactory"
            java.lang.String r3 = "NetSceneSyncOplog %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r5)
            goto L76
        L75:
            r8 = r1
        L76:
            ns4.b r5 = r7.f181771d
            boolean r7 = r5 instanceof ns4.f
            if (r7 == 0) goto L85
            r7 = r5
            ns4.f r7 = (ns4.f) r7
            r7.f314069a = r6
            r7.f314070b = r1
            r7.f314071c = r8
        L85:
            r7 = 0
            r5.a(r7, r6, r0, r5)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.roomsdk.model.factory.g.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
