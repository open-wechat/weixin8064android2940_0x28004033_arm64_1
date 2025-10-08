package com.tencent.mm.plugin.game.chatroom.view.flow;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import bu2.m0;
import java.util.ArrayList;
import java.util.List;
import ou2.a;
import ou2.c;
import ou2.d;
import ou2.e;
import ou2.f;
import ou2.g;
import ou2.h;

/* loaded from: classes12.dex */
public class FlowView extends ViewGroup {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f130705r = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f130706d;

    /* renamed from: e, reason: collision with root package name */
    public int f130707e;

    /* renamed from: f, reason: collision with root package name */
    public float f130708f;

    /* renamed from: g, reason: collision with root package name */
    public int f130709g;

    /* renamed from: h, reason: collision with root package name */
    public float f130710h;

    /* renamed from: i, reason: collision with root package name */
    public float f130711i;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f130712m;

    /* renamed from: n, reason: collision with root package name */
    public int f130713n;

    /* renamed from: o, reason: collision with root package name */
    public a f130714o;

    /* renamed from: p, reason: collision with root package name */
    public e f130715p;

    /* renamed from: q, reason: collision with root package name */
    public int f130716q;

    public FlowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130716q = -1;
        b(context, attributeSet);
    }

    public final View a(int i16) throws NoSuchMethodException, SecurityException {
        View viewA = this.f130714o.a(i16, null, this);
        viewA.setOnClickListener(new c(this, i16));
        viewA.setOnLongClickListener(new d(this, i16));
        return viewA;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        this.f130708f = -1.0f;
        this.f130709g = -1;
        this.f130716q = 0;
        this.f130710h = 10.0f;
        this.f130711i = 10.0f;
        this.f130706d = 1;
        this.f130707e = 5;
        this.f130712m = new ArrayList();
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m0.f18074a)) == null) {
            return;
        }
        this.f130706d = typedArrayObtainStyledAttributes.getInt(4, this.f130706d);
        this.f130707e = typedArrayObtainStyledAttributes.getInt(5, this.f130707e);
        this.f130708f = typedArrayObtainStyledAttributes.getDimension(0, this.f130708f);
        this.f130710h = typedArrayObtainStyledAttributes.getDimension(1, this.f130710h);
        this.f130711i = typedArrayObtainStyledAttributes.getDimension(3, this.f130711i);
        this.f130709g = typedArrayObtainStyledAttributes.getInt(2, this.f130709g);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getCurrentLinesNum() {
        return this.f130716q;
    }

    public float getFlowHeight() {
        return this.f130708f;
    }

    public int getFlowMaxRow() {
        return this.f130709g;
    }

    public int getHorizontalAlign() {
        return this.f130706d;
    }

    public float getHorizontalSpace() {
        return this.f130710h;
    }

    public int getVerticalAlign() {
        return this.f130707e;
    }

    public float getVerticalSpace() {
        return this.f130711i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        a aVar = this.f130714o;
        if (aVar != null) {
            e eVar = this.f130715p;
            if (eVar != null) {
                aVar.f322508a.unregisterObserver(eVar);
            }
            this.f130714o = null;
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.flow.FlowView.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        float f27;
        float f28;
        float f29;
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        int mode = View.MeasureSpec.getMode(i17);
        if (this.f130714o == null || getChildCount() == 0) {
            if (mode != 1073741824) {
                size2 = getPaddingTop() + getPaddingBottom();
            }
            setMeasuredDimension(size, size2);
            return;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        this.f130712m.clear();
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        float f36 = 0.0f;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), 0);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i28 = i18 + measuredWidth;
            if (i28 <= paddingLeft) {
                i19++;
                if (i26 < measuredHeight) {
                    i26 = measuredHeight;
                }
                float f37 = i28;
                float f38 = this.f130710h;
                if (f37 <= paddingLeft - f38) {
                    int i29 = (int) (f37 + f38);
                    if (i27 == childCount - 1) {
                        float f39 = this.f130708f;
                        if (f39 == -1.0f) {
                            float f46 = i26;
                            this.f130712m.add(new float[]{i19, i27, f46});
                            f28 = f36 + f46;
                            f29 = this.f130711i;
                        } else {
                            this.f130712m.add(new float[]{i19, i27, f39});
                            f28 = f36 + this.f130708f;
                            f29 = this.f130711i;
                        }
                        f36 = f28 + f29;
                    }
                    i18 = i29;
                } else {
                    float f47 = this.f130708f;
                    if (f47 == -1.0f) {
                        float f48 = i26;
                        this.f130712m.add(new float[]{i19, i27, f48});
                        f26 = f36 + f48;
                        f27 = this.f130711i;
                    } else {
                        this.f130712m.add(new float[]{i19, i27, f47});
                        f26 = f36 + this.f130708f;
                        f27 = this.f130711i;
                    }
                    f36 = f26 + f27;
                    i18 = 0;
                    i19 = 0;
                    i26 = 0;
                }
            } else {
                float f49 = this.f130708f;
                if (f49 == -1.0f) {
                    float f56 = i26;
                    this.f130712m.add(new float[]{i19, i27 - 1, f56});
                    f16 = f36 + f56;
                    f17 = this.f130711i;
                } else {
                    this.f130712m.add(new float[]{i19, i27 - 1, f49});
                    f16 = f36 + this.f130708f;
                    f17 = this.f130711i;
                }
                f36 = f16 + f17;
                int i36 = (int) (measuredWidth + this.f130710h);
                if (i27 == childCount - 1) {
                    float f57 = this.f130708f;
                    if (f57 == -1.0f) {
                        i19 = 1;
                        float f58 = measuredHeight;
                        this.f130712m.add(new float[]{1, i27, f58});
                        f18 = f36 + f58;
                        f19 = this.f130711i;
                    } else {
                        i19 = 1;
                        this.f130712m.add(new float[]{1, i27, f57});
                        f18 = f36 + this.f130708f;
                        f19 = this.f130711i;
                    }
                    f36 = f18 + f19;
                } else {
                    i19 = 1;
                }
                i18 = i36;
                i26 = measuredHeight;
            }
        }
        int i37 = this.f130709g;
        if (i37 != -1 && i37 >= 0 && this.f130712m.size() > this.f130709g) {
            float f59 = 0.0f;
            for (int i38 = 0; i38 < this.f130709g; i38++) {
                f59 += ((float[]) this.f130712m.get(i38))[2] + this.f130711i;
            }
            f36 = f59;
        }
        int paddingTop = (int) ((f36 - this.f130711i) + getPaddingTop() + getPaddingBottom());
        if (mode != 1073741824) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    public void setAdapter(a aVar) {
        e eVar;
        a aVar2 = this.f130714o;
        if (aVar2 != null && (eVar = this.f130715p) != null) {
            aVar2.f322508a.unregisterObserver(eVar);
        }
        removeAllViews();
        this.f130714o = aVar;
        if (aVar == null) {
            return;
        }
        e eVar2 = new e(this, null);
        this.f130715p = eVar2;
        this.f130714o.f322508a.registerObserver(eVar2);
        List list = ((h) this.f130714o).f322516d;
        int size = list != null ? list.size() : 0;
        this.f130713n = size;
        if (size <= 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            List list2 = ((h) this.f130714o).f322516d;
            if (i16 >= (list2 != null ? list2.size() : 0)) {
                return;
            }
            addView(a(i16));
            i16++;
        }
    }

    public void setFlowHeight(float f16) {
        this.f130708f = f16;
    }

    public void setHorizontalAlign(int i16) {
        this.f130706d = i16;
    }

    public void setHorizontalSpace(float f16) {
        this.f130710h = f16;
    }

    public void setMaxRow(int i16) {
        this.f130709g = i16;
    }

    public void setOnItemClickListener(f fVar) {
    }

    public void setOnItemLongClickListener(g gVar) {
    }

    public void setVerticalAlign(int i16) {
        this.f130707e = i16;
    }

    public void setVerticalSpace(float f16) {
        this.f130711i = f16;
    }

    public FlowView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130716q = -1;
        b(context, attributeSet);
    }
}
