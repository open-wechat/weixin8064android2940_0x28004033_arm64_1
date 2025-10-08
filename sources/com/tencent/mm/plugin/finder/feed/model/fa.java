package com.tencent.mm.plugin.finder.feed.model;

import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;
import wq4.o41;
import wq4.p41;

/* loaded from: classes2.dex */
public final class fa {

    /* renamed from: d */
    public static final oh5.g f102003d;

    /* renamed from: e */
    public static final oh5.g f102004e;

    /* renamed from: f */
    public static final oh5.g f102005f;

    /* renamed from: a */
    public com.tencent.mm.protobuf.g f102006a;

    /* renamed from: b */
    public long f102007b;

    /* renamed from: c */
    public final ConcurrentHashMap f102008c = new ConcurrentHashMap();

    static {
        new da(null);
        f102003d = oh5.h.a(ca.f101892d);
        f102004e = oh5.h.a(ba.f101865d);
        f102005f = oh5.h.a(aa.f101840d);
    }

    public final void a(long j16, String str, al2 al2Var, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, di5.l lVar) {
        if (this.f102007b == j16) {
            vc5.g.c("MicroMsg.MegaVideoAutoPlayLoader", "try fetchAutoPlayFeed, itemId:" + j16 + " call back with cache");
            p41 p41Var = (p41) this.f102008c.get(Long.valueOf(j16));
            if (p41Var == null || lVar == null) {
                return;
            }
            lVar.invoke(p41Var);
            return;
        }
        vc5.g.c("MicroMsg.MegaVideoAutoPlayLoader", "try fetchAutoPlayFeed, itemId:" + j16);
        this.f102007b = j16;
        o41 o41Var = new o41();
        g32.i4 i4Var = g32.i4.f235504a;
        o41Var.set(1, i4Var.b(3688, al2Var));
        if (gVar == null) {
            gVar = this.f102006a;
        }
        o41Var.set(2, gVar);
        o41Var.set(9, 47);
        o41Var.set(3, Long.valueOf(j16));
        o41Var.set(7, str);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        Object obj = lVarC3.f319907d;
        if (!(((Number) obj).floatValue() == 0.0f)) {
            o41Var.set(5, Float.valueOf(((Number) obj).floatValue()));
        }
        Object obj2 = lVarC3.f319908e;
        if (!(((Number) obj2).floatValue() == 0.0f)) {
            o41Var.set(6, Float.valueOf(((Number) obj2).floatValue()));
        }
        o41Var.set(14, i4Var.m());
        o41Var.set(33, gVar2);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = o41Var;
        lVar2.f66575b = new p41();
        lVar2.f66576c = "/cgi-bin/micromsg-bin/findergetrelatedlist";
        lVar2.f66577d = 3688;
        com.tencent.mm.modelbase.c3.d(lVar2.a(), new ea(this, j16, lVar), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.protocal.protobuf.FinderObject c(long r9) {
        /*
            r8 = this;
            java.util.concurrent.ConcurrentHashMap r0 = r8.f102008c
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            java.lang.Object r0 = r0.get(r1)
            wq4.p41 r0 = (wq4.p41) r0
            r1 = 0
            if (r0 == 0) goto L6d
            r2 = 1
            java.util.LinkedList r0 = r0.getList(r2)
            if (r0 == 0) goto L6d
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.tencent.mm.protocal.protobuf.FinderObject r4 = (com.tencent.mm.protocal.protobuf.FinderObject) r4
            long r5 = r4.getId()
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            r6 = 0
            if (r5 == 0) goto L68
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r5 = r4.getObjectDesc()
            r7 = 4
            if (r5 == 0) goto L3f
            int r5 = r5.getMediaType()
            if (r5 != r7) goto L3f
            r5 = r2
            goto L40
        L3f:
            r5 = r6
        L40:
            if (r5 != 0) goto L64
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r4 = r4.getObjectDesc()
            if (r4 == 0) goto L5e
            java.util.LinkedList r4 = r4.getMedia()
            if (r4 == 0) goto L5e
            java.lang.Object r4 = ph5.n0.X(r4)
            com.tencent.mm.protocal.protobuf.FinderMedia r4 = (com.tencent.mm.protocal.protobuf.FinderMedia) r4
            if (r4 == 0) goto L5e
            int r4 = r4.getMediaType()
            if (r4 != r7) goto L5e
            r4 = r2
            goto L5f
        L5e:
            r4 = r6
        L5f:
            if (r4 == 0) goto L62
            goto L64
        L62:
            r4 = r6
            goto L65
        L64:
            r4 = r2
        L65:
            if (r4 == 0) goto L68
            r6 = r2
        L68:
            if (r6 == 0) goto L1a
            r1 = r3
        L6b:
            com.tencent.mm.protocal.protobuf.FinderObject r1 = (com.tencent.mm.protocal.protobuf.FinderObject) r1
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.fa.c(long):com.tencent.mm.protocal.protobuf.FinderObject");
    }
}
