package com.tencent.mm.plugin.backup.roambackup.ui.device;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionDeniedUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tt.x;
import z41.y;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/device/UsbAccessoryReceiveUI;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class UsbAccessoryReceiveUI extends AppCompatActivity {
    public final void F6(Intent intent) {
        if (!j1.a()) {
            m2.j("MicroMsg.UsbAccessoryReceiveUI", "handleJump not accHhasReady", null);
            Intent intent2 = new Intent(this, (Class<?>) LauncherUI.class);
            intent2.putExtra("Intro_Switch", true);
            intent2.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/device/UsbAccessoryReceiveUI", "process", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            a.f(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/UsbAccessoryReceiveUI", "process", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            return;
        }
        if (!((o1) ((x) n0.c(x.class))).ya()) {
            Intent intent3 = new Intent(this, (Class<?>) PermissionDeniedUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/device/UsbAccessoryReceiveUI", "process", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            a.f(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/UsbAccessoryReceiveUI", "process", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            return;
        }
        MmAoaManager.f87130a.d(this, intent);
        Object systemService = getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ComponentName componentName = ((ActivityManager) systemService).getRunningTasks(1).get(0).topActivity;
        Object[] objArr = new Object[2];
        objArr[0] = componentName != null ? componentName.getClassName() : null;
        objArr[1] = UsbAccessoryReceiveUI.class;
        m2.j("MicroMsg.UsbAccessoryReceiveUI", "%s vs %s", objArr);
        m2.j("MicroMsg.UsbAccessoryReceiveUI", "not support AOA", null);
        u0 u0Var = t0.f344539d;
        qh1.o oVar = new qh1.o(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(oVar, 200L, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().getDecorView().setSystemUiVisibility(y.CTRL_INDEX);
        Intent intent = getIntent();
        o.f(intent, "getIntent(...)");
        F6(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            F6(intent);
        }
    }
}
