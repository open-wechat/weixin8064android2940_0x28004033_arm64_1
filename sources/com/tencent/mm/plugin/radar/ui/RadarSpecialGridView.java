package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import dh3.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r75.a0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarSpecialGridView;", "Lcom/tencent/mm/plugin/radar/ui/RadarSpecialSmoothScrollView;", "", "Ldh3/v;", "i", "Ldh3/v;", "getOnItemClickListener", "()Ldh3/v;", "setOnItemClickListener", "(Ldh3/v;)V", "onItemClickListener", "Lcom/tencent/mm/plugin/radar/ui/RadarSpecialTableLayout;", "m", "Lcom/tencent/mm/plugin/radar/ui/RadarSpecialTableLayout;", "getMTable", "()Lcom/tencent/mm/plugin/radar/ui/RadarSpecialTableLayout;", "setMTable", "(Lcom/tencent/mm/plugin/radar/ui/RadarSpecialTableLayout;)V", "mTable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RadarSpecialGridView extends RadarSpecialSmoothScrollView implements a0 {

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public v onItemClickListener;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public RadarSpecialTableLayout mTable;

    /* renamed from: n, reason: collision with root package name */
    public int f145782n;

    /* renamed from: o, reason: collision with root package name */
    public int f145783o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarSpecialGridView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        setMTable(new RadarSpecialTableLayout(context2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        getMTable().setLayoutParams(layoutParams);
        getMTable().setStretchAllColumns(true);
        getMTable().setShrinkAllColumns(true);
        getMTable().setGravity(80);
        addView(getMTable());
    }

    public final RadarSpecialTableLayout getMTable() {
        RadarSpecialTableLayout radarSpecialTableLayout = this.mTable;
        if (radarSpecialTableLayout != null) {
            return radarSpecialTableLayout;
        }
        o.o("mTable");
        throw null;
    }

    public final v getOnItemClickListener() {
        return this.onItemClickListener;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int scrollX;
        super.onLayout(z16, i16, i17, i18, i19);
        int scrollY = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            scrollX = (getScrollX() + childAt.getWidth()) - this.f145783o;
            this.f145783o = childAt.getWidth();
            if (scrollX <= 0) {
                scrollX = 0;
            }
        } else {
            scrollX = getScrollX();
        }
        if (getChildCount() > 0) {
            View childAt2 = getChildAt(0);
            int scrollY2 = (getScrollY() + childAt2.getHeight()) - this.f145782n;
            this.f145782n = childAt2.getHeight();
            if (scrollY2 > 0) {
                scrollY = scrollY2;
            }
        } else {
            scrollY = getScrollY();
        }
        scrollTo(scrollX, scrollY);
    }

    public final void setMTable(RadarSpecialTableLayout radarSpecialTableLayout) {
        o.g(radarSpecialTableLayout, "<set-?>");
        this.mTable = radarSpecialTableLayout;
    }

    public final void setOnItemClickListener(v vVar) {
        this.onItemClickListener = vVar;
    }
}
