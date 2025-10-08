package com.tencent.mm.ui.base;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.BaseActivity;
import com.tencent.mm.ui.gk;
import tw4.h0;
import ue.h;
import ue.n;
import vn.w0;

/* loaded from: classes8.dex */
public class BaseLuggageActivity extends BaseActivity implements n {
    public final Object A = new byte[0];
    public volatile LayoutInflater B = null;

    public final boolean K6(String str) {
        String strM = w0.m();
        String str2 = Build.DEVICE;
        if (str == null ? false : x8.D0(strM.toLowerCase(), str.toLowerCase())) {
            return true;
        }
        return (str2 == null || str == null) ? false : x8.D0(str2.toLowerCase(), str.toLowerCase());
    }

    @Override // com.tencent.mm.ui.BaseActivity
    public int getLayoutId() {
        return R.layout.eo;
    }

    @Override // android.app.Activity
    public LayoutInflater getLayoutInflater() {
        if (this.B == null) {
            synchronized (this.A) {
                if (this.B == null) {
                    this.B = h0.f367647d.c0(this);
                }
            }
        }
        return this.B;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.B == null) {
            synchronized (this.A) {
                if (this.B == null) {
                    this.B = h0.f367647d.c0(this);
                }
            }
        }
        return this.B;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        h.a(this).g(i16, i17, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        h.a(this).h(i16, strArr, iArr);
    }

    public void setNavigationbarColor(int i16) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (K6("y83a") || K6("y83") || K6("v1732a") || K6("v1732t")) {
                return;
            }
            getWindow().setNavigationBarColor(i16);
            boolean zG = gk.g(i16);
            View decorView = getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(zG ? systemUiVisibility & (-17) : systemUiVisibility | 16);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i16) {
        try {
            super.setRequestedOrientation(i16);
        } catch (Throwable th6) {
            m2.n("MicroMsg.BaseLuggageActivity", th6, "AndroidOSafety.safety uncaught", new Object[0]);
        }
    }
}
