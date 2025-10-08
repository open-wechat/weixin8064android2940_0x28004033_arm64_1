package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sw0;

/* loaded from: classes9.dex */
public final class br implements gj2.c {

    /* renamed from: s */
    public static final String f100539s = "Finder.SelectViewCallback." + new wq(null).hashCode();

    /* renamed from: d */
    public final MMActivity f100540d;

    /* renamed from: e */
    public final View f100541e;

    /* renamed from: f */
    public final vq f100542f;

    /* renamed from: g */
    public final boolean f100543g;

    /* renamed from: h */
    public RecyclerView f100544h;

    /* renamed from: i */
    public RefreshLoadMoreLayout f100545i;

    /* renamed from: m */
    public ProgressBar f100546m;

    /* renamed from: n */
    public TextView f100547n;

    /* renamed from: o */
    public FrameLayout f100548o;

    /* renamed from: p */
    public boolean f100549p;

    /* renamed from: q */
    public LinkedList f100550q;

    /* renamed from: r */
    public WxRecyclerAdapter f100551r;

    public br(MMActivity activity, View contentView, vq presenter, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contentView, "contentView");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f100540d = activity;
        this.f100541e = contentView;
        this.f100542f = presenter;
        this.f100543g = z16;
    }

    public final void a(LinkedList linkedList) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                c75.c cVar = ((c75.x0) it.next()).f20472a;
                if (cVar instanceof sf2.v) {
                    kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderActivityInfoData");
                    sw0 sw0Var = ((sf2.v) cVar).f355627d;
                    FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                    String username = finderContact != null ? finderContact.getUsername() : null;
                    MMActivity context = this.f100540d;
                    boolean zB = kotlin.jvm.internal.o.b(username, np2.c.e(context));
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    long j16 = zB ? 1L : 0L;
                    String strSa = ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(sw0Var.getLong(0));
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                    f3Var.Qe(j16, "1", 4L, strSa, jzVar != null ? jzVar.J3() : null);
                }
            }
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f100540d;
    }
}
