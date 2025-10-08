package y45;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;

/* loaded from: classes10.dex */
public abstract class r implements f05.b {

    /* renamed from: d */
    public boolean f429916d;

    public void a() {
    }

    public void b() {
    }

    public long c() {
        return 1L;
    }

    public boolean d() {
        return this instanceof va3.i;
    }

    public boolean e() {
        return this instanceof cd2.r;
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public abstract void i();

    public abstract void j(float f16);

    public void k(q qVar) {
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
    public void onResume() {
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
