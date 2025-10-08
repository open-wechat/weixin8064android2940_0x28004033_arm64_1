package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.AutoCompleteTextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.f1;
import tw4.g1;
import tw4.h1;
import tw4.i1;

/* loaded from: classes.dex */
public class MMAutoCompleteTextView extends AutoCompleteTextView {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f185707e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f185708d;

    public MMAutoCompleteTextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Drawable drawable = getResources().getDrawable(R.drawable.f38680aj3);
        this.f185708d = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        a();
        setOnTouchListener(new f1(this));
        addTextChangedListener(new g1(this));
        setOnFocusChangeListener(new h1(this));
    }

    public final void a() {
        if (getText().toString().equals("") || !isFocused()) {
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], null, getCompoundDrawables()[3]);
            return;
        }
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.f185708d, getCompoundDrawables()[3]);
    }

    public void setSpilter(String str) {
        if (x8.K0(str)) {
            return;
        }
        addTextChangedListener(new i1(this, str));
    }
}
