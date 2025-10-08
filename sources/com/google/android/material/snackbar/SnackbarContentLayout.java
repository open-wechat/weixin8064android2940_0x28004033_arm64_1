package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;
import l9.a;

/* loaded from: classes12.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f26163d;

    /* renamed from: e, reason: collision with root package name */
    public Button f26164e;

    /* renamed from: f, reason: collision with root package name */
    public final int f26165f;

    /* renamed from: g, reason: collision with root package name */
    public final int f26166g;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f296769s);
        this.f26165f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f26166g = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(int i16, int i17, int i18) {
        boolean z16;
        if (i16 != getOrientation()) {
            setOrientation(i16);
            z16 = true;
        } else {
            z16 = false;
        }
        if (this.f26163d.getPaddingTop() == i17 && this.f26163d.getPaddingBottom() == i18) {
            return z16;
        }
        TextView textView = this.f26163d;
        WeakHashMap weakHashMap = o1.f235921a;
        if (y0.g(textView)) {
            y0.k(textView, y0.f(textView), i17, y0.e(textView), i18);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i17, textView.getPaddingRight(), i18);
        return true;
    }

    public Button getActionView() {
        return this.f26164e;
    }

    public TextView getMessageView() {
        return this.f26163d;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f26163d = (TextView) findViewById(R.id.n1b);
        this.f26164e = (Button) findViewById(R.id.n1a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r8, int r9) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.f26165f
            if (r0 <= 0) goto L16
            int r1 = r7.getMeasuredWidth()
            if (r1 <= r0) goto L16
            r8 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r8)
            super.onMeasure(r8, r9)
        L16:
            android.content.res.Resources r0 = r7.getResources()
            r1 = 2131166746(0x7f07061a, float:1.7947746E38)
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131166745(0x7f070619, float:1.7947744E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f26163d
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L3c
            r2 = r4
            goto L3d
        L3c:
            r2 = r3
        L3d:
            if (r2 == 0) goto L54
            int r5 = r7.f26166g
            if (r5 <= 0) goto L54
            android.widget.Button r6 = r7.f26164e
            int r6 = r6.getMeasuredWidth()
            if (r6 <= r5) goto L54
            int r1 = r0 - r1
            boolean r0 = r7.a(r4, r0, r1)
            if (r0 == 0) goto L5f
            goto L5e
        L54:
            if (r2 == 0) goto L57
            goto L58
        L57:
            r0 = r1
        L58:
            boolean r0 = r7.a(r3, r0, r0)
            if (r0 == 0) goto L5f
        L5e:
            r3 = r4
        L5f:
            if (r3 == 0) goto L64
            super.onMeasure(r8, r9)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }
}
