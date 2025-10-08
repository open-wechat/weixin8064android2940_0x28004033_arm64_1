package com.tencent.mm.ui.transmit;

import android.os.Bundle;
import android.widget.TextView;
import b45.p4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class SelectNoSupportUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f197652e = "friend";

    /* renamed from: f, reason: collision with root package name */
    public TextView f197653f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f197654g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.ig8));
        this.f197653f = (TextView) findViewById(R.id.kcs);
        this.f197654g = (TextView) findViewById(R.id.kcr);
        this.f197653f.setText(getString(R.string.ige));
        if (!x8.K0(this.f197652e)) {
            String str = this.f197652e;
            str.getClass();
            if (str.equals("friend")) {
                this.f197654g.setText(getString(R.string.igf));
            } else if (str.equals("sns")) {
                this.f197654g.setText(getString(R.string.igg));
            }
        }
        setBackBtn(new p4(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.SelectNoSupportUI", "onCreate!", null);
        this.f197652e = getIntent().getStringExtra("sharePictureTo");
        m2.j("MicroMsg.SelectNoSupportUI", "initData done!", null);
        initView();
        m2.j("MicroMsg.SelectNoSupportUI", "initView done!", null);
    }
}
