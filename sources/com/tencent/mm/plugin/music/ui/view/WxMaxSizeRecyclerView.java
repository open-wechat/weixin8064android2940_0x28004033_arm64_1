package com.tencent.mm.plugin.music.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa3.t;
import oa3.u;
import oa3.v;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\nB\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/view/WxMaxSizeRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "", "maxHeight", "Loh5/f0;", "setMaxHeight", "maxWidth", "setMaxWidth", "getMaxHeight", "getMaxWidth", "Loa3/u;", "marginClickListener", "setMarginClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-music_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WxMaxSizeRecyclerView extends WxRecyclerView {

    /* renamed from: e2, reason: collision with root package name */
    public static final /* synthetic */ int f142028e2 = 0;

    /* renamed from: c2, reason: collision with root package name */
    public int f142029c2;

    /* renamed from: d2, reason: collision with root package name */
    public int f142030d2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WxMaxSizeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setOnTouchListener(new t(new GestureDetector(getContext(), new v(this))));
    }

    /* renamed from: getMaxHeight, reason: from getter */
    public final int getF142029c2() {
        return this.f142029c2;
    }

    /* renamed from: getMaxWidth, reason: from getter */
    public final int getF142030d2() {
        return this.f142030d2;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f142029c2;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE);
        }
        int i19 = this.f142030d2;
        if (i19 > 0) {
            i16 = View.MeasureSpec.makeMeasureSpec(i19, Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
    }

    public final void setMarginClickListener(u marginClickListener) {
        o.g(marginClickListener, "marginClickListener");
    }

    public final void setMaxHeight(int i16) {
        this.f142029c2 = i16;
        invalidate();
        requestLayout();
    }

    public final void setMaxWidth(int i16) {
        this.f142030d2 = i16;
        invalidate();
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WxMaxSizeRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setOnTouchListener(new t(new GestureDetector(getContext(), new v(this))));
    }
}
