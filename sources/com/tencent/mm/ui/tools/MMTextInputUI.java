package com.tencent.mm.ui.tools;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.chromium.net.NetError;

/* loaded from: classes10.dex */
public class MMTextInputUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f196854n = 0;

    /* renamed from: e, reason: collision with root package name */
    public EditText f196855e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f196856f;

    /* renamed from: g, reason: collision with root package name */
    public int f196857g;

    /* renamed from: h, reason: collision with root package name */
    public int f196858h;

    /* renamed from: i, reason: collision with root package name */
    public int f196859i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f196860m;

    public final void K6() {
        if (getIntent().getBooleanExtra("key_show_confirm", false)) {
            tw4.e1.t(getContext(), getString(R.string.hqi), "", new r5(this), null);
            return;
        }
        hideVKB();
        setResult(0);
        finish();
    }

    public void L6(CharSequence charSequence) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bl9;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f196855e = (EditText) findViewById(R.id.o4a);
        this.f196856f = (TextView) findViewById(R.id.nhh);
        EditText editText = this.f196855e;
        String stringExtra = getIntent().getStringExtra("key_hint");
        if (stringExtra == null) {
            stringExtra = "";
        }
        editText.setHint(stringExtra);
        EditText editText2 = this.f196855e;
        String stringExtra2 = getIntent().getStringExtra("key_value");
        editText2.append(stringExtra2 != null ? stringExtra2 : "");
        int intExtra = getIntent().getIntExtra("key_max_count", -1) << 1;
        this.f196857g = intExtra;
        this.f196859i = 0;
        this.f196858h = Math.max(intExtra + NetError.ERR_SOCKS_CONNECTION_FAILED, (intExtra * 9) / 10);
        this.f196860m = getIntent().getBooleanExtra("key_nullable", false);
        setBackBtn(new s5(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new t5(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(this.f196860m);
        if (!this.f196860m || this.f196857g > 0) {
            this.f196855e.addTextChangedListener(new u5(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (4 != i16) {
            return super.onKeyDown(i16, keyEvent);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMTextInputUI", "on back key down", null);
        K6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
