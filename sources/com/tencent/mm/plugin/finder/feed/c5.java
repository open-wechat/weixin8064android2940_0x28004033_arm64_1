package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class c5 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100592d;

    public c5(b7 b7Var) {
        this.f100592d = b7Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        FinderObject feedObject;
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) == 0) {
            b7 b7Var = this.f100592d;
            FinderItem finderItem = b7Var.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (finderItem.getId() == req.getLong(0)) {
                FinderItem finderItem2 = b7Var.f100478i;
                if (finderItem2 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                finderItem2.setComment_close(0);
                FinderCommentDrawer finderCommentDrawer = b7Var.L;
                if (finderCommentDrawer != null) {
                    long j16 = req.getLong(0);
                    FinderItem finderItem3 = finderCommentDrawer.feedObj;
                    if ((finderItem3 == null || (feedObject = finderItem3.getFeedObject()) == null || j16 != feedObject.getId()) ? false : true) {
                        finderCommentDrawer.closeComment = false;
                        finderCommentDrawer.showFooter = true;
                    }
                }
                tn2.n nVar = b7Var.f100482o;
                if (nVar != null) {
                    nVar.z();
                }
                b7.t0(this.f100592d, false, 0, 0, 7, null);
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                Context context = b7Var.f100473d;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = context.getString(R.string.mhc);
                b4Var.b(R.raw.toast_ok);
                b4Var.c();
            }
        }
    }
}
