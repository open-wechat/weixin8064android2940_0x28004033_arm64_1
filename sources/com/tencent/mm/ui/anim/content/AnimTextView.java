package com.tencent.mm.ui.anim.content;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import iw4.a;
import iw4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\u001d\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/ui/anim/content/AnimTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "g", "Ljava/lang/String;", "getTText", "()Ljava/lang/String;", "setTText", "(Ljava/lang/String;)V", "tText", "", "h", "I", "getTTextColor", "()I", "setTTextColor", "(I)V", "tTextColor", "i", "getTPaddingLeft", "setTPaddingLeft", "tPaddingLeft", "m", "getTPaddingRight", "setTPaddingRight", "tPaddingRight", "n", "getTBackgroundRes", "setTBackgroundRes", "tBackgroundRes", "", "o", "Z", "getTBackgroundShow", "()Z", "setTBackgroundShow", "(Z)V", "tBackgroundShow", "", "p", "J", "getTDuration", "()J", "setTDuration", "(J)V", "tDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AnimTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String tText;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int tTextColor;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int tPaddingLeft;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int tPaddingRight;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int tBackgroundRes;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean tBackgroundShow;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public long tDuration;

    /* renamed from: q, reason: collision with root package name */
    public boolean f185585q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.tText = "";
        this.tBackgroundRes = -1;
    }

    public final void f(boolean z16) {
        if (o.b(getText().toString(), this.tText)) {
            return;
        }
        int width = getWidth();
        setText(this.tText);
        setTextColor(this.tTextColor);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        Drawable background = getBackground();
        int alpha = background != null ? background.getAlpha() : 0;
        int i16 = this.tPaddingLeft;
        int i17 = this.tPaddingRight;
        int i18 = this.tBackgroundShow ? 255 : 0;
        setPadding(i16, getPaddingTop(), i17, getPaddingBottom());
        getLayoutParams().width = -2;
        setBackgroundResource(this.tBackgroundRes);
        Drawable background2 = getBackground();
        if (background2 != null) {
            background2.setAlpha(i18);
        }
        if (!z16) {
            setLayoutParams(getLayoutParams());
            return;
        }
        measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = getMeasuredWidth();
        this.f185585q = true;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(this.tDuration);
        viewPropertyAnimatorAnimate.setUpdateListener(new a(width, measuredWidth, this, paddingLeft, i16, paddingRight, i17, alpha, i18));
        viewPropertyAnimatorAnimate.setListener(new b(this));
        viewPropertyAnimatorAnimate.start();
    }

    public final int getTBackgroundRes() {
        return this.tBackgroundRes;
    }

    public final boolean getTBackgroundShow() {
        return this.tBackgroundShow;
    }

    public final long getTDuration() {
        return this.tDuration;
    }

    public final int getTPaddingLeft() {
        return this.tPaddingLeft;
    }

    public final int getTPaddingRight() {
        return this.tPaddingRight;
    }

    public final String getTText() {
        return this.tText;
    }

    public final int getTTextColor() {
        return this.tTextColor;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f185585q) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f185585q) {
            return true;
        }
        return super.performClick();
    }

    public final void setTBackgroundRes(int i16) {
        this.tBackgroundRes = i16;
    }

    public final void setTBackgroundShow(boolean z16) {
        this.tBackgroundShow = z16;
    }

    public final void setTDuration(long j16) {
        this.tDuration = j16;
    }

    public final void setTPaddingLeft(int i16) {
        this.tPaddingLeft = i16;
    }

    public final void setTPaddingRight(int i16) {
        this.tPaddingRight = i16;
    }

    public final void setTText(String str) {
        o.g(str, "<set-?>");
        this.tText = str;
    }

    public final void setTTextColor(int i16) {
        this.tTextColor = i16;
    }
}
