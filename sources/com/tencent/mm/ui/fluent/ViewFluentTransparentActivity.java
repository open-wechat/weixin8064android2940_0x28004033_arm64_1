package com.tencent.mm.ui.fluent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import d15.v;
import d15.x;
import d15.y;
import d15.z;
import di5.l;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/fluent/ViewFluentTransparentActivity;", "Landroid/app/Activity;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes8.dex */
public abstract class ViewFluentTransparentActivity extends HellActivity {

    /* renamed from: d */
    public boolean f195512d;

    /* renamed from: e */
    public WeakReference f195513e;

    /* renamed from: f */
    public final l f195514f = new y(this);

    /* renamed from: g */
    public final z f195515g = new z(this);

    public abstract boolean B6(Activity activity);

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WeakReference weakReference = this.f195513e;
        v vVar = weakReference != null ? (v) weakReference.get() : null;
        StringBuilder sb6 = new StringBuilder("onBackPressed isNeedFinishWhenResume: ");
        sb6.append(this.f195512d);
        sb6.append(" isCompleted: ");
        sb6.append(vVar != null ? Boolean.valueOf(vVar.f207554e) : null);
        m2.j("ViewFluentTransparentActivity", sb6.toString(), null);
        if (this.f195512d) {
            return;
        }
        boolean z16 = false;
        if (vVar != null && !vVar.f207554e) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j("ViewFluentTransparentActivity", "[onConfigurationChanged] orientation=" + newConfig.orientation, null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(1024);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        super.onCreate(bundle);
        Window window2 = getWindow();
        o.f(window2, "getWindow(...)");
        x.f(window2);
        m2.j("ViewFluentTransparentActivity", "onCreate hashCode: " + hashCode(), null);
        Context context = a3.f181960a;
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.f195515g);
        }
        this.f195513e = new WeakReference(v.f207547g.b(this));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("ViewFluentTransparentActivity", "onDestroy hashCode: " + hashCode(), null);
        Context context = a3.f181960a;
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.f195515g);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j("ViewFluentTransparentActivity", "[onNewIntent]", null);
        this.f195512d = false;
        if (intent != null) {
            getIntent().putExtras(intent);
        }
        v vVarB = v.f207547g.b(this);
        this.f195513e = new WeakReference(vVarB);
        if (vVarB == null) {
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        m2.j("ViewFluentTransparentActivity", "[onWindowFocusChanged] hasFocus=" + z16 + " isNeedFinishWhenResume=" + this.f195512d, null);
        if (z16 && this.f195512d) {
            finish();
        } else {
            if (z16) {
                return;
            }
            this.f195512d = true;
        }
    }
}
