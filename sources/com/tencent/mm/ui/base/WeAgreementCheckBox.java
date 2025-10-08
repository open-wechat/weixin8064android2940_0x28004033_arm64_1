package com.tencent.mm.ui.base;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import hl.f1;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import tw4.t9;
import tw4.u9;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0002\u0014B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/ui/base/WeAgreementCheckBox;", "Landroid/widget/FrameLayout;", "Ltw4/t9;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setAgreementCheckBoxListener", "Lhl/f1;", "d", "Loh5/g;", "getBinding", "()Lhl/f1;", "binding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tw4/u9", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class WeAgreementCheckBox extends FrameLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final int f186135o = a.b(a3.f181960a, 36);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g binding;

    /* renamed from: e, reason: collision with root package name */
    public t9 f186137e;

    /* renamed from: f, reason: collision with root package name */
    public int f186138f;

    /* renamed from: g, reason: collision with root package name */
    public String f186139g;

    /* renamed from: h, reason: collision with root package name */
    public String f186140h;

    /* renamed from: i, reason: collision with root package name */
    public u9 f186141i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f186142m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f186143n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeAgreementCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f1 getBinding() {
        return (f1) ((n) this.binding).getValue();
    }

    public final boolean b() {
        return getBinding().a().isChecked();
    }

    public final boolean c(TextView textView, MotionEvent motionEvent) {
        SpannableString spannableStringValueOf = SpannableString.valueOf(textView.getText());
        float x16 = motionEvent.getX() - textView.getLeft();
        float paddingLeft = (x16 - textView.getPaddingLeft()) + textView.getScrollX();
        float y16 = ((motionEvent.getY() - textView.getTop()) - textView.getPaddingTop()) + textView.getScrollY();
        Layout layout = textView.getLayout();
        if (layout == null) {
            return false;
        }
        int lineForVertical = layout.getLineForVertical((int) y16);
        if (paddingLeft > layout.getLineRight(lineForVertical) || paddingLeft < layout.getLineLeft(lineForVertical)) {
            return false;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, paddingLeft);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringValueOf.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        o.d(clickableSpanArr);
        return !(clickableSpanArr.length == 0);
    }

    public final void d() {
        int color = b() ? this.f186138f : getContext().getColor(R.color.ahk);
        if (getBinding().b().getCurrentTextColor() != color) {
            getBinding().b().setTextColor(color);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (!z16) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        o.f(getBinding().b(), "getTvText(...)");
        return !c(r1, motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        Layout layout = getBinding().b().getLayout();
        if (layout == null || layout.getLineCount() <= 1) {
            return;
        }
        getBinding().a().setY(((layout.getLineTop(0) + layout.getLineBottom(0)) / 2.0f) - (getBinding().a().getHeight() / 2));
    }

    public final void setAgreementCheckBoxListener(t9 listener) {
        o.g(listener, "listener");
        this.f186137e = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public WeAgreementCheckBox(android.content.Context r13, android.util.AttributeSet r14, int r15) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.WeAgreementCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
