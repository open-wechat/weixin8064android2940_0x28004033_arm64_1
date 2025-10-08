package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102B%\b\u0016\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u00103\u001a\u00020'\u00a2\u0006\u0004\b1\u00104R\"\u0010\b\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R8\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R8\u0010&\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001a\u0010,\u001a\u00020'8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFeedExposeLayout;", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "getCommentsLayout", "()Landroid/widget/LinearLayout;", "setCommentsLayout", "(Landroid/widget/LinearLayout;)V", "commentsLayout", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getSeeAllCommentsTv", "()Landroid/widget/TextView;", "setSeeAllCommentsTv", "(Landroid/widget/TextView;)V", "seeAllCommentsTv", "Landroid/view/View;", "g", "Landroid/view/View;", "getCommentIconContainer", "()Landroid/view/View;", "setCommentIconContainer", "(Landroid/view/View;)V", "commentIconContainer", "Lkotlin/Function2;", "Lcom/tencent/mm/protocal/protobuf/FinderCommentInfo;", "Loh5/f0;", "h", "Ldi5/p;", "getOnCommentClickListener", "()Ldi5/p;", "setOnCommentClickListener", "(Ldi5/p;)V", "onCommentClickListener", "i", "getOnCommentLongClickListener", "setOnCommentLongClickListener", "onCommentLongClickListener", "", "m", "I", "getMAX_COMMENT_COUNT", "()I", "MAX_COMMENT_COUNT", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedExposeLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public LinearLayout commentsLayout;

    /* renamed from: e, reason: collision with root package name */
    public final View f123291e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView seeAllCommentsTv;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View commentIconContainer;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.p onCommentClickListener;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.p onCommentLongClickListener;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final int MAX_COMMENT_COUNT;

    public FinderFeedExposeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ah8, (ViewGroup) null);
        addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
        View viewFindViewById = viewInflate.findViewById(R.id.dzk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.commentsLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dzm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123291e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dzl);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.ui.oj.o0(((TextView) viewFindViewById3).getPaint(), 0.8f);
        a20 a20Var = a20.f118939a;
        ((Number) ((o32.g) ((oh5.n) a20.W1).getValue()).p()).intValue();
        ((Number) a20Var.U0().p()).intValue();
        a20Var.R0();
        a20Var.l();
        new ArrayList();
        this.MAX_COMMENT_COUNT = 3;
    }

    public final View getCommentIconContainer() {
        View view = this.commentIconContainer;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("commentIconContainer");
        throw null;
    }

    public final LinearLayout getCommentsLayout() {
        return this.commentsLayout;
    }

    public final int getMAX_COMMENT_COUNT() {
        return this.MAX_COMMENT_COUNT;
    }

    public final di5.p getOnCommentClickListener() {
        return this.onCommentClickListener;
    }

    public final di5.p getOnCommentLongClickListener() {
        return this.onCommentLongClickListener;
    }

    public final TextView getSeeAllCommentsTv() {
        TextView textView = this.seeAllCommentsTv;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("seeAllCommentsTv");
        throw null;
    }

    public final void setCommentIconContainer(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentIconContainer = view;
    }

    public final void setCommentsLayout(LinearLayout linearLayout) {
        kotlin.jvm.internal.o.g(linearLayout, "<set-?>");
        this.commentsLayout = linearLayout;
    }

    public final void setOnCommentClickListener(di5.p pVar) {
        this.onCommentClickListener = pVar;
    }

    public final void setOnCommentLongClickListener(di5.p pVar) {
        this.onCommentLongClickListener = pVar;
    }

    public final void setSeeAllCommentsTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.seeAllCommentsTv = textView;
    }

    public FinderFeedExposeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setOrientation(1);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ah8, (ViewGroup) null);
        addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
        View viewFindViewById = viewInflate.findViewById(R.id.dzk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.commentsLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dzm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123291e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dzl);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.ui.oj.o0(((TextView) viewFindViewById3).getPaint(), 0.8f);
        a20 a20Var = a20.f118939a;
        ((Number) ((o32.g) ((oh5.n) a20.W1).getValue()).p()).intValue();
        ((Number) a20Var.U0().p()).intValue();
        a20Var.R0();
        a20Var.l();
        new ArrayList();
        this.MAX_COMMENT_COUNT = 3;
    }
}
