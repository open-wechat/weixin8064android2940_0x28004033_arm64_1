package com.tencent.mm.ui.gridviewheaders;

import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class GridHeadersGridView extends GridView implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, AdapterView.OnItemSelectedListener, AdapterView.OnItemLongClickListener {
    public static final /* synthetic */ int L = 0;
    public o A;
    public AbsListView.OnScrollListener B;
    public int C;
    public View D;
    public Runnable E;
    public final int F;
    public int G;
    public h H;
    public int I;

    /* renamed from: J */
    public int f195553J;
    public boolean K;

    /* renamed from: d */
    public k f195554d;

    /* renamed from: e */
    public l f195555e;

    /* renamed from: f */
    public final q3 f195556f;

    /* renamed from: g */
    public boolean f195557g;

    /* renamed from: h */
    public final Rect f195558h;

    /* renamed from: i */
    public boolean f195559i;

    /* renamed from: m */
    public boolean f195560m;

    /* renamed from: n */
    public int f195561n;

    /* renamed from: o */
    public long f195562o;

    /* renamed from: p */
    public final DataSetObserver f195563p;

    /* renamed from: q */
    public int f195564q;

    /* renamed from: r */
    public int f195565r;

    /* renamed from: s */
    public float f195566s;

    /* renamed from: t */
    public int f195567t;

    /* renamed from: u */
    public boolean f195568u;

    /* renamed from: v */
    public int f195569v;

    /* renamed from: w */
    public m f195570w;

    /* renamed from: x */
    public AdapterView.OnItemClickListener f195571x;

    /* renamed from: y */
    public AdapterView.OnItemLongClickListener f195572y;

    /* renamed from: z */
    public AdapterView.OnItemSelectedListener f195573z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p();

        /* renamed from: d */
        public boolean f195574d;

        public SavedState(Parcel parcel, i iVar) {
            super(parcel);
            this.f195574d = parcel.readByte() != 0;
        }

        public String toString() {
            return "StickyGridHeadersGridView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " areHeadersSticky=" + this.f195574d + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeByte(this.f195574d ? (byte) 1 : (byte) 0);
        }
    }

    public GridHeadersGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.gridViewStyle);
    }

    private int getHeaderHeight() {
        View view = this.D;
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public View d(int i16) {
        if (i16 == -2) {
            return this.D;
        }
        try {
            return (View) getChildAt(i16).getTag();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        View view = this.D;
        int i16 = 0;
        boolean z16 = view != null && this.f195557g && view.getVisibility() == 0;
        int headerHeight = getHeaderHeight();
        int i17 = this.f195564q - headerHeight;
        Rect rect = this.f195558h;
        if (z16 && this.K) {
            rect.left = getPaddingLeft();
            rect.right = getWidth() - getPaddingRight();
            rect.top = this.f195564q;
            rect.bottom = getHeight();
            canvas.save();
            canvas.clipRect(rect);
        }
        super.dispatchDraw(canvas);
        ArrayList arrayList = new ArrayList();
        int firstVisiblePosition = getFirstVisiblePosition();
        int i18 = 0;
        while (firstVisiblePosition <= getLastVisiblePosition()) {
            if (getItemIdAtPosition(firstVisiblePosition) == -1) {
                arrayList.add(Integer.valueOf(i18));
            }
            int i19 = this.f195569v;
            firstVisiblePosition += i19;
            i18 += i19;
        }
        int i26 = 0;
        while (i26 < arrayList.size()) {
            g gVar = (g) getChildAt(((Integer) arrayList.get(i26)).intValue());
            try {
                View view2 = (View) gVar.getTag();
                boolean z17 = ((long) ((e) gVar.getChildAt(i16)).getHeaderId()) == this.f195562o && gVar.getTop() < 0 && this.f195557g;
                if (view2.getVisibility() == 0 && !z17) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), (1073741824 - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.makeMeasureSpec(0, 0));
                    view2.layout(getLeft() + getPaddingLeft(), 0, getRight() - getPaddingRight(), gVar.getHeight());
                    rect.left = getPaddingLeft();
                    rect.right = getWidth() - getPaddingRight();
                    rect.bottom = gVar.getBottom();
                    rect.top = gVar.getTop();
                    canvas.save();
                    canvas.clipRect(rect);
                    canvas.translate(getPaddingLeft(), gVar.getTop());
                    view2.draw(canvas);
                    canvas.restore();
                }
                i26++;
                i16 = 0;
            } catch (Exception unused) {
                return;
            }
        }
        if (z16 && this.K) {
            canvas.restore();
        } else if (!z16) {
            return;
        }
        if (this.D.getWidth() != (getWidth() - getPaddingLeft()) - getPaddingRight()) {
            this.D.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), (1073741824 - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.D.layout(getLeft() + getPaddingLeft(), 0, getRight() - getPaddingRight(), this.D.getHeight());
        }
        rect.left = getPaddingLeft();
        rect.right = getWidth() - getPaddingRight();
        rect.bottom = i17 + headerHeight;
        if (this.f195559i) {
            rect.top = getPaddingTop();
        } else {
            rect.top = 0;
        }
        canvas.save();
        canvas.clipRect(rect);
        canvas.translate(getPaddingLeft(), i17);
        canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) ((this.f195564q * 255.0f) / headerHeight), 31);
        this.D.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0124  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.gridviewheaders.GridHeadersGridView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void f() {
        int i16;
        if (this.D == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824);
        ViewGroup.LayoutParams layoutParams = this.D.getLayoutParams();
        this.D.measure(iMakeMeasureSpec, (layoutParams == null || (i16 = layoutParams.height) <= 0) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i16, 1073741824));
        this.D.layout(getLeft() + getPaddingLeft(), 0, getRight() - getPaddingRight(), this.D.getMeasuredHeight());
    }

    public View getStickiedHeader() {
        return this.D;
    }

    public boolean getStickyHeaderIsTranscluent() {
        return !this.K;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f195571x.onItemClick(adapterView, view, this.H.c(i16).f195582b, j16);
        ie0.a.h(this, "com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        return this.f195572y.onItemLongClick(adapterView, view, this.H.c(i16).f195582b, j16);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f195573z.onItemSelected(adapterView, view, this.H.c(i16).f195582b, j16);
        ie0.a.h(this, "com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int i19 = this.f195567t;
        if (i19 == -1) {
            if (this.f195561n > 0) {
                int iMax = Math.max((View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight(), 0);
                int i26 = iMax / this.f195561n;
                i18 = 1;
                if (i26 > 0) {
                    while (i26 != 1) {
                        int i27 = i26 - 1;
                        if ((this.f195561n * i26) + (this.f195565r * i27) <= iMax) {
                            break;
                        } else {
                            i26 = i27;
                        }
                    }
                    i18 = i26;
                }
            } else {
                i18 = 2;
            }
            this.f195569v = i18;
        } else {
            this.f195569v = i19;
        }
        h hVar = this.H;
        if (hVar != null) {
            int i28 = this.f195569v;
            hVar.f195594i = i28;
            View[] viewArr = new View[i28];
            hVar.f195595m = viewArr;
            Arrays.fill(viewArr, (Object) null);
        }
        f();
        super.onMeasure(i16, i17);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
        this.f195573z.onNothingSelected(adapterView);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f195557g = savedState.f195574d;
        requestLayout();
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f195574d = this.f195557g;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d9  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(android.widget.AbsListView r7, int r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.gridviewheaders.GridHeadersGridView.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        AbsListView.OnScrollListener onScrollListener = this.B;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i16);
        }
        this.C = i16;
        ie0.a.h(this, "com/tencent/mm/ui/gridviewheaders/GridHeadersGridView", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    public void setAreHeadersSticky(boolean z16) {
        if (z16 != this.f195557g) {
            this.f195557g = z16;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z16) {
        super.setClipToPadding(z16);
        this.f195559i = z16;
        this.f195560m = true;
    }

    @Override // android.widget.GridView
    public void setColumnWidth(int i16) {
        super.setColumnWidth(i16);
        this.f195561n = i16;
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int i16) {
        super.setHorizontalSpacing(i16);
        this.f195565r = i16;
    }

    @Override // android.widget.GridView
    public void setNumColumns(int i16) {
        h hVar;
        super.setNumColumns(i16);
        this.f195568u = true;
        this.f195567t = i16;
        if (i16 == -1 || (hVar = this.H) == null) {
            return;
        }
        hVar.f195594i = i16;
        View[] viewArr = new View[i16];
        hVar.f195595m = viewArr;
        Arrays.fill(viewArr, (Object) null);
    }

    public void setOnHeaderClickListener(m mVar) {
        this.f195570w = mVar;
    }

    public void setOnHeaderLongClickListener(n nVar) {
        if (isLongClickable()) {
            return;
        }
        setLongClickable(true);
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f195571x = onItemClickListener;
        super.setOnItemClickListener(this);
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f195572y = onItemLongClickListener;
        super.setOnItemLongClickListener(this);
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f195573z = onItemSelectedListener;
        super.setOnItemSelectedListener(this);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.B = onScrollListener;
    }

    public void setStickyHeaderIsTranscluent(boolean z16) {
        this.K = !z16;
    }

    @Override // android.widget.GridView
    public void setVerticalSpacing(int i16) {
        super.setVerticalSpacing(i16);
        this.G = i16;
    }

    public GridHeadersGridView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f195556f = new q3();
        this.f195557g = true;
        this.f195558h = new Rect();
        this.f195562o = -1L;
        this.f195563p = new i(this);
        this.f195569v = 1;
        this.C = 0;
        this.K = true;
        super.setOnScrollListener(this);
        setVerticalFadingEdgeEnabled(false);
        if (!this.f195568u) {
            this.f195567t = -1;
        }
        this.F = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        b xVar;
        h hVar = this.H;
        DataSetObserver dataSetObserver = this.f195563p;
        if (hVar != null && dataSetObserver != null) {
            hVar.unregisterDataSetObserver(dataSetObserver);
        }
        if (!this.f195560m) {
            this.f195559i = true;
        }
        if (listAdapter instanceof b) {
            xVar = (b) listAdapter;
        } else {
            xVar = listAdapter instanceof t ? new x((t) listAdapter) : new s(listAdapter);
        }
        h hVar2 = new h(getContext(), this, xVar);
        this.H = hVar2;
        hVar2.registerDataSetObserver(dataSetObserver);
        this.f195564q = 0;
        this.D = null;
        this.f195562o = Long.MIN_VALUE;
        super.setAdapter((ListAdapter) this.H);
    }
}
