package com.tencent.mm.plugin.lite.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppFragment;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/ui/WxaLiteAppTestFragmentUI;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WxaLiteAppTestFragmentUI extends AppCompatActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.f45262bq2);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager != null ? supportFragmentManager.beginTransaction() : null;
        WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x("wxalite57af7e6c7eea13b5e789762aecade923", null);
        if (wxaLiteAppInfoX != null) {
            com.tencent.liteapp.ui.k kVar = new com.tencent.liteapp.ui.k(WxaLiteAppFragment.class);
            kVar.f27717f = wxaLiteAppInfoX;
            kVar.f27716e = "wxalite57af7e6c7eea13b5e789762aecade923";
            WxaLiteAppFragment wxaLiteAppFragment = (WxaLiteAppFragment) kVar.a();
            if (i2VarBeginTransaction != null) {
                i2VarBeginTransaction.h(R.id.gd9, wxaLiteAppFragment, null, 1);
            }
            if (i2VarBeginTransaction != null) {
                i2VarBeginTransaction.d();
            }
        }
        View viewTa = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ta(this, false, false, null);
        ((ViewGroup) findViewById(R.id.p1c)).addView(viewTa, new ViewGroup.LayoutParams(-1, -1));
        Bundle bundle2 = new Bundle();
        qx2.e.d(bundle2, "appId", "wxalite2ceddca8b296458a527661862c5664b2");
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ke(viewTa, bundle2, false, false, null, null);
    }
}
