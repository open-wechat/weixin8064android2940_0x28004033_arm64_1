package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.al2;

/* loaded from: classes2.dex */
public abstract class b2 implements gj2.c {

    /* renamed from: d */
    public final MMActivity f100458d;

    /* renamed from: e */
    public final int f100459e;

    /* renamed from: f */
    public n1 f100460f;

    /* renamed from: g */
    public RefreshLoadMoreLayout f100461g;

    /* renamed from: h */
    public WxRecyclerAdapter f100462h;

    /* renamed from: i */
    public RecyclerView.LayoutManager f100463i;

    public b2(MMActivity context, int i16, int i17, boolean z16, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i18 = (i19 & 16) != 0 ? -1 : i18;
        kotlin.jvm.internal.o.g(context, "context");
        this.f100458d = context;
        this.f100459e = i18;
        View viewFindViewById = context.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f100461g = (RefreshLoadMoreLayout) viewFindViewById;
        new ql2.b().f338000a = false;
    }

    public abstract View a();

    public final n1 e() {
        n1 n1Var = this.f100460f;
        if (n1Var != null) {
            return n1Var;
        }
        kotlin.jvm.internal.o.o("present");
        throw null;
    }

    public final boolean f(al2 al2Var) {
        int integer = al2Var.getInteger(5);
        boolean z16 = integer == 22 || integer == 28 || integer == 30 || integer == 81 || integer == 155;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseGridFeedUIContract.ViewCallback", "needMarkRead:" + z16 + " commentScene:" + al2Var.getInteger(5) + " fromCommentScene:" + al2Var.getInteger(7), null);
        return z16;
    }

    public RecyclerView getRecyclerView() {
        return this.f100461g.getRecyclerView();
    }
}
