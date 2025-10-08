package k32;

import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.sdk.platformtools.m2;
import dl.va;
import pp2.xa;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class w extends u0 {

    /* renamed from: e */
    public static final w f286066e = new w();

    /* renamed from: f */
    public static final String f286067f = "Finder.FinderModifyBlackListService";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        k92 cmdBufItem = (k92) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 3;
    }

    @Override // k32.u0
    public String p() {
        return f286067f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        k92 cmdBufItem = (k92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        if (cmdBufItem.getLong(2) == 0 || cmdBufItem.getInteger(0) != 1) {
            return;
        }
        m2.j(f286067f, "handle BlackListOpAdd:id:" + cmdBufItem.getLong(1), null);
        FinderCommentChangeEvent finderCommentChangeEvent = new FinderCommentChangeEvent();
        long j16 = cmdBufItem.getLong(1);
        va vaVar = finderCommentChangeEvent.f51611g;
        vaVar.f214343a = j16;
        vaVar.f214344b = cmdBufItem.getLong(2);
        vaVar.f214345c = kd0.T;
        finderCommentChangeEvent.e();
    }

    public void s(long j16, long j17, String feedNonceId, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(feedNonceId, "feedNonceId");
        k92 k92Var = new k92();
        k92Var.set(7, Long.valueOf(j16));
        k92Var.set(1, Long.valueOf(j17));
        k92Var.set(5, feedNonceId);
        if (z16) {
            k92Var.set(0, 1);
        } else {
            k92Var.set(0, 2);
        }
        u0.r(this, k92Var, xaVar, false, false, null, null, 60, null);
    }

    public void t(long j16, long j17, String feedNonceId, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(feedNonceId, "feedNonceId");
        k92 k92Var = new k92();
        k92Var.set(2, Long.valueOf(j16));
        k92Var.set(1, Long.valueOf(j17));
        k92Var.set(5, feedNonceId);
        if (z16) {
            k92Var.set(0, 1);
        } else {
            k92Var.set(0, 2);
        }
        u0.r(this, k92Var, xaVar, false, false, null, null, 60, null);
    }

    public void u(String username, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(username, "username");
        k92 k92Var = new k92();
        k92Var.set(3, username);
        if (z16) {
            k92Var.set(0, 1);
        } else {
            k92Var.set(0, 2);
        }
        u0.r(this, k92Var, xaVar, false, false, null, null, 60, null);
    }

    public void v(com.tencent.mm.protobuf.g bytes, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        k92 k92Var = new k92();
        if (z16) {
            k92Var.set(0, 1);
        } else {
            k92Var.set(0, 2);
        }
        k92Var.set(9, bytes);
        u0.r(this, k92Var, xaVar, false, false, null, null, 60, null);
    }
}
