package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveFansClubAnnouncementView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f109507d;

    /* renamed from: e, reason: collision with root package name */
    public View f109508e;

    /* renamed from: f, reason: collision with root package name */
    public View f109509f;

    /* renamed from: g, reason: collision with root package name */
    public View f109510g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansClubAnnouncementView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }

    public final void a(Context context) {
        this.f109507d = context;
        View viewInflate = View.inflate(context, R.layout.aq8, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109508e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.exl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109509f = viewFindViewById;
        View view = this.f109508e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.exh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109510g = viewFindViewById2;
        View view2 = this.f109508e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.exn);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View view3 = this.f109508e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.exm);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View view4 = this.f109508e;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.exj);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansClubAnnouncementView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }
}
