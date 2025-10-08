package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import d55.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import t05.c;
import wk5.n0;
import y45.k0;
import y45.l0;
import y45.m0;
import z05.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 B\u001d\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001f\u0010!J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0018\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/ui/widget/MMClearEditText;", "Lcom/tencent/mm/ui/widget/MMEditText;", "Landroid/view/View$OnFocusChangeListener;", "l", "Loh5/f0;", "setOnFocusChangeListener", "Landroid/view/View$OnTouchListener;", "getDefaultOnTouchListener", "", "G", "Z", "getMEnableRestoreState", "()Z", "setMEnableRestoreState", "(Z)V", "mEnableRestoreState", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "H", "Landroid/graphics/drawable/Drawable;", "getImgX", "()Landroid/graphics/drawable/Drawable;", "setImgX", "(Landroid/graphics/drawable/Drawable;)V", "imgX", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMClearEditText extends MMEditText {
    public static final /* synthetic */ int K = 0;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean mEnableRestoreState;

    /* renamed from: H, reason: from kotlin metadata */
    public Drawable imgX;
    public View.OnFocusChangeListener I;

    /* renamed from: J, reason: collision with root package name */
    public final View.OnTouchListener f197910J;

    public MMClearEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.imgX = lk.d(getContext(), R.attr.f_);
        this.f197910J = new m0(this);
        s();
    }

    private final void s() {
        if (this.imgX == null) {
            this.imgX = lk.d(getContext(), R.attr.f_);
        }
        Drawable drawable = this.imgX;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.imgX.getIntrinsicHeight());
        m2.j("MicroMsg.MMClearEditText", "imgX width %d height %d", Integer.valueOf(this.imgX.getIntrinsicWidth()), Integer.valueOf(this.imgX.getIntrinsicHeight()));
        t();
        setHeight(this.imgX.getIntrinsicHeight() + (getResources().getDimensionPixelSize(R.dimen.f36709ib) * 5));
        setOnTouchListener(this.f197910J);
        addTextChangedListener(new k0(this));
        super.setOnFocusChangeListener(new l0(this));
        c.f360109a.a(this, 1);
    }

    /* renamed from: getDefaultOnTouchListener, reason: from getter */
    public final View.OnTouchListener getF197910J() {
        return this.f197910J;
    }

    public final Drawable getImgX() {
        return this.imgX;
    }

    public final boolean getMEnableRestoreState() {
        return this.mEnableRestoreState;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public g getRealEditText() {
        return this;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof TextView.SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        if (!this.mEnableRestoreState) {
            parcelable = View.BaseSavedState.EMPTY_STATE;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.tencent.mm.ui.widget.MMEditText
    public void q(String srcString) {
        o.g(srcString, "srcString");
        int selectionStart = getSelectionStart();
        setText(d.a(getContext(), srcString));
        int length = getText().length() - srcString.length();
        if (length <= 0) {
            setSelection(selectionStart);
            return;
        }
        int i16 = selectionStart + length;
        if (i16 <= getText().length()) {
            setSelection(i16);
        }
    }

    public final void setImgX(Drawable drawable) {
        this.imgX = drawable;
    }

    public final void setMEnableRestoreState(boolean z16) {
        this.mEnableRestoreState = z16;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.view.View, d55.g
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.I = onFocusChangeListener;
    }

    public final void t() {
        if (n0.K(getText().toString()) || !isFocused()) {
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], null, getCompoundDrawables()[3]);
        } else {
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.imgX, getCompoundDrawables()[3]);
        }
    }

    public MMClearEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.imgX = lk.d(getContext(), R.attr.f_);
        this.f197910J = new m0(this);
        s();
    }
}
