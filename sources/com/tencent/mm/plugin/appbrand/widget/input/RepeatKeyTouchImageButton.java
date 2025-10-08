package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;

/* loaded from: classes12.dex */
public class RepeatKeyTouchImageButton extends AppCompatImageButton implements x5 {

    /* renamed from: f */
    public final y5 f86014f;

    /* renamed from: g */
    public a5 f86015g;

    public RepeatKeyTouchImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86014f = new y5(this);
        this.f86015g = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.x5
    public void a() {
        a5 a5Var = this.f86015g;
        if (a5Var != null) {
            a5Var.a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.x5
    public void b() {
        a5 a5Var = this.f86015g;
        if (a5Var != null) {
            a5Var.b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f86014f.a(this, motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        a5 a5Var = this.f86015g;
        if (a5Var == null) {
            return false;
        }
        a5Var.a();
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }

    public void setRepeatKeyTouchListener(a5 a5Var) {
        setClickable(a5Var != null);
        this.f86015g = a5Var;
    }

    public RepeatKeyTouchImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86014f = new y5(this);
        this.f86015g = null;
    }
}
