package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class z1 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f68679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f68680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f68681f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f68682g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f68683h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BaseAAPresenterActivity f68684i;

    public z1(BaseAAPresenterActivity baseAAPresenterActivity, boolean z16, boolean z17, EditText editText, View view, int i16) {
        this.f68684i = baseAAPresenterActivity;
        this.f68679d = z16;
        this.f68680e = z17;
        this.f68681f = editText;
        this.f68682g = view;
        this.f68683h = i16;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        boolean zIsFocused = view.isFocused();
        BaseAAPresenterActivity baseAAPresenterActivity = this.f68684i;
        if (zIsFocused && !this.f68679d) {
            ((InputMethodManager) baseAAPresenterActivity.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new x1(this, view), 300L);
            return;
        }
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        View view2 = this.f68682g;
        if (view2 instanceof EditHintPasswdView) {
            com.tencent.mm.wallet_core.ui.r1.r0(view2, ((WalletBaseUI) baseAAPresenterActivity).mKeyboard);
        }
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new y1(this), 200L);
    }
}
