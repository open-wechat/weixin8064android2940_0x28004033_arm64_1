package com.tencent.mm.plugin.lite.keyboard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.RepeatKeyTouchImageButton;
import com.tencent.mm.plugin.appbrand.widget.input.numberpad.BaseNumberKeyboardView;
import ee1.b;
import f03.l0;
import f03.m0;
import f03.n0;

/* loaded from: classes12.dex */
public final class LiteAppNumberKeyboardView extends BaseNumberKeyboardView {

    /* renamed from: x, reason: collision with root package name */
    public int f135236x;

    /* renamed from: y, reason: collision with root package name */
    public final SparseIntArray f135237y;

    /* renamed from: z, reason: collision with root package name */
    public InputConnection f135238z;

    public LiteAppNumberKeyboardView(Context context) {
        super(context);
        this.f135236x = 0;
        this.f135237y = new l0(this);
        d();
    }

    public static boolean c(LiteAppNumberKeyboardView liteAppNumberKeyboardView) {
        if (liteAppNumberKeyboardView.f135238z == null) {
            return false;
        }
        if (!TextUtils.isEmpty(r0.getTextBeforeCursor(1, 0))) {
            liteAppNumberKeyboardView.f135238z.deleteSurroundingText(1, 0);
        } else {
            liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(0, 67));
            liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(1, 67));
        }
        return true;
    }

    public final void d() {
        m0 m0Var = new m0(this);
        int i16 = 0;
        while (true) {
            SparseIntArray sparseIntArray = this.f135237y;
            if (i16 >= sparseIntArray.size()) {
                findViewById(R.id.tenpay_keyboard_x).setOnClickListener(m0Var);
                ((RepeatKeyTouchImageButton) findViewById(R.id.tenpay_keyboard_d)).setRepeatKeyTouchListener(new n0(this));
                return;
            } else {
                findViewById(sparseIntArray.valueAt(i16)).setOnClickListener(m0Var);
                i16++;
            }
        }
    }

    public void e(b bVar) {
        if (bVar == null) {
            this.f135238z = null;
        } else {
            this.f135238z = bVar.a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.numberpad.BaseNumberKeyboardView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setInputEditText(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.numberpad.BaseNumberKeyboardView
    public void setXMode(int i16) {
        super.setXMode(i16);
        this.f135236x = i16;
    }

    public LiteAppNumberKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135236x = 0;
        this.f135237y = new l0(this);
        d();
    }
}
