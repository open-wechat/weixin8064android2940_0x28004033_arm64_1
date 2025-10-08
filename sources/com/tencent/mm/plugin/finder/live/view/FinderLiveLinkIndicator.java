package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0011\u0010\u0013R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveLinkIndicator;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "", "Loh5/f0;", "m", "Ldi5/l;", "getTabOnclickListener", "()Ldi5/l;", "setTabOnclickListener", "(Ldi5/l;)V", "tabOnclickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderLiveLinkIndicator extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final View f109630d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f109631e;

    /* renamed from: f, reason: collision with root package name */
    public final View f109632f;

    /* renamed from: g, reason: collision with root package name */
    public final View f109633g;

    /* renamed from: h, reason: collision with root package name */
    public final View f109634h;

    /* renamed from: i, reason: collision with root package name */
    public final View f109635i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.l tabOnclickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLinkIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View.inflate(context, R.layout.atc, this);
        View viewFindViewById = findViewById(R.id.f41236f72);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109630d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f7k);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109631e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f7j);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109632f = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f7m);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.f7l);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109633g = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f41237f73);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109634h = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f41238f74);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f109635i = viewFindViewById7;
        viewFindViewById.post(new n7(this));
        viewFindViewById6.setOnClickListener(new o7(this));
        viewFindViewById7.setOnClickListener(new p7(this));
    }

    public final di5.l getTabOnclickListener() {
        return this.tabOnclickListener;
    }

    public final void setTabOnclickListener(di5.l lVar) {
        this.tabOnclickListener = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveLinkIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
