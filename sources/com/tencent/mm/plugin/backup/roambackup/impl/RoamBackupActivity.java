package com.tencent.mm.plugin.backup.roambackup.impl;

import ah1.c;
import ah1.g0;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import rd5.t0;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/impl/RoamBackupActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "ah1/g0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RoamBackupActivity extends MMFlutterViewActivity {

    /* renamed from: w, reason: collision with root package name */
    public static WeakReference f87208w;

    /* renamed from: v, reason: collision with root package name */
    public final String f87209v = "MM.Mig.RoamBackupActivity";

    static {
        new g0(null);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j(this.f87209v, "RoamBackupActivity onCreate", null);
        f87208w = new WeakReference(this);
        Looper.getMainLooper().isCurrentThread();
        m2.j("MM.RoamBackup.GlobalHolder", "[onActivityCreate] preCount=" + c.f3320b + " instance=" + this, null);
        c.f3320b = c.f3320b + 1;
        if (c.f3321c) {
            getWindow().addFlags(128);
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f87208w = null;
        super.onDestroy();
        m2.j(this.f87209v, "RoamBackupActivity onDestroy", null);
        final c cVar = c.f3319a;
        Looper.getMainLooper().isCurrentThread();
        m2.j("MM.RoamBackup.GlobalHolder", "[onActivityDestroy] preCount=" + c.f3320b + ", instance=" + this, null);
        c.f3320b = c.f3320b + (-1);
        if (c.f3320b == 0) {
            ((t0) t0.f344539d).j(new Runnable() { // from class: ah1.b
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (cVar) {
                        if (c.f3320b != 0) {
                            m2.j("MM.RoamBackup.GlobalHolder", "tryDetachFlutter failed for activityCount=" + c.f3320b, null);
                        } else {
                            com.tencent.mm.plugin.backup.roambackup.o1 o1Var = (com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class));
                            o1Var.getClass();
                            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new com.tencent.mm.plugin.backup.roambackup.x0(o1Var, null), 3, null);
                        }
                    }
                }
            }, 10000L);
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j(this.f87209v, "RoamBackupActivity onResume", null);
    }
}
