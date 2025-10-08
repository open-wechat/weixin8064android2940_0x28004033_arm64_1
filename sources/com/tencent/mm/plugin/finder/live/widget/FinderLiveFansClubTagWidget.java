package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubTagWidget;", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getTagTv", "()Landroid/widget/TextView;", "setTagTv", "(Landroid/widget/TextView;)V", "tagTv", "Lkotlin/Function2;", "Landroid/view/View;", "", "Loh5/f0;", "e", "Ldi5/p;", "getClickListener", "()Ldi5/p;", "setClickListener", "(Ldi5/p;)V", "clickListener", "f", "Z", "getHasJoinFansClub", "()Z", "setHasJoinFansClub", "(Z)V", "hasJoinFansClub", "isAnchor", "setAnchor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFansClubTagWidget extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public TextView tagTv;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public di5.p clickListener;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean hasJoinFansClub;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f111137g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansClubTagWidget(Context context, AttributeSet attr) {
        super(context, attr);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attr, "attr");
        this.f111137g = new xe(this);
        LayoutInflater.from(getContext()).inflate(R.layout.aqc, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.dsd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setTagTv((TextView) viewFindViewById);
        getTagTv().setTextSize(1, 12.0f);
        com.tencent.mm.ui.oj.o0(getTagTv().getPaint(), 0.8f);
        setOnClickListener(new ye(this));
    }

    public final void a(boolean z16, String tag, boolean z17) {
        kotlin.jvm.internal.o.g(tag, "tag");
        getTagTv().setText(tag);
        this.hasJoinFansClub = z17;
        if (z16) {
            getTagTv().setVisibility(0);
            return;
        }
        if (z17) {
            setContentDescription(getContext().getResources().getString(R.string.d_b));
            getTagTv().setVisibility(8);
            return;
        }
        Object tag2 = getTagTv().getTag();
        Boolean bool = Boolean.TRUE;
        if (!kotlin.jvm.internal.o.b(tag2, bool)) {
            getTagTv().setVisibility(0);
            getTagTv().postDelayed(this.f111137g, 3000L);
            getTagTv().setTag(bool);
        }
        setContentDescription(getContext().getResources().getString(R.string.dlp));
    }

    public final di5.p getClickListener() {
        return this.clickListener;
    }

    public final boolean getHasJoinFansClub() {
        return this.hasJoinFansClub;
    }

    public final TextView getTagTv() {
        TextView textView = this.tagTv;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("tagTv");
        throw null;
    }

    public final void setAnchor(boolean z16) {
    }

    public final void setClickListener(di5.p pVar) {
        this.clickListener = pVar;
    }

    public final void setHasJoinFansClub(boolean z16) {
        this.hasJoinFansClub = z16;
    }

    public final void setTagTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.tagTv = textView;
    }
}
