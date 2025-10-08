package ww;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.w3;
import com.tencent.mm.vfs.w6;

@cv4.b
/* loaded from: classes7.dex */
public final class h extends ug0.o implements hs.a0 {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Ca(rn0.q r17, com.tencent.mm.pluginsdk.model.app.d r18, kotlin.coroutines.Continuation r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            boolean r3 = r2 instanceof ww.a
            if (r3 == 0) goto L19
            r3 = r2
            ww.a r3 = (ww.a) r3
            int r4 = r3.f417643g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f417643g = r4
            goto L1e
        L19:
            ww.a r3 = new ww.a
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.f417641e
            uh5.a r4 = uh5.a.f373049d
            int r5 = r3.f417643g
            r6 = 1
            java.lang.String r7 = ""
            if (r5 == 0) goto L3b
            if (r5 != r6) goto L33
            java.lang.Object r1 = r3.f417640d
            ww.h r1 = (ww.h) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L82
        L33:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3b:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r2 = r1.S
            int r5 = yy0.t1.f440489a
            if (r2 != 0) goto L46
            r10 = r7
            goto L47
        L46:
            r10 = r2
        L47:
            java.lang.String r2 = r1.f347475s
            if (r2 != 0) goto L4d
            r11 = r7
            goto L4e
        L4d:
            r11 = r2
        L4e:
            java.lang.String r2 = r1.f347423f
            if (r2 != 0) goto L54
            r12 = r7
            goto L55
        L54:
            r12 = r2
        L55:
            java.lang.String r2 = r1.f347455n
            if (r2 != 0) goto L5a
            r2 = r7
        L5a:
            java.lang.String r13 = r2.toLowerCase()
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r13, r2)
            java.lang.String r1 = r1.H
            if (r1 != 0) goto L6a
            r14 = r7
            goto L6b
        L6a:
            r14 = r1
        L6b:
            ww.c r1 = new ww.c
            r15 = 0
            r8 = r1
            r9 = r18
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r3.f417640d = r0
            r3.f417643g = r6
            r5 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r2 = kotlinx.coroutines.y3.c(r5, r1, r3)
            if (r2 != r4) goto L82
            return r4
        L82:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L87
            return r7
        L87:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.h.Ca(rn0.q, com.tencent.mm.pluginsdk.model.app.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Fa(java.lang.String r5, bn4.b r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ww.d
            if (r0 == 0) goto L13
            r0 = r8
            ww.d r0 = (ww.d) r0
            int r1 = r0.f417672g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f417672g = r1
            goto L18
        L13:
            ww.d r0 = new ww.d
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f417670e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f417672g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f417669d
            ww.h r5 = (ww.h) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            ww.f r8 = new ww.f
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.f417669d = r4
            r0.f417672g = r3
            r5 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r8 = kotlinx.coroutines.y3.c(r5, r8, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L51
            java.lang.String r5 = ""
            return r5
        L51:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.h.Fa(java.lang.String, bn4.b, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean Ia(i8 i8Var, bn4.b bVar, String str) {
        if (i8Var != null) {
            v0 v0Var = v0.f417734a;
            if (bVar == null) {
                bVar = v0Var.b(i8Var);
            }
            if (str == null) {
                str = v0Var.c(bVar);
            }
            if (w6.k(str)) {
                return true;
            }
            if (v0Var.a(bVar) && !w3.b(i8Var, str)) {
                return true;
            }
        }
        return false;
    }

    public String Ka(String title, String ext) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(ext, "ext");
        String strE = com.tencent.mm.pluginsdk.model.app.t0.e(com.tencent.mm.pluginsdk.model.app.t0.j(), title, ext);
        kotlin.jvm.internal.o.f(strE, "genAttachCopyDir(...)");
        return strE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ma(com.tencent.mm.storage.i8 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.h.Ma(com.tencent.mm.storage.i8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g73.d Na(com.tencent.mm.storage.i8 r8) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.h.Na(com.tencent.mm.storage.i8):g73.d");
    }
}
