package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.autogen.mmdata.rpt.CommentExposeStruct;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public final class w2 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f105084d;

    /* renamed from: e, reason: collision with root package name */
    public int f105085e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.viewmodel.component.jz f105086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b7 f105087g;

    public w2(b7 b7Var) {
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar;
        this.f105087g = b7Var;
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        } else {
            jzVar = null;
        }
        this.f105086f = jzVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        tn2.n nVar;
        SmileyPanel smileyPanel;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentScrollReportListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        b7 b7Var = this.f105087g;
        if (i16 == 1 && this.f105084d != 1) {
            tn2.n nVar2 = b7Var.f100482o;
            if (((nVar2 == null || (smileyPanel = nVar2.n().getSmileyPanel()) == null || smileyPanel.getVisibility() != 0) ? false : true) && (nVar = b7Var.f100482o) != null) {
                nVar.n().v(true);
            }
        }
        if (i16 != 1 && this.f105084d == 1 && this.f105085e > 0) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            long j16 = b7Var.f100488r;
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = this.f105086f;
            String str = jzVar != null ? jzVar.f126833p : null;
            String str2 = jzVar != null ? jzVar.f126832o : null;
            String str3 = jzVar != null ? jzVar.f126836q : null;
            int i17 = jzVar != null ? jzVar.f126830m : 0;
            FinderCommentDrawer finderCommentDrawer = b7Var.L;
            int reason = finderCommentDrawer != null ? finderCommentDrawer.getReason() : 0;
            f3Var.getClass();
            CommentExposeStruct commentExposeStruct = new CommentExposeStruct();
            if (str == null) {
                str = "";
            }
            commentExposeStruct.f52975d = commentExposeStruct.b("SessionId", str, true);
            if (str2 == null) {
                str2 = "";
            }
            commentExposeStruct.f52976e = commentExposeStruct.b("ContextId", str2, true);
            if (str3 == null) {
                str3 = "";
            }
            commentExposeStruct.f52977f = commentExposeStruct.b("ClickTabContextId", str3, true);
            commentExposeStruct.f52978g = i17;
            commentExposeStruct.f52982k = f3Var.Ce(reason);
            commentExposeStruct.f52985n = commentExposeStruct.b("enterSessionID", String.valueOf(j16), true);
            commentExposeStruct.f52987p = 1L;
            commentExposeStruct.k();
            f3Var.Dg(commentExposeStruct);
        }
        if (b7Var.S && this.f105084d != i16 && i16 != 2) {
            Collection collectionValues = b7Var.R.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collectionValues) {
                sf2.y0 y0Var = (sf2.y0) obj;
                boolean zP = y0Var.p(b7Var.q0());
                if (zP) {
                    y0Var.f355665m = 1;
                    y0Var.f355666n = 2;
                }
                if (zP) {
                    arrayList2.add(obj);
                }
            }
            Context context = b7Var.f100473d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.y7) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).E3(arrayList2);
        }
        this.f105084d = i16;
        if (i16 == 0) {
            this.f105085e = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentScrollReportListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentScrollReportListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f105085e += i17;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentScrollReportListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
