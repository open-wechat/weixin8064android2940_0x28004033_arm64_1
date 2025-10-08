package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class LaunchAABeforeUI extends AppCompatActivity {

    /* renamed from: e, reason: collision with root package name */
    public Dialog f68294e;

    /* renamed from: f, reason: collision with root package name */
    public String f68295f;

    /* renamed from: g, reason: collision with root package name */
    public String f68296g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f68297h = new d2(this);

    public static void F6(LaunchAABeforeUI launchAABeforeUI, boolean z16) {
        launchAABeforeUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("cancel", z16);
        launchAABeforeUI.setResult(-1, intent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return com.tencent.mm.sdk.platformtools.a3.f181964e;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        oj.m0(this, getResources().getColor(R.color.a9e));
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1809, this.f68297h);
        this.f68295f = getIntent().getStringExtra("pfOrderNo");
        this.f68296g = getIntent().getStringExtra("appid");
        this.f68294e = tw4.e1.N(this, null, 3, R.style.f49779i6, getString(R.string.ggc), true, true, new e2(this));
        jz0.p pVar = new jz0.p(this.f68295f, this.f68296g);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(pVar);
        setResult(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1809, this.f68297h);
        super.onDestroy();
    }
}
