package com.tencent.mm.ui.base;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import hh0.a;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.o1;
import tw4.p1;
import tw4.q1;

/* loaded from: classes7.dex */
public class MMAutoSwitchEditTextView extends LinearLayout {

    /* renamed from: d */
    public final int f185714d;

    /* renamed from: e */
    public final int f185715e;

    /* renamed from: f */
    public final int f185716f;

    /* renamed from: g */
    public final String f185717g;

    /* renamed from: h */
    public final Context f185718h;

    /* renamed from: i */
    public final ArrayList f185719i;

    /* renamed from: m */
    public final q1 f185720m;

    /* renamed from: n */
    public final int f185721n;

    public MMAutoSwitchEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185719i = new ArrayList();
        this.f185720m = new q1(this, null);
        this.f185721n = 100;
        this.f185718h = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261571a);
        int integer = typedArrayObtainStyledAttributes.getInteger(0, 3);
        this.f185714d = integer;
        this.f185715e = typedArrayObtainStyledAttributes.getInteger(3, 4);
        this.f185716f = typedArrayObtainStyledAttributes.getInteger(2, 2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId != 0) {
            this.f185717g = context.getString(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (context instanceof Activity) {
            this.f185721n = ((((Activity) context).getWindowManager().getDefaultDisplay().getWidth() - 80) - ((integer - 1) * 20)) / integer;
        }
        setPadding(is4.a.b(context, 20), 0, is4.a.b(context, 20), 0);
        for (int i16 = 0; i16 < this.f185714d; i16++) {
            MMAutoSwitchEditText mMAutoSwitchEditText = (MMAutoSwitchEditText) View.inflate(this.f185718h, R.layout.iy, null);
            mMAutoSwitchEditText.setInputType(this.f185716f);
            String str = this.f185717g;
            if (str != null && str.length() > 0) {
                mMAutoSwitchEditText.setKeyListener(DigitsKeyListener.getInstance(str));
            }
            mMAutoSwitchEditText.setIndex(i16);
            mMAutoSwitchEditText.setMaxInputCount(this.f185715e);
            q1 q1Var = this.f185720m;
            mMAutoSwitchEditText.setOnExceedMaxLimitCount(q1Var);
            mMAutoSwitchEditText.setOnDelAllContent(q1Var);
            mMAutoSwitchEditText.setOnTextInputChanged(q1Var);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f185721n, -2);
            if (i16 > 0) {
                layoutParams.leftMargin = 20;
            } else {
                layoutParams.leftMargin = 0;
            }
            layoutParams.weight = 1.0f;
            mMAutoSwitchEditText.setLayoutParams(layoutParams);
            this.f185719i.add(mMAutoSwitchEditText);
            addView(mMAutoSwitchEditText);
        }
    }

    public String getText() {
        Iterator it = this.f185719i.iterator();
        String str = "";
        while (it.hasNext()) {
            MMAutoSwitchEditText mMAutoSwitchEditText = (MMAutoSwitchEditText) it.next();
            if (!x8.K0(mMAutoSwitchEditText.getText().toString().trim())) {
                str = str + mMAutoSwitchEditText.getText().toString().trim();
            }
        }
        return str;
    }

    public void setOnInputFinished(o1 o1Var) {
    }

    public void setOnTextChanged(p1 p1Var) {
    }
}
