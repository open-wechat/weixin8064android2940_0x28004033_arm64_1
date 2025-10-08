package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.legacy.widget.Space;
import com.tencent.mm.R;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;
import q4.b;
import q4.c;
import q4.d;
import q4.e;
import q4.f;
import q4.h;
import q4.i;
import q4.j;
import q4.n;
import q4.o;
import q4.q;
import q4.r;

/* loaded from: classes12.dex */
public class GridLayout extends ViewGroup {
    public static final j A;
    public static final j B;
    public static final j C;
    public static final j D;
    public static final j E;
    public static final j F;

    /* renamed from: o */
    public static final Printer f7205o = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: p */
    public static final Printer f7206p = new q4.a();

    /* renamed from: q */
    public static final int f7207q = 3;

    /* renamed from: r */
    public static final int f7208r = 4;

    /* renamed from: s */
    public static final int f7209s = 1;

    /* renamed from: t */
    public static final int f7210t = 6;

    /* renamed from: u */
    public static final int f7211u = 5;

    /* renamed from: v */
    public static final int f7212v = 2;

    /* renamed from: w */
    public static final j f7213w = new b();

    /* renamed from: x */
    public static final j f7214x;

    /* renamed from: y */
    public static final j f7215y;

    /* renamed from: z */
    public static final j f7216z;

    /* renamed from: d */
    public final a f7217d;

    /* renamed from: e */
    public final a f7218e;

    /* renamed from: f */
    public int f7219f;

    /* renamed from: g */
    public boolean f7220g;

    /* renamed from: h */
    public int f7221h;

    /* renamed from: i */
    public final int f7222i;

    /* renamed from: m */
    public int f7223m;

    /* renamed from: n */
    public Printer f7224n;

    static {
        c cVar = new c();
        d dVar = new d();
        f7214x = cVar;
        f7215y = dVar;
        f7216z = cVar;
        A = dVar;
        B = new e(cVar, dVar);
        C = new e(dVar, cVar);
        D = new f();
        E = new h();
        F = new i();
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f7217d = new a(this, true);
        this.f7218e = new a(this, false);
        this.f7219f = 0;
        this.f7220g = false;
        this.f7221h = 1;
        this.f7223m = 0;
        this.f7224n = f7205o;
        this.f7222i = context.getResources().getDimensionPixelOffset(R.dimen.su);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p4.a.f324133a);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(f7208r, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(f7209s, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(f7207q, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(f7210t, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(0, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f7211u, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f7212v, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j d(int i16, boolean z16) {
        int i17 = (i16 & (z16 ? 7 : 112)) >> (z16 ? 0 : 4);
        return i17 != 1 ? i17 != 3 ? i17 != 5 ? i17 != 7 ? i17 != 8388611 ? i17 != 8388613 ? f7213w : A : f7216z : F : z16 ? C : f7215y : z16 ? B : f7214x : D;
    }

    public static void g(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    public static void k(LayoutParams layoutParams, int i16, int i17, int i18, int i19) {
        o oVar = new o(i16, i17 + i16);
        r rVar = layoutParams.f7226a;
        layoutParams.f7226a = new r(rVar.f332927a, oVar, rVar.f332929c, rVar.f332930d);
        o oVar2 = new o(i18, i19 + i18);
        r rVar2 = layoutParams.f7227b;
        layoutParams.f7227b = new r(rVar2.f332927a, oVar2, rVar2.f332929c, rVar2.f332930d);
    }

    public static r l(int i16, int i17, j jVar, float f16) {
        return new r(i16 != Integer.MIN_VALUE, new o(i16, i17 + i16), jVar, f16);
    }

    public final void a(LayoutParams layoutParams, boolean z16) {
        String str = z16 ? "column" : "row";
        o oVar = (z16 ? layoutParams.f7227b : layoutParams.f7226a).f332928b;
        int i16 = oVar.f332920a;
        if (i16 != Integer.MIN_VALUE && i16 < 0) {
            g(str.concat(" indices must be positive"));
            throw null;
        }
        int i17 = (z16 ? this.f7217d : this.f7218e).f7229b;
        if (i17 != Integer.MIN_VALUE) {
            int i18 = oVar.f332921b;
            if (i18 > i17) {
                g(str + " indices (start + span) mustn't exceed the " + str + " count");
                throw null;
            }
            if (i18 - i16 <= i17) {
                return;
            }
            g(str + " span mustn't exceed the " + str + " count");
            throw null;
        }
    }

    public final int b() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                iHashCode = (iHashCode * 31) + ((LayoutParams) childAt.getLayoutParams()).hashCode();
            }
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0092 A[EDGE_INSN: B:150:0x0092->B:137:0x0092 BREAK  A[LOOP:1: B:121:0x0070->B:155:0x0070], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.gridlayout.widget.GridLayout.c():void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        a(layoutParams2, true);
        a(layoutParams2, false);
        return true;
    }

    public final int e(View view, boolean z16, boolean z17) {
        int[] iArr;
        if (this.f7221h == 1) {
            return f(view, z16, z17);
        }
        a aVar = z16 ? this.f7217d : this.f7218e;
        if (z17) {
            if (aVar.f7237j == null) {
                aVar.f7237j = new int[aVar.f() + 1];
            }
            if (!aVar.f7238k) {
                aVar.c(true);
                aVar.f7238k = true;
            }
            iArr = aVar.f7237j;
        } else {
            if (aVar.f7239l == null) {
                aVar.f7239l = new int[aVar.f() + 1];
            }
            if (!aVar.f7240m) {
                aVar.c(false);
                aVar.f7240m = true;
            }
            iArr = aVar.f7239l;
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        o oVar = (z16 ? layoutParams.f7227b : layoutParams.f7226a).f332928b;
        return iArr[z17 ? oVar.f332920a : oVar.f332921b];
    }

    public int f(View view, boolean z16, boolean z17) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i16 = z16 ? z17 ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : z17 ? ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        if (i16 != Integer.MIN_VALUE) {
            return i16;
        }
        if (this.f7220g) {
            r rVar = z16 ? layoutParams.f7227b : layoutParams.f7226a;
            a aVar = z16 ? this.f7217d : this.f7218e;
            o oVar = rVar.f332928b;
            if (z16) {
                WeakHashMap weakHashMap = o1.f235921a;
                if (y0.d(this) == 1) {
                    z17 = !z17;
                }
            }
            if (z17) {
                int i17 = oVar.f332920a;
            } else {
                int i18 = oVar.f332921b;
                aVar.f();
            }
            if (view.getClass() != Space.class && view.getClass() != android.widget.Space.class) {
                return this.f7222i / 2;
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        r rVar = r.f332926e;
        return new LayoutParams(rVar, rVar);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getAlignmentMode() {
        return this.f7221h;
    }

    public int getColumnCount() {
        return this.f7217d.f();
    }

    public int getOrientation() {
        return this.f7219f;
    }

    public Printer getPrinter() {
        return this.f7224n;
    }

    public int getRowCount() {
        return this.f7218e.f();
    }

    public boolean getUseDefaultMargins() {
        return this.f7220g;
    }

    public final void h() {
        this.f7223m = 0;
        a aVar = this.f7217d;
        if (aVar != null) {
            aVar.l();
        }
        a aVar2 = this.f7218e;
        if (aVar2 != null) {
            aVar2.l();
        }
        if (aVar == null || aVar2 == null) {
            return;
        }
        aVar.m();
        aVar2.m();
    }

    public final void i(View view, int i16, int i17, int i18, int i19) {
        view.measure(ViewGroup.getChildMeasureSpec(i16, e(view, true, true) + e(view, true, false), i18), ViewGroup.getChildMeasureSpec(i17, e(view, false, true) + e(view, false, false), i19));
    }

    public final void j(int i16, int i17, boolean z16) {
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z16) {
                    i(childAt, i16, i17, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                } else {
                    boolean z17 = this.f7219f == 0;
                    r rVar = z17 ? layoutParams.f7227b : layoutParams.f7226a;
                    if (rVar.a(z17) == F) {
                        int[] iArrH = (z17 ? this.f7217d : this.f7218e).h();
                        o oVar = rVar.f332928b;
                        int iE = (iArrH[oVar.f332921b] - iArrH[oVar.f332920a]) - (e(childAt, z17, true) + e(childAt, z17, false));
                        if (z17) {
                            i(childAt, i16, i17, iE, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                        } else {
                            i(childAt, i16, i17, ((ViewGroup.MarginLayoutParams) layoutParams).width, iE);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int[] iArr;
        a aVar;
        int i26;
        boolean z17;
        int i27;
        GridLayout gridLayout = this;
        c();
        int i28 = i18 - i16;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i29 = (i28 - paddingLeft) - paddingRight;
        a aVar2 = gridLayout.f7217d;
        aVar2.f7249v.f332922a = i29;
        aVar2.f7250w.f332922a = -i29;
        boolean z18 = false;
        aVar2.f7244q = false;
        aVar2.h();
        int i36 = ((i19 - i17) - paddingTop) - paddingBottom;
        a aVar3 = gridLayout.f7218e;
        aVar3.f7249v.f332922a = i36;
        aVar3.f7250w.f332922a = -i36;
        aVar3.f7244q = false;
        aVar3.h();
        int[] iArrH = aVar2.h();
        int[] iArrH2 = aVar3.h();
        int childCount = getChildCount();
        int i37 = 0;
        while (i37 < childCount) {
            View childAt = gridLayout.getChildAt(i37);
            if (childAt.getVisibility() == 8) {
                i26 = i37;
                i27 = childCount;
                aVar = aVar2;
                z17 = z18;
                iArr = iArrH;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                r rVar = layoutParams.f7227b;
                r rVar2 = layoutParams.f7226a;
                o oVar = rVar.f332928b;
                o oVar2 = rVar2.f332928b;
                int i38 = childCount;
                int i39 = iArrH[oVar.f332920a];
                int i46 = iArrH2[oVar2.f332920a];
                int i47 = iArrH[oVar.f332921b];
                int i48 = iArrH2[oVar2.f332921b];
                int i49 = i47 - i39;
                int i56 = i48 - i46;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                iArr = iArrH;
                j jVarA = rVar.a(true);
                j jVarA2 = rVar2.a(false);
                q qVarG = aVar2.g();
                n nVar = (n) qVarG.f332925c[qVarG.f332923a[i37]];
                q qVarG2 = aVar3.g();
                aVar = aVar2;
                n nVar2 = (n) qVarG2.f332925c[qVarG2.f332923a[i37]];
                i26 = i37;
                int iD = jVarA.d(childAt, i49 - nVar.d(true));
                int iD2 = jVarA2.d(childAt, i56 - nVar2.d(true));
                int iE = gridLayout.e(childAt, true, true);
                int iE2 = gridLayout.e(childAt, false, true);
                int iE3 = gridLayout.e(childAt, true, false);
                int i57 = iE + iE3;
                int iE4 = iE2 + gridLayout.e(childAt, false, false);
                z17 = false;
                i27 = i38;
                int iA = nVar.a(this, childAt, jVarA, measuredWidth + i57, true);
                int iA2 = nVar2.a(this, childAt, jVarA2, measuredHeight + iE4, false);
                int iE5 = jVarA.e(childAt, measuredWidth, i49 - i57);
                int iE6 = jVarA2.e(childAt, measuredHeight, i56 - iE4);
                int i58 = i39 + iD + iA;
                WeakHashMap weakHashMap = o1.f235921a;
                int i59 = !(y0.d(this) == 1) ? paddingLeft + iE + i58 : (((i28 - iE5) - paddingRight) - iE3) - i58;
                int i66 = paddingTop + i46 + iD2 + iA2 + iE2;
                if (iE5 != childAt.getMeasuredWidth() || iE6 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iE5, 1073741824), View.MeasureSpec.makeMeasureSpec(iE6, 1073741824));
                }
                childAt.layout(i59, i66, iE5 + i59, iE6 + i66);
            }
            i37 = i26 + 1;
            gridLayout = this;
            iArrH = iArr;
            aVar2 = aVar;
            childCount = i27;
            z18 = z17;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iJ;
        int iJ2;
        c();
        a aVar = this.f7218e;
        a aVar2 = this.f7217d;
        if (aVar2 != null && aVar != null) {
            aVar2.m();
            aVar.m();
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingLeft) + i16), View.MeasureSpec.getMode(i16));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingTop) + i17), View.MeasureSpec.getMode(i17));
        j(iMakeMeasureSpec, iMakeMeasureSpec2, true);
        if (this.f7219f == 0) {
            iJ2 = aVar2.j(iMakeMeasureSpec);
            j(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iJ = aVar.j(iMakeMeasureSpec2);
        } else {
            iJ = aVar.j(iMakeMeasureSpec2);
            j(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iJ2 = aVar2.j(iMakeMeasureSpec);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iJ2 + paddingLeft, getSuggestedMinimumWidth()), i16, 0), View.resolveSizeAndState(Math.max(iJ + paddingTop, getSuggestedMinimumHeight()), i17, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        h();
    }

    public void setAlignmentMode(int i16) {
        this.f7221h = i16;
        requestLayout();
    }

    public void setColumnCount(int i16) {
        this.f7217d.n(i16);
        h();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z16) {
        a aVar = this.f7217d;
        aVar.f7248u = z16;
        aVar.l();
        h();
        requestLayout();
    }

    public void setOrientation(int i16) {
        if (this.f7219f != i16) {
            this.f7219f = i16;
            h();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f7206p;
        }
        this.f7224n = printer;
    }

    public void setRowCount(int i16) {
        this.f7218e.n(i16);
        h();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z16) {
        a aVar = this.f7218e;
        aVar.f7248u = z16;
        aVar.l();
        h();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z16) {
        this.f7220g = z16;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        public static final int f7225c = 1;

        /* renamed from: a */
        public r f7226a;

        /* renamed from: b */
        public r f7227b;

        public LayoutParams(r rVar, r rVar2) {
            super(-2, -2);
            r rVar3 = r.f332926e;
            this.f7226a = rVar3;
            this.f7227b = rVar3;
            setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.f7226a = rVar;
            this.f7227b = rVar2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f7227b.equals(layoutParams.f7227b) && this.f7226a.equals(layoutParams.f7226a);
        }

        public int hashCode() {
            return (this.f7226a.hashCode() * 31) + this.f7227b.hashCode();
        }

        @Override // android.view.ViewGroup.LayoutParams
        public void setBaseAttributes(TypedArray typedArray, int i16, int i17) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i16, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i17, -2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            r rVar = r.f332926e;
            this.f7226a = rVar;
            this.f7227b = rVar;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            r rVar = r.f332926e;
            this.f7226a = rVar;
            this.f7227b = rVar;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            r rVar = r.f332926e;
            this.f7226a = rVar;
            this.f7227b = rVar;
            this.f7226a = layoutParams.f7226a;
            this.f7227b = layoutParams.f7227b;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            r rVar = r.f332926e;
            this.f7226a = rVar;
            this.f7227b = rVar;
            int[] iArr = p4.a.f324134b;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
                try {
                    int i16 = typedArrayObtainStyledAttributes.getInt(10, 0);
                    int i17 = typedArrayObtainStyledAttributes.getInt(7, Integer.MIN_VALUE);
                    int i18 = f7225c;
                    this.f7227b = GridLayout.l(i17, typedArrayObtainStyledAttributes.getInt(8, i18), GridLayout.d(i16, true), typedArrayObtainStyledAttributes.getFloat(9, 0.0f));
                    this.f7226a = GridLayout.l(typedArrayObtainStyledAttributes.getInt(11, Integer.MIN_VALUE), typedArrayObtainStyledAttributes.getInt(12, i18), GridLayout.d(i16, false), typedArrayObtainStyledAttributes.getFloat(13, 0.0f));
                } finally {
                }
            } finally {
            }
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
