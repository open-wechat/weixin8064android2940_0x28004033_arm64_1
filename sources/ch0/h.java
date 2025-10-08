package ch0;

import com.tencent.mm.modelbase.o;
import com.tencent.wcdb.core.Database;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

/* loaded from: classes8.dex */
public abstract class h {
    public static Object a(com.tencent.mm.modelbase.i iVar, long j16, f65.d dVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = Database.DictDefaultMatchValue;
        }
        if ((i16 & 2) != 0) {
            dVar = null;
        }
        return y3.b(j16, new c(iVar, dVar, null), continuation);
    }

    public static final Object b(com.tencent.mm.modelbase.i iVar, Continuation continuation) {
        StringBuilder sb6 = new StringBuilder("Cgi_");
        o oVar = iVar.f66557f;
        sb6.append(oVar != null ? oVar.f66623d : 0);
        return c(iVar, new ss4.g(sb6.toString()), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(com.tencent.mm.modelbase.i r8, f65.d r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof ch0.d
            if (r0 == 0) goto L13
            r0 = r10
            ch0.d r0 = (ch0.d) r0
            int r1 = r0.f23782g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23782g = r1
            goto L18
        L13:
            ch0.d r0 = new ch0.d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f23781f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f23782g
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.f23780e
            com.tencent.mm.protobuf.f r8 = (com.tencent.mm.protobuf.f) r8
            java.lang.Object r9 = r0.f23779d
            com.tencent.mm.modelbase.i r9 = (com.tencent.mm.modelbase.i) r9
            kotlin.ResultKt.throwOnFailure(r10)
            r5 = r8
            r7 = r9
            goto L65
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.modelbase.o r10 = r8.f66557f
            r2 = 0
            if (r10 == 0) goto L46
            com.tencent.mm.modelbase.n r10 = r10.f66621b
            com.tencent.mm.protobuf.f r10 = r10.f66604a
            goto L47
        L46:
            r10 = r2
        L47:
            boolean r4 = r10 instanceof com.tencent.mm.protobuf.f
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            r10 = r2
        L4d:
            ch0.g r4 = new ch0.g
            r4.<init>(r8, r9, r10, r2)
            r0.f23779d = r8
            r0.f23780e = r10
            r0.f23782g = r3
            r2 = 120000(0x1d4c0, double:5.9288E-319)
            java.lang.Object r9 = kotlinx.coroutines.y3.c(r2, r4, r0)
            if (r9 != r1) goto L62
            return r1
        L62:
            r7 = r8
            r5 = r10
            r10 = r9
        L65:
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            if (r10 != 0) goto L75
            r2 = 3
            r3 = -13
            java.lang.String r4 = "Cgi Timeout"
            com.tencent.mm.modelbase.g r6 = r7.f66555d
            com.tencent.mm.modelbase.f r8 = com.tencent.mm.modelbase.f.a(r2, r3, r4, r5, r6, r7)
            return r8
        L75:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ch0.h.c(com.tencent.mm.modelbase.i, f65.d, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
