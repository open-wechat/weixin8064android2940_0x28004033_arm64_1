package com.tencent.mm.ui.widget.happybubble;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.q;
import hh0.a;
import java.util.ArrayList;
import java.util.List;
import jg3.e;
import kotlin.jvm.internal.o;
import l55.i;
import l55.j;
import l55.k;
import l55.l;
import l55.m;
import l55.n;
import wq4.yk;

/* loaded from: classes9.dex */
public class LabelsView extends ViewGroup implements View.OnClickListener {
    public final ArrayList A;
    public final ArrayList B;
    public final ArrayList C;
    public k D;

    /* renamed from: d, reason: collision with root package name */
    public final Context f198699d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f198700e;

    /* renamed from: f, reason: collision with root package name */
    public float f198701f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f198702g;

    /* renamed from: h, reason: collision with root package name */
    public int f198703h;

    /* renamed from: i, reason: collision with root package name */
    public int f198704i;

    /* renamed from: m, reason: collision with root package name */
    public int f198705m;

    /* renamed from: n, reason: collision with root package name */
    public int f198706n;

    /* renamed from: o, reason: collision with root package name */
    public int f198707o;

    /* renamed from: p, reason: collision with root package name */
    public int f198708p;

    /* renamed from: q, reason: collision with root package name */
    public int f198709q;

    /* renamed from: r, reason: collision with root package name */
    public int f198710r;

    /* renamed from: s, reason: collision with root package name */
    public int f198711s;

    /* renamed from: t, reason: collision with root package name */
    public n f198712t;

    /* renamed from: u, reason: collision with root package name */
    public int f198713u;

    /* renamed from: v, reason: collision with root package name */
    public int f198714v;

    /* renamed from: w, reason: collision with root package name */
    public int f198715w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f198716x;

    /* renamed from: y, reason: collision with root package name */
    public int f198717y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f198718z;

    public LabelsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198703h = -2;
        this.f198704i = -2;
        this.f198705m = 17;
        this.f198716x = false;
        this.f198717y = 1;
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.f198699d = context;
        c(context, attributeSet);
        h();
    }

    public final int a(float f16) {
        return (int) TypedValue.applyDimension(1, f16, getResources().getDisplayMetrics());
    }

    public final void b() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            ((TextView) getChildAt(i16)).setClickable((this.D == null && this.f198712t == n.NONE) ? false : true);
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.L);
            int i16 = typedArrayObtainStyledAttributes.getInt(16, 1);
            n nVar = n.NONE;
            if (i16 != 1) {
                if (i16 == 2) {
                    nVar = n.SINGLE;
                } else if (i16 == 3) {
                    nVar = n.SINGLE_IRREVOCABLY;
                } else if (i16 == 4) {
                    nVar = n.MULTI;
                }
            }
            this.f198712t = nVar;
            this.f198713u = typedArrayObtainStyledAttributes.getInteger(14, 0);
            this.f198714v = typedArrayObtainStyledAttributes.getInteger(15, 0);
            this.f198715w = typedArrayObtainStyledAttributes.getInteger(13, 0);
            this.f198718z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f198705m = typedArrayObtainStyledAttributes.getInt(2, this.f198705m);
            this.f198703h = typedArrayObtainStyledAttributes.getLayoutDimension(11, this.f198703h);
            this.f198704i = typedArrayObtainStyledAttributes.getLayoutDimension(4, this.f198704i);
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.f198700e = typedArrayObtainStyledAttributes.getColorStateList(3);
            } else {
                this.f198700e = ColorStateList.valueOf(-16777216);
            }
            this.f198701f = typedArrayObtainStyledAttributes.getDimension(10, (int) TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                this.f198709q = dimensionPixelOffset;
                this.f198708p = dimensionPixelOffset;
                this.f198707o = dimensionPixelOffset;
                this.f198706n = dimensionPixelOffset;
            } else {
                this.f198706n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, a(10.0f));
                this.f198707o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, a(5.0f));
                this.f198708p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, a(10.0f));
                this.f198709q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, a(5.0f));
            }
            this.f198711s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, a(5.0f));
            this.f198710r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(18, a(5.0f));
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                if (resourceId != 0) {
                    this.f198702g = getResources().getDrawable(resourceId);
                } else {
                    this.f198702g = new ColorDrawable(typedArrayObtainStyledAttributes.getColor(1, 0));
                }
            } else {
                this.f198702g = getResources().getDrawable(R.drawable.f38149qy);
            }
            this.f198716x = typedArrayObtainStyledAttributes.getBoolean(17, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void d() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            f((TextView) getChildAt(i16), false);
        }
        this.B.clear();
    }

    public final int e(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode == 1073741824) {
            i17 = size;
        } else if (mode == Integer.MIN_VALUE) {
            i17 = Math.min(i17, size);
        }
        return View.resolveSizeAndState(Math.max(i17, getSuggestedMinimumWidth()), i16, 0);
    }

    public final void f(TextView textView, boolean z16) {
        if (textView.isSelected() != z16) {
            textView.setSelected(z16);
            ArrayList arrayList = this.B;
            if (z16) {
                arrayList.add((Integer) textView.getTag(R.id.nwq));
            } else {
                arrayList.remove((Integer) textView.getTag(R.id.nwq));
            }
        }
    }

    public void g(List list, j jVar) {
        d();
        removeAllViews();
        ArrayList arrayList = this.A;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                Object obj = list.get(i16);
                TextView textView = new TextView(this.f198699d);
                textView.setPadding(this.f198706n, this.f198707o, this.f198708p, this.f198709q);
                textView.setTextSize(0, this.f198701f);
                textView.setGravity(this.f198705m);
                textView.setTextColor(this.f198700e);
                textView.setBackgroundDrawable(this.f198702g.getConstantState().newDrawable());
                textView.setTag(R.id.nwn, obj);
                textView.setTag(R.id.nwq, Integer.valueOf(i16));
                textView.setOnClickListener(this);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                addView(textView, this.f198703h, this.f198704i);
                textView.setText(jVar.a(textView, i16, obj));
            }
            b();
        }
        if (this.f198712t == n.SINGLE_IRREVOCABLY) {
            setSelects(0);
        }
    }

    public List<Integer> getCompulsorys() {
        return this.C;
    }

    public int getLabelGravity() {
        return this.f198705m;
    }

    public ColorStateList getLabelTextColor() {
        return this.f198700e;
    }

    public float getLabelTextSize() {
        return this.f198701f;
    }

    public <T> List<T> getLabels() {
        return this.A;
    }

    public int getLineCount() {
        return this.f198717y;
    }

    public int getLineMargin() {
        return this.f198711s;
    }

    public int getMaxLines() {
        return this.f198715w;
    }

    public int getMaxSelect() {
        return this.f198713u;
    }

    public int getMinSelect() {
        return this.f198714v;
    }

    public <T> List<T> getSelectLabelDatas() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.B;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object tag = getChildAt(((Integer) arrayList2.get(i16)).intValue()).getTag(R.id.nwn);
            if (tag != null) {
                arrayList.add(tag);
            }
        }
        return arrayList;
    }

    public List<Integer> getSelectLabels() {
        return this.B;
    }

    public n getSelectType() {
        return this.f198712t;
    }

    public int getTextPaddingBottom() {
        return this.f198709q;
    }

    public int getTextPaddingLeft() {
        return this.f198706n;
    }

    public int getTextPaddingRight() {
        return this.f198708p;
    }

    public int getTextPaddingTop() {
        return this.f198707o;
    }

    public int getWordMargin() {
        return this.f198710r;
    }

    public final void h() {
        if (isInEditMode()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Label 1");
            arrayList.add("Label 2");
            arrayList.add("Label 3");
            arrayList.add("Label 4");
            arrayList.add("Label 5");
            arrayList.add("Label 6");
            arrayList.add("Label 7");
            setLabels(arrayList);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/happybubble/LabelsView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f198718z && this.f198712t != n.NONE) {
                boolean zIsSelected = textView.isSelected();
                ArrayList arrayList2 = this.B;
                n nVar = n.SINGLE_IRREVOCABLY;
                n nVar2 = n.MULTI;
                boolean z16 = true;
                if (zIsSelected) {
                    if (!((this.f198712t == nVar2 && this.C.contains((Integer) textView.getTag(R.id.nwq))) || (this.f198712t == nVar2 && arrayList2.size() <= this.f198714v)) && this.f198712t != nVar) {
                        z16 = false;
                    }
                    if (!z16) {
                        f(textView, false);
                    }
                } else {
                    n nVar3 = this.f198712t;
                    if (nVar3 == n.SINGLE || nVar3 == nVar) {
                        d();
                        f(textView, true);
                    } else if (nVar3 == nVar2 && ((i16 = this.f198713u) <= 0 || i16 > arrayList2.size())) {
                        f(textView, true);
                    }
                }
            }
            k kVar = this.D;
            if (kVar != null) {
                Object tag = textView.getTag(R.id.nwn);
                int iIntValue = ((Integer) textView.getTag(R.id.nwq)).intValue();
                e eVar = (e) kVar;
                q qVar = eVar.f279831a.f279842e;
                if (qVar != null) {
                    o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizServiceMenuButton");
                    qVar.invoke((yk) tag, Integer.valueOf(eVar.f279832b), Integer.valueOf(iIntValue));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/happybubble/LabelsView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i26 = i18 - i16;
        int childCount = getChildCount();
        int i27 = 1;
        int iMax = 0;
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt = getChildAt(i28);
            if (!this.f198716x && i26 < childAt.getMeasuredWidth() + paddingLeft + getPaddingRight()) {
                i27++;
                int i29 = this.f198715w;
                if (i29 > 0 && i27 > i29) {
                    return;
                }
                paddingLeft = getPaddingLeft();
                paddingTop = paddingTop + this.f198711s + iMax;
                iMax = 0;
            }
            childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
            paddingLeft = paddingLeft + childAt.getMeasuredWidth() + this.f198710r;
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            boolean r0 = r11.f198716x
            r1 = 0
            if (r0 == 0) goto L4c
            int r0 = r11.getChildCount()
            r2 = r1
            r3 = r2
        Lb:
            if (r1 >= r0) goto L2b
            android.view.View r4 = r11.getChildAt(r1)
            r11.measureChild(r4, r12, r13)
            int r5 = r4.getMeasuredWidth()
            int r2 = r2 + r5
            int r5 = r0 + (-1)
            if (r1 == r5) goto L20
            int r5 = r11.f198710r
            int r2 = r2 + r5
        L20:
            int r4 = r4.getMeasuredHeight()
            int r3 = java.lang.Math.max(r3, r4)
            int r1 = r1 + 1
            goto Lb
        L2b:
            int r0 = r11.getPaddingLeft()
            int r2 = r2 + r0
            int r0 = r11.getPaddingRight()
            int r2 = r2 + r0
            int r12 = r11.e(r12, r2)
            int r0 = r11.getPaddingTop()
            int r3 = r3 + r0
            int r0 = r11.getPaddingBottom()
            int r3 = r3 + r0
            int r13 = r11.e(r13, r3)
            r11.setMeasuredDimension(r12, r13)
            goto Ldc
        L4c:
            int r0 = r11.getChildCount()
            int r2 = android.view.View.MeasureSpec.getSize(r12)
            int r3 = r11.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r11.getPaddingRight()
            int r2 = r2 - r3
            r3 = 1
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
        L64:
            if (r4 >= r0) goto Lb6
            android.view.View r9 = r11.getChildAt(r4)
            r11.measureChild(r9, r12, r13)
            int r10 = r9.getMeasuredWidth()
            int r10 = r10 + r5
            if (r10 <= r2) goto L87
            int r3 = r3 + 1
            int r10 = r11.f198715w
            if (r10 <= 0) goto L7d
            if (r3 <= r10) goto L7d
            goto Lb6
        L7d:
            int r10 = r11.f198711s
            int r7 = r7 + r10
            int r7 = r7 + r6
            int r8 = java.lang.Math.max(r8, r5)
            r5 = r1
            r6 = r5
        L87:
            int r10 = r9.getMeasuredWidth()
            int r5 = r5 + r10
            int r9 = r9.getMeasuredHeight()
            int r6 = java.lang.Math.max(r6, r9)
            int r9 = r0 + (-1)
            if (r4 == r9) goto Lb3
            int r9 = r11.f198710r
            int r9 = r9 + r5
            if (r9 <= r2) goto Lb2
            int r3 = r3 + 1
            int r9 = r11.f198715w
            if (r9 <= 0) goto La6
            if (r3 <= r9) goto La6
            goto Lb6
        La6:
            int r9 = r11.f198711s
            int r7 = r7 + r9
            int r7 = r7 + r6
            int r5 = java.lang.Math.max(r8, r5)
            r6 = r1
            r8 = r5
            r5 = r6
            goto Lb3
        Lb2:
            r5 = r9
        Lb3:
            int r4 = r4 + 1
            goto L64
        Lb6:
            r11.f198717y = r3
            int r7 = r7 + r6
            int r0 = java.lang.Math.max(r8, r5)
            int r1 = r11.getPaddingLeft()
            int r0 = r0 + r1
            int r1 = r11.getPaddingRight()
            int r0 = r0 + r1
            int r12 = r11.e(r12, r0)
            int r0 = r11.getPaddingTop()
            int r7 = r7 + r0
            int r0 = r11.getPaddingBottom()
            int r7 = r7 + r0
            int r13 = r11.e(r13, r7)
            r11.setMeasuredDimension(r12, r13)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.happybubble.LabelsView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("key_super_state"));
        ColorStateList colorStateList = (ColorStateList) bundle.getParcelable("key_text_color_state");
        if (colorStateList != null) {
            setLabelTextColor(colorStateList);
        }
        setLabelTextSize(bundle.getFloat("key_text_size_state", this.f198701f));
        this.f198703h = bundle.getInt("key_label_width_state", this.f198703h);
        this.f198704i = bundle.getInt("key_label_height_state", this.f198704i);
        setLabelGravity(bundle.getInt("key_label_gravity_state", this.f198705m));
        int[] intArray = bundle.getIntArray("key_padding_state");
        if (intArray != null && intArray.length == 4) {
            int i16 = intArray[0];
            int i17 = intArray[1];
            int i18 = intArray[2];
            int i19 = intArray[3];
            if (this.f198706n != i16 || this.f198707o != i17 || this.f198708p != i18 || this.f198709q != i19) {
                this.f198706n = i16;
                this.f198707o = i17;
                this.f198708p = i18;
                this.f198709q = i19;
                int childCount = getChildCount();
                for (int i26 = 0; i26 < childCount; i26++) {
                    ((TextView) getChildAt(i26)).setPadding(i16, i17, i18, i19);
                }
            }
        }
        setWordMargin(bundle.getInt("key_word_margin_state", this.f198710r));
        setLineMargin(bundle.getInt("key_line_margin_state", this.f198711s));
        int i27 = bundle.getInt("key_select_type_state", this.f198712t.f296099d);
        n nVar = n.NONE;
        if (i27 != 1) {
            if (i27 == 2) {
                nVar = n.SINGLE;
            } else if (i27 == 3) {
                nVar = n.SINGLE_IRREVOCABLY;
            } else if (i27 == 4) {
                nVar = n.MULTI;
            }
        }
        setSelectType(nVar);
        setMaxSelect(bundle.getInt("key_max_select_state", this.f198713u));
        setMinSelect(bundle.getInt("key_min_select_state", this.f198714v));
        setMaxLines(bundle.getInt("key_max_lines_state", this.f198715w));
        setIndicator(bundle.getBoolean("key_indicator_state", this.f198718z));
        setSingleLine(bundle.getBoolean("key_single_line_state", this.f198716x));
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("key_select_compulsory_state");
        if (integerArrayList != null && !integerArrayList.isEmpty()) {
            setCompulsorys(integerArrayList);
        }
        ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("key_select_labels_state");
        if (integerArrayList2 == null || integerArrayList2.isEmpty()) {
            return;
        }
        int size = integerArrayList2.size();
        int[] iArr = new int[size];
        for (int i28 = 0; i28 < size; i28++) {
            iArr[i28] = integerArrayList2.get(i28).intValue();
        }
        setSelects(iArr);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_super_state", super.onSaveInstanceState());
        ColorStateList colorStateList = this.f198700e;
        if (colorStateList != null) {
            bundle.putParcelable("key_text_color_state", colorStateList);
        }
        bundle.putFloat("key_text_size_state", this.f198701f);
        bundle.putInt("key_label_width_state", this.f198703h);
        bundle.putInt("key_label_height_state", this.f198704i);
        bundle.putInt("key_label_gravity_state", this.f198705m);
        bundle.putIntArray("key_padding_state", new int[]{this.f198706n, this.f198707o, this.f198708p, this.f198709q});
        bundle.putInt("key_word_margin_state", this.f198710r);
        bundle.putInt("key_line_margin_state", this.f198711s);
        bundle.putInt("key_select_type_state", this.f198712t.f296099d);
        bundle.putInt("key_max_select_state", this.f198713u);
        bundle.putInt("key_min_select_state", this.f198714v);
        bundle.putInt("key_max_lines_state", this.f198715w);
        bundle.putBoolean("key_indicator_state", this.f198718z);
        ArrayList<Integer> arrayList = this.B;
        if (!arrayList.isEmpty()) {
            bundle.putIntegerArrayList("key_select_labels_state", arrayList);
        }
        ArrayList<Integer> arrayList2 = this.C;
        if (!arrayList2.isEmpty()) {
            bundle.putIntegerArrayList("key_select_compulsory_state", arrayList2);
        }
        bundle.putBoolean("key_single_line_state", this.f198716x);
        return bundle;
    }

    public void setCompulsorys(List<Integer> list) {
        if (this.f198712t != n.MULTI || list == null) {
            return;
        }
        ArrayList arrayList = this.C;
        arrayList.clear();
        arrayList.addAll(list);
        d();
        setSelects(list);
    }

    public void setIndicator(boolean z16) {
        this.f198718z = z16;
    }

    public void setLabelBackgroundColor(int i16) {
        setLabelBackgroundDrawable(new ColorDrawable(i16));
    }

    public void setLabelBackgroundDrawable(Drawable drawable) {
        this.f198702g = drawable;
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            ((TextView) getChildAt(i16)).setBackgroundDrawable(this.f198702g.getConstantState().newDrawable());
        }
    }

    public void setLabelBackgroundResource(int i16) {
        setLabelBackgroundDrawable(getResources().getDrawable(i16));
    }

    public void setLabelGravity(int i16) {
        if (this.f198705m != i16) {
            this.f198705m = i16;
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                ((TextView) getChildAt(i17)).setGravity(i16);
            }
        }
    }

    public void setLabelTextColor(int i16) {
        setLabelTextColor(ColorStateList.valueOf(i16));
    }

    public void setLabelTextSize(float f16) {
        if (this.f198701f != f16) {
            this.f198701f = f16;
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                ((TextView) getChildAt(i16)).setTextSize(0, f16);
            }
        }
    }

    public void setLabels(List<String> list) {
        g(list, new i(this));
    }

    public void setLineMargin(int i16) {
        if (this.f198711s != i16) {
            this.f198711s = i16;
            requestLayout();
        }
    }

    public void setMaxLines(int i16) {
        if (this.f198715w != i16) {
            this.f198715w = i16;
            requestLayout();
        }
    }

    public void setMaxSelect(int i16) {
        if (this.f198713u != i16) {
            this.f198713u = i16;
            if (this.f198712t == n.MULTI) {
                d();
            }
        }
    }

    public void setMinSelect(int i16) {
        this.f198714v = i16;
    }

    public void setOnLabelClickListener(k kVar) {
        this.D = kVar;
        b();
    }

    public void setOnLabelSelectChangeListener(l lVar) {
    }

    public void setOnSelectChangeIntercept(m mVar) {
    }

    public void setSelectType(n nVar) {
        if (this.f198712t != nVar) {
            this.f198712t = nVar;
            d();
            if (this.f198712t == n.SINGLE_IRREVOCABLY) {
                setSelects(0);
            }
            if (this.f198712t != n.MULTI) {
                this.C.clear();
            }
            b();
        }
    }

    public void setSelects(List<Integer> list) {
        if (list != null) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i16 = 0; i16 < size; i16++) {
                iArr[i16] = list.get(i16).intValue();
            }
            setSelects(iArr);
        }
    }

    public void setSingleLine(boolean z16) {
        if (this.f198716x != z16) {
            this.f198716x = z16;
            requestLayout();
        }
    }

    public void setWordMargin(int i16) {
        if (this.f198710r != i16) {
            this.f198710r = i16;
            requestLayout();
        }
    }

    public void setLabelTextColor(ColorStateList colorStateList) {
        this.f198700e = colorStateList;
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            ((TextView) getChildAt(i16)).setTextColor(this.f198700e);
        }
    }

    public void setSelects(int... iArr) {
        if (this.f198712t != n.NONE) {
            ArrayList arrayList = new ArrayList();
            int childCount = getChildCount();
            n nVar = this.f198712t;
            int i16 = (nVar == n.SINGLE || nVar == n.SINGLE_IRREVOCABLY) ? 1 : this.f198713u;
            for (int i17 : iArr) {
                if (i17 < childCount) {
                    TextView textView = (TextView) getChildAt(i17);
                    if (!arrayList.contains(textView)) {
                        f(textView, true);
                        arrayList.add(textView);
                    }
                    if (i16 > 0 && arrayList.size() == i16) {
                        break;
                    }
                }
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                TextView textView2 = (TextView) getChildAt(i18);
                if (!arrayList.contains(textView2)) {
                    f(textView2, false);
                }
            }
        }
    }

    public void setCompulsorys(int... iArr) {
        if (this.f198712t != n.MULTI || iArr == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i16 : iArr) {
            arrayList.add(Integer.valueOf(i16));
        }
        setCompulsorys(arrayList);
    }

    public LabelsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198703h = -2;
        this.f198704i = -2;
        this.f198705m = 17;
        this.f198716x = false;
        this.f198717y = 1;
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.f198699d = context;
        c(context, attributeSet);
        h();
    }
}
