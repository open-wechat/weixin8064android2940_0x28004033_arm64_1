package r54;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.plugin.textstatus.ui.a3;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class j1 implements f05.b {

    /* renamed from: d, reason: collision with root package name */
    public final String f342530d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f342531e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f342532f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f342533g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f342534h;

    public j1(String contextKey, Context context, di5.a destroyCallback) {
        kotlin.jvm.internal.o.g(contextKey, "contextKey");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(destroyCallback, "destroyCallback");
        this.f342530d = contextKey;
        this.f342531e = destroyCallback;
        WeakReference weakReference = new WeakReference(context);
        this.f342533g = weakReference;
        Context context2 = (Context) weakReference.get();
        if (context2 instanceof MMFragmentActivity) {
            U((MMFragmentActivity) context2);
        }
    }

    @Override // v55.i0
    public String getTag() {
        return this.f342530d;
    }

    @Override // d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    @Override // d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // d05.g
    public void onDestroy() {
        Context context = (Context) this.f342533g.get();
        if (context != null) {
            WeakReference weakReference = this.f342534h;
            if (weakReference != null) {
            }
            if (context instanceof MMFragmentActivity) {
                y4((MMFragmentActivity) context);
            }
        }
        this.f342531e.invoke();
    }

    @Override // d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public void onNewIntent(Intent intent) {
    }

    @Override // d05.g
    public void onPause() {
        this.f342532f = true;
        WeakReference weakReference = this.f342534h;
        if (weakReference != null) {
        }
    }

    @Override // d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
    }

    @Override // d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onResume() throws JSONException {
        i1 i1Var;
        WeakReference weakReference = this.f342534h;
        if (weakReference == null || (i1Var = (i1) weakReference.get()) == null) {
            return;
        }
        a3 a3Var = (a3) i1Var;
        if (!this.f342532f) {
            return;
        }
        a3Var.f163769a.H();
    }

    @Override // d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onStart() {
    }

    @Override // d05.g
    public void onStop() {
    }
}
