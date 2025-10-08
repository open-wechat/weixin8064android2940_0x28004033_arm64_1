package com.tencent.mm.plugin.appbrand.keylogger;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;

/* loaded from: classes3.dex */
public abstract class KeyStepBaseActivity extends HellActivity {

    /* renamed from: d */
    public TextView f79253d;

    public abstract int getLayoutId();

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.c2);
        LayoutInflater.from(this).inflate(getLayoutId(), (FrameLayout) findViewById(R.id.cgi));
        this.f79253d = (TextView) findViewById(R.id.hc);
        findViewById(R.id.actionbar_up_indicator_btn).setOnClickListener(new q(this));
    }
}
