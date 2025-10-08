package com.tencent.mm.recovery.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.recoveryv2.RecoveryCrash$Record;
import com.tencent.mm.sdk.platformtools.a3;
import hr4.u;

/* loaded from: classes11.dex */
public class RecoveryUI extends AppCompatActivity {

    /* renamed from: o */
    public static final /* synthetic */ int f181727o = 0;

    /* renamed from: e */
    public View f181728e;

    /* renamed from: f */
    public TextView f181729f;

    /* renamed from: g */
    public TextView f181730g;

    /* renamed from: h */
    public TextView f181731h;

    /* renamed from: i */
    public Button f181732i;

    /* renamed from: m */
    public ProgressBar f181733m;

    /* renamed from: n */
    public RecoveryCrash$Record f181734n;

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e == null ? super.getResources() : a3.f181964e;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r27) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.recovery.ui.RecoveryUI.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u.b("MicroMsg.recovery.ui", "activity onDestroy, id = " + this, new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        u.b("MicroMsg.recovery.ui", "activity onNewIntent, id = " + this, new Object[0]);
    }
}
