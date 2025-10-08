package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TempSecureEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f163059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f163060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TempSecureEditText f163061g;

    public c7(TeenModePrivatePwdUI teenModePrivatePwdUI, boolean z16, int i16, TempSecureEditText tempSecureEditText) {
        this.f163058d = teenModePrivatePwdUI;
        this.f163059e = z16;
        this.f163060f = i16;
        this.f163061g = tempSecureEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$setEditFocusListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163058d;
        View view2 = teenModePrivatePwdUI.f163008r;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        boolean zIsShown = view2.isShown();
        boolean z16 = this.f163059e;
        if (!zIsShown && !z16) {
            teenModePrivatePwdUI.showTenpayKB();
            MyKeyboardWindow myKeyboardWindow = teenModePrivatePwdUI.f163007q;
            if (myKeyboardWindow == null) {
                kotlin.jvm.internal.o.o("mKeyboard");
                throw null;
            }
            myKeyboardWindow.setXMode(this.f163060f);
        } else if (z16) {
            teenModePrivatePwdUI.hideTenpayKB();
            Object systemService = teenModePrivatePwdUI.getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(this.f163061g, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$setEditFocusListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
