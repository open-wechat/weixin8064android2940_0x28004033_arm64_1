package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;

/* loaded from: classes6.dex */
public class KeyboardLinearLayout extends OnLayoutChangedLinearLayout {

    /* renamed from: e */
    public String f185228e;

    /* renamed from: f */
    public boolean f185229f;

    /* renamed from: g */
    public boolean f185230g;

    /* renamed from: h */
    public int f185231h;

    /* renamed from: i */
    public u7 f185232i;

    public KeyboardLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185228e = "MicroMsg.KeyboardLinearLayout";
        this.f185229f = false;
        this.f185231h = 0;
        this.f185230g = false;
        this.f185228e += getId();
    }

    public void d(int i16) {
        if (this.f185229f) {
            int i17 = this.f185231h;
            if (i17 < i16) {
                i17 = i16;
            }
            this.f185231h = i17;
        } else {
            this.f185229f = true;
            this.f185231h = i16;
            com.tencent.mm.sdk.platformtools.m2.j(this.f185228e, "init height:%d", Integer.valueOf(i16));
            u7 u7Var = this.f185232i;
            if (u7Var != null) {
                u7Var.a(-1);
            }
        }
        if (this.f185229f && !this.f185230g && this.f185231h - i16 > 100) {
            this.f185230g = true;
            e(-3);
            com.tencent.mm.sdk.platformtools.m2.s(this.f185228e, "show keyboard!! mHeight: " + this.f185231h + " b: " + i16, null);
        }
        if (this.f185229f && this.f185230g && this.f185231h - i16 <= 100) {
            this.f185230g = false;
            e(-2);
            com.tencent.mm.sdk.platformtools.m2.s(this.f185228e, "hide keyboard!! mHeight: " + this.f185231h + " b: " + i16, null);
        }
    }

    public void e(int i16) {
        u7 u7Var = this.f185232i;
        if (u7Var != null) {
            u7Var.a(i16);
        }
    }

    @Override // com.tencent.mm.ui.base.OnLayoutChangedLinearLayout, com.tencent.mm.ui.widget.DrawnCallBackLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        d(i19);
    }

    public void setOnkbdStateCopyListener(t7 t7Var) {
    }

    public void setOnkbdStateListener(u7 u7Var) {
        this.f185232i = u7Var;
    }

    public KeyboardLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185228e = "MicroMsg.KeyboardLinearLayout";
        this.f185229f = false;
    }
}
