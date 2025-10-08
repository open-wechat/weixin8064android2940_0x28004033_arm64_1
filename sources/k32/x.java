package k32;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.w6;
import pp2.f5;
import wq4.n92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class x extends u0 {

    /* renamed from: e */
    public static final x f286070e = new x();

    /* renamed from: f */
    public static final String f286071f = "Finder.FinderModifyCommentService";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        n92 modComment = (n92) obj;
        kotlin.jvm.internal.o.g(modComment, "modComment");
        return com.tencent.mm.protobuf.g.b(modComment.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 26;
    }

    @Override // k32.u0
    public String p() {
        return f286071f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        FinderItem finderItemH;
        int i16;
        n92 cmdBufItem = (n92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j(f286071f, "retCode %d", Integer.valueOf(integer));
        if (integer != 0) {
            Context contextXg = ((w6) ((f5) bv4.n0.c(f5.class))).Xg();
            int i17 = c4.f198366n;
            contextXg.getString(R.string.cwg);
            return;
        }
        if ((cmdBufItem.getInteger(0) == 1 || cmdBufItem.getInteger(0) == 2) && (finderItemH = cl2.k.f24702a.h(cmdBufItem.getLong(1))) != null) {
            for (FinderCommentInfo finderCommentInfo : finderItemH.getCommentList()) {
                if (cmdBufItem.getInteger(0) == 2 && finderCommentInfo.getCommentId() == cmdBufItem.getLong(2)) {
                    finderCommentInfo.setDisplayFlag(finderCommentInfo.getDisplayFlag() & (-257));
                }
                if (cmdBufItem.getInteger(0) == 1) {
                    if (finderCommentInfo.getCommentId() == cmdBufItem.getLong(2)) {
                        finderCommentInfo.setDisplayFlag(finderCommentInfo.getDisplayFlag() | 256);
                    } else {
                        finderCommentInfo.setDisplayFlag(finderCommentInfo.getDisplayFlag() & (-257));
                    }
                }
            }
            cl2.k.f24702a.n(finderItemH, cl2.j.f24699k);
        }
        com.tencent.mm.plugin.finder.storage.l lVarQc = ((w6) bv4.n0.c(w6.class)).qc();
        long j16 = cmdBufItem.getLong(1);
        long j17 = cmdBufItem.getLong(2);
        int integer2 = cmdBufItem.getInteger(0);
        if (integer2 == 1) {
            i16 = kd0.R;
        } else if (integer2 != 2) {
            m2.s("modOpTypeToActionType", "Unhandled opType: " + integer2, null);
            i16 = -1;
        } else {
            i16 = kd0.S;
        }
        lVarQc.O0(j16, j17, -1L, i16, null);
    }
}
