package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.f3;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import s3.a2;
import s3.z1;

/* loaded from: classes12.dex */
public class AppCompatActivity extends FragmentActivity implements n, z1 {

    /* renamed from: d */
    public static final /* synthetic */ int f4925d = 0;
    private o mDelegate;
    private Resources mResources;
    private int mThemeId = 0;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0 g0Var = (g0) getDelegate();
        g0Var.p();
        ((ViewGroup) g0Var.f4979y.findViewById(R.id.content)).addView(view, layoutParams);
        g0Var.f4964g.onContentChanged();
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        b supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        b supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.u(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public View findViewById(int i16) {
        g0 g0Var = (g0) getDelegate();
        g0Var.p();
        return g0Var.f4963f.findViewById(i16);
    }

    public o getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = new g0(this, getWindow(), this);
        }
        return this.mDelegate;
    }

    public c getDrawerToggleDelegate() {
        g0 g0Var = (g0) getDelegate();
        g0Var.getClass();
        return new v(g0Var);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        g0 g0Var = (g0) getDelegate();
        if (g0Var.f4968n == null) {
            g0Var.s();
            b bVar = g0Var.f4967m;
            g0Var.f4968n = new k0.j(bVar != null ? bVar.m() : g0Var.f4962e);
        }
        return g0Var.f4968n;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i16 = f3.f5444a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public b getSupportActionBar() {
        g0 g0Var = (g0) getDelegate();
        g0Var.s();
        return g0Var.f4967m;
    }

    @Override // s3.z1
    public Intent getSupportParentActivityIntent() {
        return s3.b0.a(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().d();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g0 g0Var = (g0) getDelegate();
        if (g0Var.D && g0Var.f4978x) {
            g0Var.s();
            b bVar = g0Var.f4967m;
            if (bVar != null) {
                bVar.r(configuration);
            }
        }
        androidx.appcompat.widget.h0 h0VarF = androidx.appcompat.widget.h0.f();
        Context context = g0Var.f4962e;
        synchronized (h0VarF) {
            t0.f fVar = (t0.f) h0VarF.f5458c.get(context);
            if (fVar != null) {
                fVar.clear();
            }
        }
        g0Var.a();
        if (this.mResources != null) {
            this.mResources.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        o delegate = getDelegate();
        g0 g0Var = (g0) delegate;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(g0Var.f4962e);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(g0Var);
        } else {
            boolean z16 = layoutInflaterFrom.getFactory2() instanceof g0;
        }
        delegate.e(bundle);
        if (delegate.a() && this.mThemeId != 0) {
            onApplyThemeResource(getTheme(), this.mThemeId, false);
        }
        super.onCreate(bundle);
    }

    public void onCreateSupportNavigateUpTaskStack(a2 a2Var) {
        a2Var.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = s3.b0.a(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            Context context = a2Var.f351549e;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(context.getPackageManager());
            }
            ArrayList arrayList = a2Var.f351548d;
            int size = arrayList.size();
            try {
                for (Intent intentB = s3.b0.b(context, component); intentB != null; intentB = s3.b0.b(context, intentB.getComponent())) {
                    arrayList.add(size, intentB);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e16) {
                throw new IllegalArgumentException(e16);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        BroadcastReceiver broadcastReceiver;
        super.onDestroy();
        g0 g0Var = (g0) getDelegate();
        if (g0Var.R) {
            g0Var.f4963f.getDecorView().removeCallbacks(g0Var.T);
        }
        g0Var.M = true;
        b bVar = g0Var.f4967m;
        if (bVar != null) {
            bVar.s();
        }
        b0 b0Var = g0Var.Q;
        if (b0Var == null || (broadcastReceiver = b0Var.f4932c) == null) {
            return;
        }
        b0Var.f4934e.f4962e.unregisterReceiver(broadcastReceiver);
        b0Var.f4932c = null;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        Window window;
        if ((Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i16, MenuItem menuItem) {
        if (super.onMenuItemSelected(i16, menuItem)) {
            return true;
        }
        b supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.k() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i16, Menu menu) {
        return super.onMenuOpened(i16, menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i16, Menu menu) {
        super.onPanelClosed(i16, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((g0) getDelegate()).p();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        g0 g0Var = (g0) getDelegate();
        g0Var.s();
        b bVar = g0Var.f4967m;
        if (bVar != null) {
            bVar.J(true);
        }
    }

    public void onPrepareSupportNavigateUpTaskStack(a2 a2Var) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int i16 = ((g0) getDelegate()).N;
        if (i16 != -100) {
            bundle.putInt("appcompat:local_night_mode", i16);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((g0) getDelegate()).a();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        BroadcastReceiver broadcastReceiver;
        super.onStop();
        g0 g0Var = (g0) getDelegate();
        g0Var.s();
        b bVar = g0Var.f4967m;
        if (bVar != null) {
            bVar.J(false);
        }
        b0 b0Var = g0Var.Q;
        if (b0Var == null || (broadcastReceiver = b0Var.f4932c) == null) {
            return;
        }
        b0Var.f4934e.f4962e.unregisterReceiver(broadcastReceiver);
        b0Var.f4932c = null;
    }

    @Override // androidx.appcompat.app.n
    public void onSupportActionModeFinished(k0.b bVar) {
    }

    @Override // androidx.appcompat.app.n
    public void onSupportActionModeStarted(k0.b bVar) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        a2 a2Var = new a2(this);
        onCreateSupportNavigateUpTaskStack(a2Var);
        onPrepareSupportNavigateUpTaskStack(a2Var);
        ArrayList arrayList = a2Var.f351548d;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        Object obj = u3.j.f369215a;
        u3.b.a(a2Var.f351549e, intentArr, null);
        try {
            int i16 = s3.h.f351581c;
            s3.a.a(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i16) {
        super.onTitleChanged(charSequence, i16);
        getDelegate().h(charSequence);
    }

    @Override // androidx.appcompat.app.n
    public k0.b onWindowStartingSupportActionMode(k0.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        b supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.v()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i16) {
        getDelegate().g(i16);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        g0 g0Var = (g0) getDelegate();
        Window.Callback callback = g0Var.f4964g;
        if (callback instanceof Activity) {
            g0Var.s();
            b bVar = g0Var.f4967m;
            if (bVar instanceof y0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            g0Var.f4968n = null;
            if (bVar != null) {
                bVar.s();
            }
            Window.Callback callback2 = g0Var.f4965h;
            Window window = g0Var.f4963f;
            if (toolbar != null) {
                q0 q0Var = new q0(toolbar, ((Activity) callback).getTitle(), callback2);
                g0Var.f4967m = q0Var;
                window.setCallback(q0Var.f5059c);
            } else {
                g0Var.f4967m = null;
                window.setCallback(callback2);
            }
            g0Var.d();
        }
    }

    @Deprecated
    public void setSupportProgress(int i16) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z16) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z16) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z16) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        super.setTheme(i16);
        this.mThemeId = i16;
    }

    public k0.b startSupportActionMode(k0.a aVar) {
        return getDelegate().i(aVar);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().d();
    }

    public void supportNavigateUpTo(Intent intent) {
        s3.a0.b(this, intent);
    }

    public boolean supportRequestWindowFeature(int i16) {
        return getDelegate().f(i16);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return s3.a0.c(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        g0 g0Var = (g0) getDelegate();
        g0Var.p();
        ViewGroup viewGroup = (ViewGroup) g0Var.f4979y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        g0Var.f4964g.onContentChanged();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0 g0Var = (g0) getDelegate();
        g0Var.p();
        ViewGroup viewGroup = (ViewGroup) g0Var.f4979y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        g0Var.f4964g.onContentChanged();
    }
}
