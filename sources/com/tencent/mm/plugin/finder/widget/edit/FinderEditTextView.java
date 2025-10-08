package com.tencent.mm.plugin.finder.widget.edit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0017\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000f\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/widget/edit/FinderEditTextView;", "Landroid/widget/FrameLayout;", "", "maxLines", "Loh5/f0;", "setTextMaxLines", "gravity", "setTextGravity", "type", "setTextInputType", "", "visible", "setTextCursorVisible", "resId", "setTextCursorDrawable", "", "hint", "setTextHint", "getText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderEditTextView extends FrameLayout {

    /* renamed from: d */
    public final String f128751d;

    /* renamed from: e */
    public MMEditText f128752e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f128751d = "Finder.FinderEditTextView";
        a();
    }

    public final void a() {
        this.f128752e = new MMEditText(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        View view = this.f128752e;
        if (view == null) {
            o.o("editText");
            throw null;
        }
        addView(view, layoutParams);
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setBackground(null);
        } else {
            o.o("editText");
            throw null;
        }
    }

    public final String getText() {
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            return mMEditText.getText().toString();
        }
        o.o("editText");
        throw null;
    }

    public final void setTextCursorDrawable(int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            MMEditText mMEditText = this.f128752e;
            if (mMEditText != null) {
                declaredField.set(mMEditText, Integer.valueOf(i16));
            } else {
                o.o("editText");
                throw null;
            }
        } catch (Exception e16) {
            m2.e(this.f128751d, "set cursor drawable error %s", e16.getMessage());
        }
    }

    public final void setTextCursorVisible(boolean z16) {
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setCursorVisible(z16);
        } else {
            o.o("editText");
            throw null;
        }
    }

    public final void setTextGravity(int i16) {
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setGravity(i16);
        } else {
            o.o("editText");
            throw null;
        }
    }

    public final void setTextHint(String hint) {
        o.g(hint, "hint");
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setHint(hint);
        } else {
            o.o("editText");
            throw null;
        }
    }

    public final void setTextInputType(int i16) {
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setInputType(i16);
        } else {
            o.o("editText");
            throw null;
        }
    }

    public final void setTextMaxLines(int i16) {
        MMEditText mMEditText = this.f128752e;
        if (mMEditText != null) {
            mMEditText.setMaxLines(i16);
        } else {
            o.o("editText");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderEditTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f128751d = "Finder.FinderEditTextView";
        a();
    }
}
