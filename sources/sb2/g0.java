package sb2;

import android.content.Context;
import java.util.List;
import qb2.fd;
import qb2.y4;
import wq4.ac1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class g0 extends u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
    @Override // r62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r31, od2.b2 r32, qb2.fd r33, int r34) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.g0.c(android.content.Context, od2.b2, qb2.fd, int):void");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new y4(msg);
    }

    @Override // r62.h
    public int m() {
        return 20124;
    }

    @Override // r62.h
    public void o(Context context, od2.b2 holder, fd msg, int i16, List payloads) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        o62.u.f316865a.n(holder, msg, payloads);
        r(context, holder, msg);
    }

    public final void r(Context context, od2.b2 b2Var, fd fdVar) {
        y4 y4Var = fdVar instanceof y4 ? (y4) fdVar : null;
        String str = y4Var != null ? y4Var.f335156f : null;
        if (str == null || str.length() == 0) {
            Object objB = fdVar.B();
            ac1 ac1Var = objB instanceof ac1 ? (ac1) objB : null;
            if (ac1Var != null) {
                p(context, b2Var, ac1Var.getString(0), ac1Var.getByteString(1));
            }
        }
    }
}
