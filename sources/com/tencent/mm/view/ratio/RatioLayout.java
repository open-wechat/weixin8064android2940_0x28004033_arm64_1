package com.tencent.mm.view.ratio;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import b75.b;
import b75.c;
import fi5.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa2.h;
import oa2.j;
import oh5.f0;
import oh5.l;
import oh5.n;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0015\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0012\u0010\n\u001a\u00020\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/view/ratio/RatioLayout;", "Landroid/view/ViewGroup;", "Lcom/tencent/mm/view/ratio/a;", "getLayoutManager", "layoutManager", "Loh5/f0;", "setLayoutManager", "Lb75/c;", "getAdapter", "adapter", "setAdapter", "Lb75/a;", "itemDecoration", "setItemDecoration", "", "errorPixel", "setErrorPixel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "b75/b", "LayoutParams", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RatioLayout extends ViewGroup {

    /* renamed from: d */
    public a f200346d;

    /* renamed from: e */
    public c f200347e;

    /* renamed from: f */
    public int f200348f;

    /* renamed from: g */
    public b75.a f200349g;

    /* renamed from: h */
    public int f200350h;

    /* renamed from: i */
    public final HashMap f200351i;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/view/ratio/RatioLayout$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
    public static final class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public b f200352a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(Context c16, AttributeSet attrs) {
            super(c16, attrs);
            o.g(c16, "c");
            o.g(attrs, "attrs");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source.width, source.height);
            o.g(source, "source");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatioLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f200351i = new HashMap();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        b75.a aVar = this.f200349g;
        if (aVar != null) {
            j jVar = (j) aVar;
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            for (h hVar : jVar.f317512b) {
                PointF pointF = hVar.f317508a;
                float f16 = width;
                float f17 = pointF.x * f16;
                float f18 = height;
                float f19 = pointF.y * f18;
                PointF pointF2 = hVar.f317509b;
                canvas.drawLine(f17, f19, pointF2.x * f16, pointF2.y * f18, (Paint) ((n) jVar.f317511a).getValue());
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p16) {
        o.g(p16, "p");
        return new LayoutParams(p16);
    }

    public final c getAdapter() {
        c cVar = this.f200347e;
        if (cVar != null) {
            return cVar;
        }
        o.o("adapter");
        throw null;
    }

    public final a getLayoutManager() {
        a aVar = this.f200346d;
        if (aVar != null) {
            return aVar;
        }
        o.o("layoutManager");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        f0 f0Var;
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        getPaddingLeft();
        getPaddingRight();
        getPaddingTop();
        getPaddingBottom();
        int childCount2 = getChildCount();
        for (int i26 = 0; i26 < childCount2; i26++) {
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.view.ratio.RatioLayout.LayoutParams");
                b bVar = ((LayoutParams) layoutParams).f200352a;
                if (bVar != null) {
                    int iB = d.b(bVar.f13002a * measuredWidth);
                    int iB2 = d.b(bVar.f13003b * measuredHeight);
                    int paddingLeft = getPaddingLeft() + iB;
                    int paddingTop = getPaddingTop() + iB2;
                    childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                    childAt.getMeasuredWidth();
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    childAt.getMeasuredHeight();
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    l lVar = childCount == 1 ? new l(0, 0) : new l(Integer.valueOf(measuredWidth / childCount), Integer.valueOf(measuredHeight / childCount));
                    int iIntValue = ((Number) lVar.f319907d).intValue();
                    int iIntValue2 = ((Number) lVar.f319908e).intValue();
                    int paddingLeft2 = getPaddingLeft() + iIntValue;
                    int paddingTop2 = getPaddingTop() + iIntValue2;
                    childAt.layout(paddingLeft2, paddingTop2, childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + paddingTop2);
                    childAt.getMeasuredWidth();
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    childAt.getMeasuredHeight();
                }
            }
        }
        this.f200350h = 0;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        f0 f0Var;
        RatioLayout ratioLayout = this;
        super.onMeasure(i16, i17);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        if (measuredHeight > 0) {
            int i19 = 0;
            if (ratioLayout.f200350h == measuredHeight) {
                HashMap map = ratioLayout.f200351i;
                boolean z16 = true;
                if (map.size() == getChildCount()) {
                    int childCount2 = getChildCount();
                    int i26 = 0;
                    while (true) {
                        if (i26 >= childCount2) {
                            z16 = false;
                            break;
                        }
                        ViewGroup.LayoutParams layoutParams = ratioLayout.getChildAt(i26).getLayoutParams();
                        o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.view.ratio.RatioLayout.LayoutParams");
                        b bVar = ((LayoutParams) layoutParams).f200352a;
                        b bVar2 = (b) map.get(Integer.valueOf(i26));
                        map.put(Integer.valueOf(i26), bVar);
                        if ((bVar == null && bVar2 != null) || (bVar != null && bVar2 == null)) {
                            break;
                        }
                        if (bVar2 != null && bVar != null) {
                            if (!(bVar2.f13002a == bVar.f13002a)) {
                                break;
                            }
                            if (!(bVar2.f13003b == bVar.f13003b)) {
                                break;
                            }
                            if (!(bVar2.f13004c == bVar.f13004c)) {
                                break;
                            }
                            if (!(bVar2.f13005d == bVar.f13005d)) {
                                break;
                            }
                        }
                        i26++;
                    }
                } else {
                    int childCount3 = getChildCount();
                    for (int i27 = 0; i27 < childCount3; i27++) {
                        ViewGroup.LayoutParams layoutParams2 = ratioLayout.getChildAt(i27).getLayoutParams();
                        o.e(layoutParams2, "null cannot be cast to non-null type com.tencent.mm.view.ratio.RatioLayout.LayoutParams");
                        map.put(Integer.valueOf(i27), ((LayoutParams) layoutParams2).f200352a);
                    }
                }
                if (!z16) {
                    return;
                }
            }
            ratioLayout.f200350h = measuredHeight;
            int childCount4 = getChildCount();
            while (i19 < childCount4) {
                View childAt = ratioLayout.getChildAt(i19);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                    o.e(layoutParams3, "null cannot be cast to non-null type com.tencent.mm.view.ratio.RatioLayout.LayoutParams");
                    b bVar3 = ((LayoutParams) layoutParams3).f200352a;
                    if (bVar3 != null) {
                        float f16 = measuredWidth;
                        int iB = d.b(bVar3.f13002a * f16);
                        float f17 = measuredHeight;
                        int iB2 = d.b(bVar3.f13003b * f17);
                        int iB3 = d.b(bVar3.f13004c * f16);
                        int iB4 = d.b(bVar3.f13005d * f17);
                        int i28 = ratioLayout.f200348f;
                        if (i28 > 0) {
                            int i29 = iB + iB3;
                            i18 = childCount4;
                            if (i29 >= measuredWidth - i28 && i29 < measuredWidth) {
                                iB3 = measuredWidth - iB;
                            }
                            int i36 = iB2 + iB4;
                            if (i36 >= measuredHeight - i28 && i36 < measuredHeight) {
                                iB4 = measuredHeight - iB2;
                            }
                        } else {
                            i18 = childCount4;
                        }
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(iB3, 1073741824), View.MeasureSpec.makeMeasureSpec(iB4, 1073741824));
                        d.b(bVar3.f13004c * f16);
                        d.b(bVar3.f13005d * f17);
                        f0Var = f0.f319900a;
                    } else {
                        i18 = childCount4;
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        Integer numValueOf = Integer.valueOf(measuredWidth / childCount);
                        Integer numValueOf2 = Integer.valueOf(measuredHeight / childCount);
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(numValueOf.intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(numValueOf2.intValue(), 1073741824));
                        numValueOf.intValue();
                        numValueOf2.intValue();
                    }
                } else {
                    i18 = childCount4;
                }
                i19++;
                ratioLayout = this;
                childCount4 = i18;
            }
        }
    }

    public final void setAdapter(c adapter) {
        o.g(adapter, "adapter");
        this.f200347e = adapter;
        adapter.f13006a = this;
    }

    public final void setErrorPixel(int i16) {
        this.f200348f = i16;
    }

    public final void setItemDecoration(b75.a itemDecoration) {
        o.g(itemDecoration, "itemDecoration");
        this.f200349g = itemDecoration;
    }

    public final void setLayoutManager(a layoutManager) {
        o.g(layoutManager, "layoutManager");
        this.f200346d = layoutManager;
        layoutManager.f200353a = this;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        o.g(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, hh0.a.C);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float f16 = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        float f17 = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        float f18 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
        float f19 = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        o.f(context, "getContext(...)");
        LayoutParams layoutParams = new LayoutParams(context, attrs);
        layoutParams.f200352a = new b(f16, f17, f18, f19);
        return layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatioLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f200351i = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatioLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f200351i = new HashMap();
    }
}
