package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import g4.o1;
import g4.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class FlexboxLayout extends ViewGroup implements a {

    /* renamed from: d, reason: collision with root package name */
    public int f25801d;

    /* renamed from: e, reason: collision with root package name */
    public int f25802e;

    /* renamed from: f, reason: collision with root package name */
    public int f25803f;

    /* renamed from: g, reason: collision with root package name */
    public int f25804g;

    /* renamed from: h, reason: collision with root package name */
    public int f25805h;

    /* renamed from: i, reason: collision with root package name */
    public int f25806i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f25807m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f25808n;

    /* renamed from: o, reason: collision with root package name */
    public int f25809o;

    /* renamed from: p, reason: collision with root package name */
    public int f25810p;

    /* renamed from: q, reason: collision with root package name */
    public int f25811q;

    /* renamed from: r, reason: collision with root package name */
    public int f25812r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f25813s;

    /* renamed from: t, reason: collision with root package name */
    public SparseIntArray f25814t;

    /* renamed from: u, reason: collision with root package name */
    public final f f25815u;

    /* renamed from: v, reason: collision with root package name */
    public List f25816v;

    /* renamed from: w, reason: collision with root package name */
    public final d f25817w;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (this.f25814t == null) {
            this.f25814t = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f25814t;
        f fVar = this.f25815u;
        a aVar = fVar.f25881a;
        int flexItemCount = aVar.getFlexItemCount();
        List listF = fVar.f(flexItemCount);
        e eVar = new e(null);
        if (view == null || !(layoutParams instanceof FlexItem)) {
            eVar.f25880e = 1;
        } else {
            eVar.f25880e = ((FlexItem) layoutParams).getOrder();
        }
        if (i16 == -1 || i16 == flexItemCount || i16 >= aVar.getFlexItemCount()) {
            eVar.f25879d = flexItemCount;
        } else {
            eVar.f25879d = i16;
            for (int i17 = i16; i17 < flexItemCount; i17++) {
                ((e) ((ArrayList) listF).get(i17)).f25879d++;
            }
        }
        ((ArrayList) listF).add(eVar);
        this.f25813s = fVar.r(flexItemCount + 1, listF, sparseIntArray);
        super.addView(view, i16, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i16, int i17, b bVar) {
        if (q(i16, i17)) {
            if (l()) {
                int i18 = bVar.f25863e;
                int i19 = this.f25812r;
                bVar.f25863e = i18 + i19;
                bVar.f25864f += i19;
                return;
            }
            int i26 = bVar.f25863e;
            int i27 = this.f25811q;
            bVar.f25863e = i26 + i27;
            bVar.f25864f += i27;
        }
    }

    @Override // com.google.android.flexbox.a
    public View c(int i16) {
        return getChildAt(i16);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.a
    public int d(int i16, int i17, int i18) {
        return ViewGroup.getChildMeasureSpec(i16, i17, i18);
    }

    @Override // com.google.android.flexbox.a
    public int e(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public View f(int i16) {
        return p(i16);
    }

    @Override // com.google.android.flexbox.a
    public int g(View view, int i16, int i17) {
        int i18;
        int i19;
        if (l()) {
            i18 = q(i16, i17) ? 0 + this.f25812r : 0;
            if ((this.f25810p & 4) <= 0) {
                return i18;
            }
            i19 = this.f25812r;
        } else {
            i18 = q(i16, i17) ? 0 + this.f25811q : 0;
            if ((this.f25809o & 4) <= 0) {
                return i18;
            }
            i19 = this.f25811q;
        }
        return i18 + i19;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f25805h;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f25804g;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f25807m;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f25808n;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f25801d;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f25816v.size());
        for (b bVar : this.f25816v) {
            if (bVar.f25866h - bVar.f25867i != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<b> getFlexLinesInternal() {
        return this.f25816v;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f25802e;
    }

    public int getJustifyContent() {
        return this.f25803f;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator it = this.f25816v.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((b) it.next()).f25863e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f25806i;
    }

    public int getShowDividerHorizontal() {
        return this.f25809o;
    }

    public int getShowDividerVertical() {
        return this.f25810p;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f25816v.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            b bVar = (b) this.f25816v.get(i17);
            if (r(i17)) {
                i16 += l() ? this.f25811q : this.f25812r;
            }
            if (s(i17)) {
                i16 += l() ? this.f25811q : this.f25812r;
            }
            i16 += bVar.f25865g;
        }
        return i16;
    }

    public final void h(Canvas canvas, boolean z16, boolean z17) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f25816v.size();
        for (int i16 = 0; i16 < size; i16++) {
            b bVar = (b) this.f25816v.get(i16);
            for (int i17 = 0; i17 < bVar.f25866h; i17++) {
                int i18 = bVar.f25873o + i17;
                View viewP = p(i18);
                if (viewP != null && viewP.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewP.getLayoutParams();
                    if (q(i18, i17)) {
                        o(canvas, z16 ? viewP.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewP.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f25812r, bVar.f25860b, bVar.f25865g);
                    }
                    if (i17 == bVar.f25866h - 1 && (this.f25810p & 4) > 0) {
                        o(canvas, z16 ? (viewP.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f25812r : viewP.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, bVar.f25860b, bVar.f25865g);
                    }
                }
            }
            if (r(i16)) {
                n(canvas, paddingLeft, z17 ? bVar.f25862d : bVar.f25860b - this.f25811q, iMax);
            }
            if (s(i16) && (this.f25809o & 4) > 0) {
                n(canvas, paddingLeft, z17 ? bVar.f25860b - this.f25811q : bVar.f25862d, iMax);
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public int i(int i16, int i17, int i18) {
        return ViewGroup.getChildMeasureSpec(i16, i17, i18);
    }

    @Override // com.google.android.flexbox.a
    public void j(b bVar) {
        if (l()) {
            if ((this.f25810p & 4) > 0) {
                int i16 = bVar.f25863e;
                int i17 = this.f25812r;
                bVar.f25863e = i16 + i17;
                bVar.f25864f += i17;
                return;
            }
            return;
        }
        if ((this.f25809o & 4) > 0) {
            int i18 = bVar.f25863e;
            int i19 = this.f25811q;
            bVar.f25863e = i18 + i19;
            bVar.f25864f += i19;
        }
    }

    @Override // com.google.android.flexbox.a
    public void k(int i16, View view) {
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i16 = this.f25801d;
        return i16 == 0 || i16 == 1;
    }

    public final void m(Canvas canvas, boolean z16, boolean z17) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f25816v.size();
        for (int i16 = 0; i16 < size; i16++) {
            b bVar = (b) this.f25816v.get(i16);
            for (int i17 = 0; i17 < bVar.f25866h; i17++) {
                int i18 = bVar.f25873o + i17;
                View viewP = p(i18);
                if (viewP != null && viewP.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewP.getLayoutParams();
                    if (q(i18, i17)) {
                        n(canvas, bVar.f25859a, z17 ? viewP.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewP.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f25811q, bVar.f25865g);
                    }
                    if (i17 == bVar.f25866h - 1 && (this.f25809o & 4) > 0) {
                        n(canvas, bVar.f25859a, z17 ? (viewP.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f25811q : viewP.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, bVar.f25865g);
                    }
                }
            }
            if (r(i16)) {
                o(canvas, z16 ? bVar.f25861c : bVar.f25859a - this.f25812r, paddingTop, iMax);
            }
            if (s(i16) && (this.f25810p & 4) > 0) {
                o(canvas, z16 ? bVar.f25859a - this.f25812r : bVar.f25861c, paddingTop, iMax);
            }
        }
    }

    public final void n(Canvas canvas, int i16, int i17, int i18) {
        Drawable drawable = this.f25807m;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i16, i17, i18 + i16, this.f25811q + i17);
        this.f25807m.draw(canvas);
    }

    public final void o(Canvas canvas, int i16, int i17, int i18) {
        Drawable drawable = this.f25808n;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i16, i17, this.f25812r + i16, i18 + i17);
        this.f25808n.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f25808n == null && this.f25807m == null) {
            return;
        }
        if (this.f25809o == 0 && this.f25810p == 0) {
            return;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = y0.d(this);
        int i16 = this.f25801d;
        if (i16 == 0) {
            h(canvas, iD == 1, this.f25802e == 2);
            return;
        }
        if (i16 == 1) {
            h(canvas, iD != 1, this.f25802e == 2);
            return;
        }
        if (i16 == 2) {
            boolean z16 = iD == 1;
            if (this.f25802e == 2) {
                z16 = !z16;
            }
            m(canvas, z16, false);
            return;
        }
        if (i16 != 3) {
            return;
        }
        boolean z17 = iD == 1;
        if (this.f25802e == 2) {
            z17 = !z17;
        }
        m(canvas, z17, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        boolean z17;
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = y0.d(this);
        int i26 = this.f25801d;
        if (i26 == 0) {
            t(iD == 1, i16, i17, i18, i19);
            return;
        }
        if (i26 == 1) {
            t(iD != 1, i16, i17, i18, i19);
            return;
        }
        if (i26 == 2) {
            z17 = iD == 1;
            u(this.f25802e == 2 ? !z17 : z17, false, i16, i17, i18, i19);
        } else if (i26 == 3) {
            z17 = iD == 1;
            u(this.f25802e == 2 ? !z17 : z17, true, i16, i17, i18, i19);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f25801d);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        boolean z16;
        if (this.f25814t == null) {
            this.f25814t = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f25814t;
        f fVar = this.f25815u;
        a aVar = fVar.f25881a;
        int flexItemCount = aVar.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            z16 = true;
            break;
        }
        for (int i18 = 0; i18 < flexItemCount; i18++) {
            View viewC = aVar.c(i18);
            if (viewC != null && ((FlexItem) viewC.getLayoutParams()).getOrder() != sparseIntArray.get(i18)) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        if (z16) {
            SparseIntArray sparseIntArray2 = this.f25814t;
            int flexItemCount2 = fVar.f25881a.getFlexItemCount();
            this.f25813s = fVar.r(flexItemCount2, fVar.f(flexItemCount2), sparseIntArray2);
        }
        int i19 = this.f25801d;
        d dVar = this.f25817w;
        if (i19 != 0 && i19 != 1) {
            if (i19 != 2 && i19 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f25801d);
            }
            this.f25816v.clear();
            dVar.f25877a = null;
            dVar.f25878b = 0;
            this.f25815u.b(this.f25817w, i17, i16, Integer.MAX_VALUE, 0, -1, null);
            this.f25816v = dVar.f25877a;
            fVar.h(i16, i17, 0);
            fVar.g(i16, i17, getPaddingLeft() + getPaddingRight());
            fVar.u(0);
            v(this.f25801d, i16, i17, dVar.f25878b);
            return;
        }
        this.f25816v.clear();
        dVar.f25877a = null;
        dVar.f25878b = 0;
        this.f25815u.b(this.f25817w, i16, i17, Integer.MAX_VALUE, 0, -1, null);
        this.f25816v = dVar.f25877a;
        fVar.h(i16, i17, 0);
        if (this.f25804g == 3) {
            for (b bVar : this.f25816v) {
                int iMax = Integer.MIN_VALUE;
                for (int i26 = 0; i26 < bVar.f25866h; i26++) {
                    View viewP = p(bVar.f25873o + i26);
                    if (viewP != null && viewP.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewP.getLayoutParams();
                        iMax = this.f25802e != 2 ? Math.max(iMax, viewP.getMeasuredHeight() + Math.max(bVar.f25870l - viewP.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewP.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((bVar.f25870l - viewP.getMeasuredHeight()) + viewP.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                bVar.f25865g = iMax;
            }
        }
        fVar.g(i16, i17, getPaddingTop() + getPaddingBottom());
        fVar.u(0);
        v(this.f25801d, i16, i17, dVar.f25878b);
    }

    public View p(int i16) {
        if (i16 < 0) {
            return null;
        }
        int[] iArr = this.f25813s;
        if (i16 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i16]);
    }

    public final boolean q(int i16, int i17) {
        boolean z16;
        int i18 = 1;
        while (true) {
            if (i18 > i17) {
                z16 = true;
                break;
            }
            View viewP = p(i16 - i18);
            if (viewP != null && viewP.getVisibility() != 8) {
                z16 = false;
                break;
            }
            i18++;
        }
        return z16 ? l() ? (this.f25810p & 1) != 0 : (this.f25809o & 1) != 0 : l() ? (this.f25810p & 2) != 0 : (this.f25809o & 2) != 0;
    }

    public final boolean r(int i16) {
        boolean z16;
        if (i16 < 0 || i16 >= this.f25816v.size()) {
            return false;
        }
        int i17 = 0;
        while (true) {
            if (i17 >= i16) {
                z16 = true;
                break;
            }
            b bVar = (b) this.f25816v.get(i17);
            if (bVar.f25866h - bVar.f25867i > 0) {
                z16 = false;
                break;
            }
            i17++;
        }
        return z16 ? l() ? (this.f25809o & 1) != 0 : (this.f25810p & 1) != 0 : l() ? (this.f25809o & 2) != 0 : (this.f25810p & 2) != 0;
    }

    public final boolean s(int i16) {
        if (i16 < 0 || i16 >= this.f25816v.size()) {
            return false;
        }
        for (int i17 = i16 + 1; i17 < this.f25816v.size(); i17++) {
            b bVar = (b) this.f25816v.get(i17);
            if (bVar.f25866h - bVar.f25867i > 0) {
                return false;
            }
        }
        return l() ? (this.f25809o & 4) != 0 : (this.f25810p & 4) != 0;
    }

    public void setAlignContent(int i16) {
        if (this.f25805h != i16) {
            this.f25805h = i16;
            requestLayout();
        }
    }

    public void setAlignItems(int i16) {
        if (this.f25804g != i16) {
            this.f25804g = i16;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f25807m) {
            return;
        }
        this.f25807m = drawable;
        if (drawable != null) {
            this.f25811q = drawable.getIntrinsicHeight();
        } else {
            this.f25811q = 0;
        }
        if (this.f25807m == null && this.f25808n == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f25808n) {
            return;
        }
        this.f25808n = drawable;
        if (drawable != null) {
            this.f25812r = drawable.getIntrinsicWidth();
        } else {
            this.f25812r = 0;
        }
        if (this.f25807m == null && this.f25808n == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i16) {
        if (this.f25801d != i16) {
            this.f25801d = i16;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<b> list) {
        this.f25816v = list;
    }

    public void setFlexWrap(int i16) {
        if (this.f25802e != i16) {
            this.f25802e = i16;
            requestLayout();
        }
    }

    public void setJustifyContent(int i16) {
        if (this.f25803f != i16) {
            this.f25803f = i16;
            requestLayout();
        }
    }

    public void setMaxLine(int i16) {
        if (this.f25806i != i16) {
            this.f25806i = i16;
            requestLayout();
        }
    }

    public void setShowDivider(int i16) {
        setShowDividerVertical(i16);
        setShowDividerHorizontal(i16);
    }

    public void setShowDividerHorizontal(int i16) {
        if (i16 != this.f25809o) {
            this.f25809o = i16;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i16) {
        if (i16 != this.f25810p) {
            this.f25810p = i16;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.t(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.u(boolean, boolean, int, int, int, int):void");
    }

    public final void v(int i16, int i17, int i18, int i19) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        int mode2 = View.MeasureSpec.getMode(i18);
        int size2 = View.MeasureSpec.getSize(i18);
        if (i16 == 0 || i16 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i16 != 2 && i16 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i16);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i19 = View.combineMeasuredStates(i19, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i17, i19);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i17, i19);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i19 = View.combineMeasuredStates(i19, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i17, i19);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i19 = View.combineMeasuredStates(i19, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i18, i19);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i18, i19);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i19 = View.combineMeasuredStates(i19, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i18, i19);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f25806i = -1;
        this.f25815u = new f(this);
        this.f25816v = new ArrayList();
        this.f25817w = new d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f25904a, i16, 0);
        this.f25801d = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f25802e = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f25803f = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.f25804g = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f25805h = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f25806i = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i17 != 0) {
            this.f25810p = i17;
            this.f25809o = i17;
        }
        int i18 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i18 != 0) {
            this.f25810p = i18;
        }
        int i19 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i19 != 0) {
            this.f25809o = i19;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new g();

        /* renamed from: d, reason: collision with root package name */
        public int f25818d;

        /* renamed from: e, reason: collision with root package name */
        public float f25819e;

        /* renamed from: f, reason: collision with root package name */
        public float f25820f;

        /* renamed from: g, reason: collision with root package name */
        public int f25821g;

        /* renamed from: h, reason: collision with root package name */
        public float f25822h;

        /* renamed from: i, reason: collision with root package name */
        public int f25823i;

        /* renamed from: m, reason: collision with root package name */
        public int f25824m;

        /* renamed from: n, reason: collision with root package name */
        public int f25825n;

        /* renamed from: o, reason: collision with root package name */
        public int f25826o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f25827p;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f25905b);
            this.f25818d = typedArrayObtainStyledAttributes.getInt(8, 1);
            this.f25819e = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            this.f25820f = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            this.f25821g = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.f25822h = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.f25823i = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            this.f25824m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            this.f25825n = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
            this.f25826o = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
            this.f25827p = typedArrayObtainStyledAttributes.getBoolean(9, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        public void B1(int i16) {
            this.f25823i = i16;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void M0(int i16) {
            this.f25824m = i16;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float U0() {
            return this.f25822h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean b1() {
            return this.f25827p;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.f25821g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.f25819e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.f25820f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.f25826o;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.f25825n;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.f25824m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.f25823i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f25818d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f25818d);
            parcel.writeFloat(this.f25819e);
            parcel.writeFloat(this.f25820f);
            parcel.writeInt(this.f25821g);
            parcel.writeFloat(this.f25822h);
            parcel.writeInt(this.f25823i);
            parcel.writeInt(this.f25824m);
            parcel.writeInt(this.f25825n);
            parcel.writeInt(this.f25826o);
            parcel.writeByte(this.f25827p ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
            this.f25818d = layoutParams.f25818d;
            this.f25819e = layoutParams.f25819e;
            this.f25820f = layoutParams.f25820f;
            this.f25821g = layoutParams.f25821g;
            this.f25822h = layoutParams.f25822h;
            this.f25823i = layoutParams.f25823i;
            this.f25824m = layoutParams.f25824m;
            this.f25825n = layoutParams.f25825n;
            this.f25826o = layoutParams.f25826o;
            this.f25827p = layoutParams.f25827p;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
        }

        public LayoutParams(int i16, int i17) {
            super(new ViewGroup.LayoutParams(i16, i17));
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f25818d = 1;
            this.f25819e = 0.0f;
            this.f25820f = 1.0f;
            this.f25821g = -1;
            this.f25822h = -1.0f;
            this.f25823i = -1;
            this.f25824m = -1;
            this.f25825n = 16777215;
            this.f25826o = 16777215;
            this.f25818d = parcel.readInt();
            this.f25819e = parcel.readFloat();
            this.f25820f = parcel.readFloat();
            this.f25821g = parcel.readInt();
            this.f25822h = parcel.readFloat();
            this.f25823i = parcel.readInt();
            this.f25824m = parcel.readInt();
            this.f25825n = parcel.readInt();
            this.f25826o = parcel.readInt();
            this.f25827p = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
