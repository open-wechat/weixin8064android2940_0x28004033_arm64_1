package vz4;

import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class g2 implements d8 {

    /* renamed from: d */
    public final i8 f387661d;

    /* renamed from: e */
    public final com.tencent.mm.modelimage.e0 f387662e;

    /* renamed from: f */
    public final int f387663f;

    /* renamed from: g */
    public final oh5.l f387664g;

    /* renamed from: h */
    public final uy4.b f387665h;

    /* renamed from: i */
    public final MsgQuoteItem f387666i;

    public g2(i8 i8Var, nx4.p pVar) {
        long j16;
        int iRound;
        int i16;
        int i17;
        this.f387661d = i8Var;
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(i8Var);
        this.f387662e = e0VarV2;
        if (e0VarV2 != null) {
            Float f16 = (Float) ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Pa().get(String.format("%s_%s", i8Var.V0(), Long.valueOf(i8Var.getMsgId())));
            if (f16 != null) {
                iRound = Math.round(f16.floatValue());
            } else {
                int i18 = e0VarV2.f66879d;
                int i19 = e0VarV2.f66878c;
                long j17 = e0VarV2.f66876a;
                ConcurrentHashMap concurrentHashMap = com.tencent.mm.modelimage.v1.f67090a;
                if (concurrentHashMap.containsKey(Long.valueOf(j17))) {
                    com.tencent.mm.modelimage.u1 u1Var = (com.tencent.mm.modelimage.u1) concurrentHashMap.get(Long.valueOf(e0VarV2.f66876a));
                    int i26 = (int) u1Var.f67086a;
                    i19 = (int) u1Var.f67087b;
                    i18 = i26;
                }
                if (e0VarV2.j()) {
                    com.tencent.mm.modelimage.e0 e0VarI2 = com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(e0VarV2.f66894s));
                    if (concurrentHashMap.containsKey(Long.valueOf(e0VarV2.f66894s))) {
                        com.tencent.mm.modelimage.u1 u1Var2 = (com.tencent.mm.modelimage.u1) concurrentHashMap.get(Long.valueOf(e0VarV2.f66894s));
                        i16 = (int) u1Var2.f67086a;
                        i17 = (int) u1Var2.f67087b;
                    } else {
                        i16 = e0VarI2.f66879d;
                        i17 = e0VarI2.f66878c;
                    }
                    int i27 = i16;
                    i19 = i17;
                    i18 = i27;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoLogic", "getUploadPercentage, %s, %s, %s", Long.valueOf(e0VarV2.f66876a), Integer.valueOf(i19), Integer.valueOf(i18));
                if (i18 > 0) {
                    j16 = 100;
                    if (i19 < i18) {
                        j16 = (i19 * 100) / i18;
                    }
                } else {
                    j16 = 0;
                }
                iRound = (int) j16;
            }
            this.f387663f = iRound;
        }
        this.f387664g = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Na(i8Var);
        uy4.b bVar = new uy4.b();
        this.f387665h = bVar;
        bVar.f376948r = uy4.a.f376933f;
        wn4.b bVar2 = new wn4.b();
        if (i8Var.j() != null) {
            bVar2.fromXml(i8Var.j());
            wn4.g gVarK = bVar2.k();
            if (gVarK != null && gVarK.o() > 0) {
                bVar.m(bVar2.k());
            }
        }
        String str = pVar.f315289a;
        this.f387666i = zz4.g.c(bVar, str == null ? "" : str);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x007f  */
    @Override // com.tencent.mm.storage.d8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U(java.lang.Object r7) {
        /*
            r6 = this;
            vz4.g2 r7 = (vz4.g2) r7
            java.lang.Class<qr.s0> r0 = qr.s0.class
            bv4.m r1 = bv4.n0.c(r0)
            qr.s0 r1 = (qr.s0) r1
            r2 = 0
            com.tencent.mm.modelimage.e0 r3 = r6.f387662e
            if (r3 == 0) goto L12
            java.lang.String r3 = r3.f66882g
            goto L13
        L12:
            r3 = r2
        L13:
            t30.b r1 = (t30.b) r1
            com.tencent.mm.storage.i8 r4 = r6.f387661d
            boolean r1 = r1.Ra(r4, r3)
            bv4.m r0 = bv4.n0.c(r0)
            qr.s0 r0 = (qr.s0) r0
            com.tencent.mm.storage.i8 r3 = r7.f387661d
            com.tencent.mm.modelimage.e0 r4 = r7.f387662e
            if (r4 == 0) goto L29
            java.lang.String r2 = r4.f66882g
        L29:
            t30.b r0 = (t30.b) r0
            boolean r0 = r0.Ra(r3, r2)
            r2 = 0
            if (r1 != r0) goto L85
            int r0 = r6.f387663f
            int r1 = r7.f387663f
            if (r0 != r1) goto L85
            oh5.l r0 = r6.f387664g
            java.lang.Object r0 = r0.f319907d
            oh5.l r1 = r7.f387664g
            java.lang.Object r1 = r1.f319907d
            if (r0 != r1) goto L85
            r0 = 1
            uy4.b r1 = r7.f387665h
            com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r7 = r7.f387666i
            uy4.b r3 = r6.f387665h
            com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r4 = r6.f387666i
            if (r4 != 0) goto L54
            if (r3 != 0) goto L54
            if (r7 != 0) goto L54
            if (r1 != 0) goto L54
            goto L7f
        L54:
            if (r4 == 0) goto L81
            if (r3 == 0) goto L81
            if (r7 == 0) goto L81
            if (r1 != 0) goto L5d
            goto L81
        L5d:
            wn4.g r5 = r3.k()
            if (r5 == 0) goto L76
            wn4.g r5 = r1.k()
            if (r5 == 0) goto L76
            wn4.g r3 = r3.k()
            wn4.g r1 = r1.k()
            boolean r1 = r3.compareContent(r1)
            goto L77
        L76:
            r1 = r2
        L77:
            boolean r7 = r4.a(r7)
            if (r7 == 0) goto L81
            if (r1 == 0) goto L81
        L7f:
            r7 = r0
            goto L82
        L81:
            r7 = r2
        L82:
            if (r7 == 0) goto L85
            r2 = r0
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.g2.U(java.lang.Object):boolean");
    }
}
