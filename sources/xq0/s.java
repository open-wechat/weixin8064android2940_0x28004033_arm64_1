package xq0;

import com.tencent.maas.MJMaasVersion;
import com.tencent.maas.camstudio.MJCamoSession;
import wq4.jf5;
import wq4.ki4;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f426691a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static final ki4 f426692b;

    static {
        jf5 jf5Var;
        ki4 ki4Var = new ki4();
        ki4Var.set(1, "Android");
        ki4Var.set(0, MJMaasVersion.VERSION_NUMBER);
        ki4Var.set(2, "0");
        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
        ki4Var.set(4, Boolean.valueOf(mu0.r.ga(4)));
        yf.c cVarV = MJCamoSession.v();
        int i16 = cVarV == null ? -1 : o.f426587a[cVarV.ordinal()];
        if (i16 != 1) {
            jf5Var = jf5.Resolution_720p;
            if (i16 != 2 && i16 == 3) {
                jf5Var = jf5.Resolution_1080p;
            }
        } else {
            jf5Var = jf5.Resolution_540p;
        }
        ki4Var.set(5, Integer.valueOf(jf5Var.f402345d));
        f426692b = ki4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.tencent.maas.camstudio.MJAIGCTaskInfo r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof xq0.p
            if (r0 == 0) goto L13
            r0 = r9
            xq0.p r0 = (xq0.p) r0
            int r1 = r0.f426615f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f426615f = r1
            goto L18
        L13:
            xq0.p r0 = new xq0.p
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f426613d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f426615f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L90
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.nio.ByteBuffer r9 = r8.f29373b
            r9.rewind()
            java.nio.ByteBuffer r9 = r8.f29373b
            int r2 = r9.remaining()
            java.lang.String r4 = "getTaskID(...)"
            java.lang.String r8 = r8.f29372a
            kotlin.jvm.internal.o.f(r8, r4)
            byte[] r2 = new byte[r2]
            r9.get(r2)
            r0.f426615f = r3
            com.tencent.mm.modelbase.i r9 = new com.tencent.mm.modelbase.i
            r9.<init>()
            com.tencent.mm.modelbase.l r3 = new com.tencent.mm.modelbase.l
            r3.<init>()
            wq4.qr0 r4 = new wq4.qr0
            r4.<init>()
            r5 = 2
            wq4.ki4 r6 = xq0.s.f426692b
            r4.set(r5, r6)
            r5 = 4
            r4.set(r5, r8)
            com.tencent.mm.protobuf.g r8 = ah0.b0.h(r2)
            r2 = 5
            r4.set(r2, r8)
            r3.f66574a = r4
            wq4.rr0 r8 = new wq4.rr0
            r8.<init>()
            r3.f66575b = r8
            r8 = 14378(0x382a, float:2.0148E-41)
            r3.f66577d = r8
            java.lang.String r8 = "/cgi-bin/micromsg-bin/findercancelaigctask"
            r3.f66576c = r8
            r8 = 0
            r3.f66578e = r8
            r3.f66579f = r8
            com.tencent.mm.modelbase.o r8 = r3.a()
            r9.k(r8)
            java.lang.Object r9 = ch0.h.b(r9, r0)
            if (r9 != r1) goto L90
            return r1
        L90:
            com.tencent.mm.modelbase.f r9 = (com.tencent.mm.modelbase.f) r9
            boolean r8 = r9.b()
            if (r8 == 0) goto L9a
            r8 = 0
            goto Lc7
        L9a:
            com.tencent.maas.instamovie.base.MJError r8 = new com.tencent.maas.instamovie.base.MJError
            com.tencent.maas.instamovie.base.MJError$MaasEC r0 = com.tencent.maas.instamovie.base.MJError.MaasEC.GeneralError
            int r0 = r0.getErrorCode()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "cgi error: "
            r1.<init>(r2)
            int r2 = r9.f66520a
            r1.append(r2)
            r2 = 32
            r1.append(r2)
            int r3 = r9.f66521b
            r1.append(r3)
            r1.append(r2)
            java.lang.String r9 = r9.f66522c
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r8.<init>(r0, r9)
        Lc7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.s.a(com.tencent.maas.camstudio.MJAIGCTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(com.tencent.maas.camstudio.MJAIGCSubmitRequest r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.s.b(com.tencent.maas.camstudio.MJAIGCSubmitRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.tencent.maas.camstudio.e c(int i16) {
        n[] nVarArr = n.f426569d;
        if (i16 == 40001) {
            return com.tencent.maas.camstudio.e.nMJAIGCResultCodeReject;
        }
        n[] nVarArr2 = n.f426569d;
        if (i16 == 40003) {
            return com.tencent.maas.camstudio.e.nMJAIGCResultCodeTimeout;
        }
        n[] nVarArr3 = n.f426569d;
        if (i16 == 40002) {
            return com.tencent.maas.camstudio.e.nMJAIGCResultCodeFailed;
        }
        n[] nVarArr4 = n.f426569d;
        if (i16 == 40004) {
            return com.tencent.maas.camstudio.e.nMJAIGCResultCodeInsecurity;
        }
        n[] nVarArr5 = n.f426569d;
        if (i16 == 40005) {
            return com.tencent.maas.camstudio.e.nMJAIGCResultCodeNoFace;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(com.tencent.maas.camstudio.MJAIGCTaskInfo r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.s.d(com.tencent.maas.camstudio.MJAIGCTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
