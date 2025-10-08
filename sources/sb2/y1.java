package sb2;

import android.content.Context;
import java.util.List;
import qb2.b7;
import qb2.fd;
import wq4.sd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class y1 extends u {

    /* renamed from: k, reason: collision with root package name */
    public static final x1 f354616k = new x1(null);

    /* renamed from: j, reason: collision with root package name */
    public final boolean f354617j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(r62.a commentItemDependency, boolean z16) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354617j = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ea  */
    @Override // r62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r29, od2.b2 r30, qb2.fd r31, int r32) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.y1.c(android.content.Context, od2.b2, qb2.fd, int):void");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new b7(msg);
    }

    @Override // r62.h
    public int m() {
        return 20002;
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
        b7 b7Var = fdVar instanceof b7 ? (b7) fdVar : null;
        String str = b7Var != null ? b7Var.f334199g : null;
        if (str == null || str.length() == 0) {
            Object objB = fdVar.B();
            sd1 sd1Var = objB instanceof sd1 ? (sd1) objB : null;
            if (sd1Var != null) {
                sd1 sd1Var2 = sd1Var.getInteger(5) == 1 ? sd1Var : null;
                if (sd1Var2 != null) {
                    p(context, b2Var, sd1Var2.getString(6), sd1Var2.getByteString(7));
                }
            }
        }
    }
}
