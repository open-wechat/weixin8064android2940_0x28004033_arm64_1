package com.tencent.mm.plugin.voip.widget;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;

/* loaded from: classes.dex */
public class InviteRemindDialog extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public String f167050f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f167051g = 0;

    /* renamed from: h, reason: collision with root package name */
    public TextView f167052h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f167053i;

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.c1o);
        this.f167052h = (TextView) findViewById(R.id.jlm);
        this.f167053i = (TextView) findViewById(R.id.jli);
        this.f167050f = getIntent().getStringExtra("InviteRemindDialog_User");
        int intExtra = getIntent().getIntExtra("InviteRemindDialog_Type", 0);
        this.f167051g = intExtra;
        if (intExtra == 0) {
            this.f167052h.setText(getString(R.string.kd8));
            this.f167053i.setText(getString(R.string.f49212kc1));
        } else if (intExtra == 1) {
            this.f167052h.setText(getString(R.string.kdn));
            this.f167053i.setText(getString(R.string.kdk));
        }
        findViewById(R.id.mm_alert_ok_btn).setOnClickListener(new c(this));
        findViewById(R.id.mm_alert_cancel_btn).setOnClickListener(new d(this));
    }
}
