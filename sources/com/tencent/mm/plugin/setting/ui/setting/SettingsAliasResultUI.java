package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class SettingsAliasResultUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f150916e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f150917f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f150918g;

    /* renamed from: h, reason: collision with root package name */
    public Button f150919h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f150920i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45458cl5;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.gyb);
        this.f150917f = (TextView) findViewById(R.id.cut);
        this.f150918g = (TextView) findViewById(R.id.s_);
        this.f150919h = (Button) findViewById(R.id.mnu);
        setBackBtn(new f7(this));
        this.f150918g.setText(this.f150916e);
        if (this.f150920i) {
            this.f150919h.setVisibility(8);
            this.f150917f.setText(getString(R.string.gyh));
        } else {
            this.f150919h.setVisibility(0);
            this.f150917f.setText(getString(R.string.gyg));
        }
        this.f150919h.setOnClickListener(new g7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150916e = (String) rg0.j1.u().d().l(42, null);
        this.f150920i = Boolean.valueOf(getIntent().getBooleanExtra("has_pwd", true)).booleanValue();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
