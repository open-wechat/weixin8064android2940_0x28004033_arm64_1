package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class u1 implements f05.b {

    /* renamed from: d */
    public final /* synthetic */ y1 f164368d;

    public u1(y1 y1Var) {
        this.f164368d = y1Var;
    }

    @Override // v55.i0
    public String getTag() {
        return "MultipleTextStatusCardDialog";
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
        StringBuilder sb6 = new StringBuilder("onPause: ");
        y1 y1Var = this.f164368d;
        s44.n0 n0VarB = y1Var.b();
        sb6.append(n0VarB != null ? Integer.valueOf(n0VarB.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", sb6.toString(), null);
        s44.n0 n0VarB2 = y1Var.b();
        if (n0VarB2 != null) {
            ((e3) n0VarB2).f();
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
        StringBuilder sb6 = new StringBuilder("onResume: ");
        y1 y1Var = this.f164368d;
        s44.n0 n0VarB = y1Var.b();
        sb6.append(n0VarB != null ? Integer.valueOf(n0VarB.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", sb6.toString(), null);
        s44.n0 n0VarB2 = y1Var.b();
        if (n0VarB2 != null) {
            ((e3) n0VarB2).b();
        }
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
