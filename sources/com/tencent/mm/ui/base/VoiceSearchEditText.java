package com.tencent.mm.ui.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import tw4.p9;
import tw4.q9;
import tw4.r9;
import tw4.s9;

/* loaded from: classes12.dex */
public class VoiceSearchEditText extends EditText {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f186128d;

    /* renamed from: e, reason: collision with root package name */
    public final Drawable f186129e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f186130f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f186131g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f186132h;

    /* renamed from: i, reason: collision with root package name */
    public Context f186133i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f186134m;

    public VoiceSearchEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186128d = getResources().getDrawable(R.drawable.b9v);
        this.f186129e = getResources().getDrawable(R.drawable.ayf);
        this.f186131g = true;
        this.f186132h = false;
        this.f186134m = false;
        c(context);
    }

    public static void a(VoiceSearchEditText voiceSearchEditText) {
        if (voiceSearchEditText.getText().toString().equals("") && voiceSearchEditText.f186132h) {
            voiceSearchEditText.f186131g = true;
            voiceSearchEditText.setCompoundDrawables(null, voiceSearchEditText.getCompoundDrawables()[1], voiceSearchEditText.f186128d, voiceSearchEditText.getCompoundDrawables()[3]);
            return;
        }
        if (voiceSearchEditText.getText().toString().length() <= 0) {
            voiceSearchEditText.f186131g = false;
            voiceSearchEditText.setCompoundDrawables(null, voiceSearchEditText.getCompoundDrawables()[1], null, voiceSearchEditText.getCompoundDrawables()[3]);
        } else {
            voiceSearchEditText.setCompoundDrawables(null, voiceSearchEditText.getCompoundDrawables()[1], voiceSearchEditText.f186129e, voiceSearchEditText.getCompoundDrawables()[3]);
        }
    }

    public final void b() {
        this.f186131g = true;
        if (this.f186132h) {
            setCompoundDrawables(null, getCompoundDrawables()[1], this.f186128d, getCompoundDrawables()[3]);
        } else {
            if (getText().toString().length() <= 0) {
                setCompoundDrawables(null, getCompoundDrawables()[1], null, getCompoundDrawables()[3]);
                return;
            }
            setCompoundDrawables(null, getCompoundDrawables()[1], this.f186129e, getCompoundDrawables()[3]);
        }
    }

    public final void c(Context context) {
        this.f186133i = context;
        this.f186132h = false;
        Drawable drawable = this.f186128d;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Drawable drawable2 = this.f186129e;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        b();
        setOnTouchListener(new p9(this));
        addTextChangedListener(new q9(this));
        setOnFocusChangeListener(new r9(this));
        if (context instanceof Activity) {
            View currentFocus = ((Activity) context).getCurrentFocus();
            if (currentFocus == null || currentFocus != this) {
                this.f186134m = false;
            } else {
                this.f186134m = true;
            }
        }
        requestFocus();
    }

    public void setNeedIcon(boolean z16) {
    }

    public void setOnContentClearListener(s9 s9Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f186130f = onClickListener;
        this.f186132h = true;
        b();
    }

    public VoiceSearchEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186128d = getResources().getDrawable(R.drawable.b9v);
        this.f186129e = getResources().getDrawable(R.drawable.ayf);
        this.f186131g = true;
        this.f186132h = false;
        this.f186134m = false;
        c(context);
    }
}
