package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCommentReportEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f124286d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderItem f124287e;

    /* renamed from: f, reason: collision with root package name */
    public final sf2.y0 f124288f;

    /* renamed from: g, reason: collision with root package name */
    public final int f124289g;

    /* renamed from: h, reason: collision with root package name */
    public final i0 f124290h;

    public h0(Context context, FinderItem feedObject, sf2.y0 commentItem, int i16, int i17, i0 i0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f124286d = context;
        this.f124287e = feedObject;
        this.f124288f = commentItem;
        this.f124289g = i17;
        this.f124290h = i0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            i0 i0Var = this.f124290h;
            sf2.y0 y0Var = this.f124288f;
            if (itemId == 17) {
                if (i0Var != null) {
                    i0Var.c(y0Var);
                    return;
                }
                return;
            }
            if (itemId == 13) {
                if (i0Var != null) {
                    i0Var.d(y0Var, false);
                    return;
                }
                return;
            }
            if (itemId == 14) {
                if (i0Var != null) {
                    i0Var.d(y0Var, true);
                    return;
                }
                return;
            }
            if (itemId == 6) {
                if (i0Var != null) {
                    i0Var.f(y0Var, false);
                    return;
                }
                return;
            }
            if (itemId == 7) {
                if (i0Var != null) {
                    i0Var.f(y0Var, true);
                    return;
                }
                return;
            }
            if (itemId == 0) {
                String strI = y0Var.i();
                if (com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.b0.e(strI);
                co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f46332st, 0).show();
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long jY0 = y0Var.f355659d.y0();
                f3Var.getClass();
                FinderCommentReportEvent finderCommentReportEvent = new FinderCommentReportEvent();
                dl.ya yaVar = finderCommentReportEvent.f51614g;
                yaVar.f214633a = 5;
                yaVar.f214634b = jY0;
                finderCommentReportEvent.e();
                return;
            }
            int i17 = this.f124289g;
            FinderItem feedObject = this.f124287e;
            Context context = this.f124286d;
            if (itemId == 5) {
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
                ld0 comment = y0Var.f355659d;
                d0 d0Var = new d0();
                kotlin.jvm.internal.o.g(feedObject, "feedObject");
                kotlin.jvm.internal.o.g(comment, "comment");
                jm2.m1.f281151h.e(feedObject.getId(), feedObject.getObjectNonceId(), comment, jm2.w1.f281226f, (((Number) a20.f118939a.j().p()).intValue() == 1 || a20.I != 1) ? i17 : 1, d0Var, al2VarJ3, j42.i0.C(feedObject.getFeedObject()), null, 0, null);
                return;
            }
            if (itemId == 1) {
                if (i0Var != null) {
                    i0Var.b(y0Var);
                }
                fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long jY02 = y0Var.f355659d.y0();
                f3Var2.getClass();
                FinderCommentReportEvent finderCommentReportEvent2 = new FinderCommentReportEvent();
                dl.ya yaVar2 = finderCommentReportEvent2.f51614g;
                yaVar2.f214633a = 4;
                yaVar2.f214634b = jY02;
                finderCommentReportEvent2.e();
                return;
            }
            if (itemId == 2) {
                if (i0Var != null) {
                    i0Var.a(y0Var);
                }
                fk2.f3 f3Var3 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long jY03 = y0Var.f355659d.y0();
                f3Var3.getClass();
                FinderCommentReportEvent finderCommentReportEvent3 = new FinderCommentReportEvent();
                dl.ya yaVar3 = finderCommentReportEvent3.f51614g;
                yaVar3.f214633a = 6;
                yaVar3.f214634b = jY03;
                finderCommentReportEvent3.e();
                return;
            }
            if (itemId == 3) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                fk2.f3.Mc((fk2.f3) mVarC, context2, 11L, 4L, false, 0, 0, null, 120, null);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
                i1Var.q(context.getString(R.string.ckh), 17, is4.a.b(context, 14));
                i1Var.f198461i = new f0(context, this);
                i1Var.f198469q = new g0(this);
                i1Var.f198483x = new a0(y0Var, feedObject, context, i17);
                i1Var.u();
                return;
            }
            if (itemId != 4) {
                if (itemId == 999) {
                    ld0 ld0Var = y0Var.f355659d;
                    com.tencent.mm.sdk.platformtools.b0.e(ld0Var != null ? ld0Var.toString() : null);
                    return;
                }
                return;
            }
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            fk2.f3.Mc((fk2.f3) mVarC2, context3, 11L, 111L, false, 0, 0, null, 120, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.w wVar = k32.w.f286066e;
            long itemId2 = y0Var.getItemId();
            ld0 ld0Var2 = y0Var.f355659d;
            long j16 = ld0Var2.field_feedId;
            String str = ld0Var2.field_objectNonceId;
            if (str == null) {
                str = "";
            }
            wVar.t(itemId2, j16, str, false, new e0(this));
        }
    }
}
