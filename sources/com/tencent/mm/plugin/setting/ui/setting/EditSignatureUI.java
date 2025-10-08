package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public class EditSignatureUI extends MMActivity {

    /* renamed from: e */
    public MMEditText f150769e;

    /* renamed from: f */
    public TextView f150770f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a56;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iy7);
        this.f150769e = (MMEditText) findViewById(R.id.cgi);
        this.f150770f = (TextView) findViewById(R.id.po1);
        String str = (String) rg0.j1.u().d().l(12291, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        MMEditText mMEditText = this.f150769e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = this.f150769e.getTextSize();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
        MMEditText mMEditText2 = this.f150769e;
        mMEditText2.setSelection(mMEditText2.getText().length());
        this.f150770f.setText("" + (com.tencent.mm.ui.tools.q3.b(60, this.f150769e.getEditableText().toString()) / 2));
        a45.f fVarB = a45.f.b(this.f150769e);
        fVarB.f1004f = 0;
        fVarB.f1003e = 60;
        fVarB.d(null);
        this.f150769e.addTextChangedListener(new k2(this, str));
        setBackBtn(new l2(this));
        addTextOptionMenu(0, getString(R.string.y6), new o2(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }
}
