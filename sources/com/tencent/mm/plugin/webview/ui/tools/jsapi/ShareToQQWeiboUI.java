package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class ShareToQQWeiboUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f174842e = null;

    /* renamed from: f, reason: collision with root package name */
    public EditText f174843f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f174844g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44821a54;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f48901j44);
        this.f174843f = (EditText) findViewById(R.id.cgi);
        this.f174844g = (TextView) findViewById(R.id.f43872po1);
        String stringExtra = getIntent().getStringExtra("content");
        String stringExtra2 = getIntent().getStringExtra("shortUrl");
        EditText editText = this.f174843f;
        editText.addTextChangedListener(new y45.h1(editText, this.f174844g, CdnLogic.kAppTypeNewLife));
        if (stringExtra.contains(stringExtra2)) {
            this.f174843f.setText(stringExtra.trim());
        } else {
            this.f174843f.setText(stringExtra + " " + stringExtra2);
        }
        setBackBtn(new d9(this));
        addTextOptionMenu(0, getString(R.string.f46530yg), new f9(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(26, this);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(26, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToQQWeiboUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() != 26) {
            return;
        }
        ProgressDialog progressDialog = this.f174842e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f174842e = null;
        }
        if (i16 != 0 || i17 != 0) {
            setResult(1, new Intent().putExtra("err_code", i17));
            co.a.makeText(this, getString(R.string.j3u, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        } else {
            hideVKB();
            setResult(-1);
            finish();
        }
    }
}
