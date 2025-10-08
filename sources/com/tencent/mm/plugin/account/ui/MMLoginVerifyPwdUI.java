package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormInputView;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/MMLoginVerifyPwdUI;", "Lcom/tencent/mm/plugin/account/ui/MMBaseAccountActivity;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MMLoginVerifyPwdUI extends MMBaseAccountActivity {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f69170u = 0;

    /* renamed from: n, reason: collision with root package name */
    public Button f69171n;

    /* renamed from: o, reason: collision with root package name */
    public MMClearEditText f69172o;

    /* renamed from: r, reason: collision with root package name */
    public String f69175r;

    /* renamed from: s, reason: collision with root package name */
    public String f69176s;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f69173p = oh5.h.a(b9.f69433d);

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f69174q = oh5.h.a(z8.f69992d);

    /* renamed from: t, reason: collision with root package name */
    public final a9 f69177t = new a9(this);

    public static final void Q6(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        if (mMLoginVerifyPwdUI.isFinishing() || mMLoginVerifyPwdUI.getWindow() == null) {
            return;
        }
        mMLoginVerifyPwdUI.S6().f69912b = mMLoginVerifyPwdUI.f69175r;
        w5 w5VarS6 = mMLoginVerifyPwdUI.S6();
        MMClearEditText mMClearEditText = mMLoginVerifyPwdUI.f69172o;
        if (mMClearEditText == null) {
            kotlin.jvm.internal.o.o("mPwdET");
            throw null;
        }
        w5VarS6.f69913c = mMClearEditText.getText().toString();
        String str = mMLoginVerifyPwdUI.S6().f69913c;
        if (!(str == null || str.length() == 0)) {
            mMLoginVerifyPwdUI.hideVKB();
            ((yy0.c1) ((oh5.n) mMLoginVerifyPwdUI.f69173p).getValue()).a(mMLoginVerifyPwdUI, new u8(mMLoginVerifyPwdUI));
        } else {
            String str2 = mMLoginVerifyPwdUI.S6().f69912b;
            String str3 = mMLoginVerifyPwdUI.S6().f69913c;
            tw4.u7.makeText(mMLoginVerifyPwdUI, R.string.gif, 0).show();
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.MMBaseAccountActivity
    public View M6() {
        Button button = new Button(new ContextThemeWrapper(this, R.style.f49873kr), null, 0);
        button.setText(R.string.gi7);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, is4.a.f(this, R.dimen.f36546dr));
        button.setLayoutParams(layoutParams);
        button.setOnClickListener(new v8(this));
        this.f69171n = button;
        button.setEnabled(false);
        Button button2 = this.f69171n;
        if (button2 != null) {
            return button2;
        }
        kotlin.jvm.internal.o.o("nextBtn");
        throw null;
    }

    @Override // com.tencent.mm.plugin.account.ui.MMBaseAccountActivity
    public int N6() {
        return R.layout.e_k;
    }

    @Override // com.tencent.mm.plugin.account.ui.MMBaseAccountActivity
    public void O6() {
        super.O6();
        View viewFindViewById = findViewById(R.id.ip_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        EditText contentEditText = ((MMFormInputView) viewFindViewById).getContentEditText();
        kotlin.jvm.internal.o.e(contentEditText, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMClearEditText");
        MMClearEditText mMClearEditText = (MMClearEditText) contentEditText;
        this.f69172o = mMClearEditText;
        a45.f fVarB = a45.f.b(mMClearEditText);
        fVarB.f1004f = 0;
        fVarB.f1003e = 16;
        fVarB.d(null);
        MMClearEditText mMClearEditText2 = this.f69172o;
        if (mMClearEditText2 == null) {
            kotlin.jvm.internal.o.o("mPwdET");
            throw null;
        }
        mMClearEditText2.addTextChangedListener(this.f69177t);
        MMClearEditText mMClearEditText3 = this.f69172o;
        if (mMClearEditText3 == null) {
            kotlin.jvm.internal.o.o("mPwdET");
            throw null;
        }
        mMClearEditText3.setOnEditorActionListener(new w8(this));
        MMClearEditText mMClearEditText4 = this.f69172o;
        if (mMClearEditText4 == null) {
            kotlin.jvm.internal.o.o("mPwdET");
            throw null;
        }
        mMClearEditText4.setOnKeyListener(new x8(this));
        R6();
        setBackBtn(new y8(this));
    }

    public final void R6() {
        Button button = this.f69171n;
        if (button == null) {
            kotlin.jvm.internal.o.o("nextBtn");
            throw null;
        }
        if (this.f69172o != null) {
            button.setEnabled(!com.tencent.mm.sdk.platformtools.x8.K0(r2.getText().toString()));
        } else {
            kotlin.jvm.internal.o.o("mPwdET");
            throw null;
        }
    }

    public final w5 S6() {
        return (w5) ((oh5.n) this.f69174q).getValue();
    }

    @Override // com.tencent.mm.plugin.account.ui.MMBaseAccountActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69175r = getIntent().getStringExtra("binded_mobile");
        this.f69176s = getIntent().getStringExtra("extspam_ctx_string");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4) {
            return super.onKeyDown(i16, event);
        }
        hideVKB();
        finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k01.g.class);
    }
}
