package com.tencent.mm.plugin.appbrand.ui.wxa_container;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.d8;
import com.tencent.mm.plugin.appbrand.widget.input.w4;
import com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.y9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import t0.d;
import tw4.b1;
import yc1.e;
import yc1.f;
import ym5.a;

/* loaded from: classes8.dex */
public abstract class AppBrandContainerFragmentActivity extends MMSecDataFragmentActivity implements w4, b1 {

    /* renamed from: p */
    public static final String[] f85089p;

    /* renamed from: i */
    public View f85090i;

    /* renamed from: n */
    public ArrayList f85092n;

    /* renamed from: m */
    public boolean f85091m = true;

    /* renamed from: o */
    public final d f85093o = new d(0);

    static {
        y9.R(a3.f181960a);
        f85089p = new String[]{"connectivity", "accessibility", "autofill", "sensor"};
    }

    public static void U6(Activity activity, int i16) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || activity.getWindow() == null || Build.VERSION.SDK_INT < 26 || y9.q()) {
            return;
        }
        activity.getWindow().setNavigationBarColor(i16);
        boolean zG = gk.g(i16);
        View decorView = activity.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(zG ? systemUiVisibility & (-17) : systemUiVisibility | 16);
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity
    /* renamed from: S6 */
    public boolean getF143230h() {
        return false;
    }

    public final boolean T6(View view) {
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        if (view == null || (inputMethodManager = (InputMethodManager) getSystemService("input_method")) == null || (windowToken = view.getWindowToken()) == null) {
            return false;
        }
        try {
            return inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.AppBrand.AppBrandContainerFragmentActivity", "hide VKB(View) exception %s", e16);
            return false;
        }
    }

    @Override // tw4.b1
    public void addDialog(Dialog dialog) {
        if (dialog == null) {
            return;
        }
        if (isFinishing() || isDestroyed()) {
            dialog.dismiss();
            return;
        }
        if (this.f85092n == null) {
            this.f85092n = new ArrayList();
        }
        this.f85092n.add(dialog);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.w4
    public Activity getHostActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (getApplicationContext() != null) {
            if (a.b(f85089p, str)) {
                return getApplicationContext().getSystemService(str);
            }
            if ("uimode".equals(str) && Build.VERSION.SDK_INT >= 30) {
                Context applicationContext = getApplicationContext();
                if (Objects.equals(getAttributionTag(), applicationContext.getAttributionTag())) {
                    return applicationContext.getSystemService(str);
                }
            }
        }
        return super.getSystemService(str);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public final void hideVKB() {
        hideVKBHavingResult();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.w4
    public final boolean hideVKBHavingResult() {
        View currentFocus = getCurrentFocus();
        return currentFocus == null ? T6(this.f85090i) : T6(currentFocus);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public final boolean initNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public final boolean isSupportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28 && getWindow() != null) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        e eVar = new e(this);
        this.f85090i = eVar;
        setContentView(eVar);
        this.f85090i.setId(R.id.w_);
    }

    public void onCreateBeforeSetContentView() {
        je.a.b(this, 10);
        je.a.b(this, 1);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f85092n;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Dialog dialog = (Dialog) it.next();
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
            this.f85092n.clear();
            this.f85092n = null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void onPostDestroyed() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPostDestroyed();
        this.f85093o.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        Iterator it = this.f85093o.iterator();
        while (it.hasNext()) {
            d8 d8Var = (d8) ((f) it.next());
            d8Var.getClass();
            if (z16) {
                boolean z17 = AppBrandUI.X;
                AppBrandUI appBrandUI = d8Var.f84435a;
                appBrandUI.c7();
                appBrandUI.E.postDelayed(appBrandUI.F, 500L);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.f85091m) {
            onCreateBeforeSetContentView();
            this.f85091m = false;
        }
        super.setContentView(view, layoutParams);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public final void showVKB() {
        y9.M0(this);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public final void hideVKB(View view) {
        T6(view);
    }
}
