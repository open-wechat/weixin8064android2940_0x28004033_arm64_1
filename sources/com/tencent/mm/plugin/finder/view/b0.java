package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class b0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final sf2.y0 f123840d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderItem f123841e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f123842f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f123843g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f123844h;

    /* renamed from: i, reason: collision with root package name */
    public final String f123845i;

    public b0(sf2.y0 commentItem, FinderItem feedObject, Context context, boolean z16, boolean z17, String str) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(context, "context");
        this.f123840d = commentItem;
        this.f123841e = feedObject;
        this.f123842f = context;
        this.f123843g = z16;
        this.f123844h = z17;
        this.f123845i = str;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        FinderItem finderItem = this.f123841e;
        String userName = finderItem.getUserName();
        boolean zG = j42.k.g(userName);
        menu.a(0, R.string.f46330sr);
        sf2.y0 y0Var = this.f123840d;
        if (y0Var.h() != 3) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.Ca).getValue()).p()).booleanValue() && !y0Var.f355659d.r1()) {
                if (((y0Var.f355659d.D0().getExtFlag() & 256) == 0) && !finderItem.isQAFeed()) {
                    menu.a(17, R.string.f49145k20);
                }
            }
        }
        a20 a20Var2 = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119249ua).getValue()).p()).booleanValue()) {
            if (this.f123843g) {
                menu.a(14, R.string.ntg);
            } else if (!this.f123844h || !((Boolean) ((oh5.n) y0Var.f355664i).getValue()).booleanValue()) {
                menu.a(13, R.string.ntf);
            }
        }
        if (y0Var.h() == 3) {
            return;
        }
        if (!y0Var.f355659d.r1() && y0Var.f355659d.d1() == 0 && zG) {
            if (j42.x.c(y0Var.f355659d.I0())) {
                menu.a(7, R.string.lsu);
            } else {
                menu.a(6, R.string.f8k);
            }
        }
        String strE1 = y0Var.f355659d.e1();
        Context context = this.f123842f;
        boolean z16 = (kotlin.jvm.internal.o.b(strE1, np2.c.e(context)) || kotlin.jvm.internal.o.b(y0Var.f355659d.e1(), nt0.w1.s())) ? false : true;
        if (z16 && !y0Var.f355659d.r1() && !finderItem.isQAFeed() && ((Number) ((o32.g) ((oh5.n) a20.f119041gb).getValue()).p()).intValue() == 1) {
            String strD = dl2.c0.f214813a.d("FinderObjectDynamicItemKey_Dislike");
            if (strD == null) {
                strD = context.getString(R.string.lrl);
                kotlin.jvm.internal.o.f(strD, "getString(...)");
            }
            String string = context.getString(R.string.mgn);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            menu.o(5, strD, string);
        }
        if (z16 || y0Var.f355659d.r1()) {
            menu.a(2, R.string.f46365tr);
        }
        if (j0.f124413a.a(this.f123842f, this.f123840d, userName, finderItem.isQAFeed(), this.f123845i)) {
            menu.a(1, R.string.f46338t0);
        }
        if (z16) {
            if (zG && !y0Var.f355659d.r1() && !finderItem.isMemberFeed()) {
                if (y0Var.f355659d.D0().getBlacklist_flag() == 0) {
                    if (!y0Var.f355659d.i1() || a20Var2.i()) {
                        menu.a(3, R.string.cki);
                    }
                } else if (y0Var.f355659d.D0().getBlacklist_flag() == 1 && (!y0Var.f355659d.i1() || a20Var2.i())) {
                    menu.a(4, R.string.f1u);
                }
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }
}
