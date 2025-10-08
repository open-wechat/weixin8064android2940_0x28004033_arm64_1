package com.tencent.mm.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class ClearCacheUI extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f185035f = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        tw4.e1.B(this, getIntent().getStringExtra("key_message"), getString(R.string.f46892b95), getString(R.string.f46891b94), getString(R.string.f46889b92), false, new f2(this, getIntent().getLongExtra("key_mask", 0L)), new g2(this));
    }
}
