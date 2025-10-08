package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.nj;

/* loaded from: classes14.dex */
public class CustomTimePicker extends TimePicker {

    /* renamed from: d, reason: collision with root package name */
    public NumberPicker f198807d;

    /* renamed from: e, reason: collision with root package name */
    public NumberPicker f198808e;

    /* renamed from: f, reason: collision with root package name */
    public final int f198809f;

    /* renamed from: g, reason: collision with root package name */
    public final int f198810g;

    /* renamed from: h, reason: collision with root package name */
    public final int f198811h;

    /* renamed from: i, reason: collision with root package name */
    public final int f198812i;

    public CustomTimePicker(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        super(new ContextThemeWrapper(context, R.style.f50280ve), attributeSet);
        this.f198809f = -1;
        this.f198810g = -1;
        this.f198811h = -1;
        this.f198812i = -1;
        a();
    }

    public final void a() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        setIs24HourView(Boolean.TRUE);
        this.f198807d = b("mHourSpinner");
        this.f198808e = b("mMinuteSpinner");
        p0.d(this.f198807d);
        p0.d(this.f198808e);
        Drawable drawable = getResources().getDrawable(R.drawable.auc);
        p0.c(this.f198807d, drawable);
        p0.c(this.f198808e, drawable);
        NumberPicker numberPicker = this.f198807d;
        if (numberPicker != null) {
            numberPicker.setOnValueChangedListener(new e(this));
        }
        NumberPicker numberPicker2 = this.f198808e;
        if (numberPicker2 != null) {
            numberPicker2.setOnValueChangedListener(new f(this));
        }
        p0.e(this.f198807d);
        p0.e(this.f198808e);
    }

    public final NumberPicker b(String str) {
        try {
            Object objA = new nj(this, "mDelegate", null).a();
            if (objA != null) {
                return (NumberPicker) new nj(objA, str, null).a();
            }
            return null;
        } catch (IllegalAccessException e16) {
            kk.d("CustomTimePicker", e16, "super_getNumberPickerApi21 IllegalAccessException", new Object[0]);
            return null;
        } catch (NoSuchFieldException e17) {
            kk.d("CustomTimePicker", e17, "super_getNumberPickerApi21 NoSuchFieldException", new Object[0]);
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        p0.a(this.f198807d);
        p0.a(this.f198808e);
    }

    public CustomTimePicker(Context context, AttributeSet attributeSet, int i16) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        super(context, attributeSet, i16);
        this.f198809f = -1;
        this.f198810g = -1;
        this.f198811h = -1;
        this.f198812i = -1;
        a();
    }
}
