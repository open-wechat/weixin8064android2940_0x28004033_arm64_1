package com.tencent.mm.plugin.backup.migration;

import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.app.g2;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.h70;
import kotlin.Metadata;
import sg1.i0;
import sg1.m;
import sg1.v1;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/migration/MigrationActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "Lsg1/m;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MigrationActivity extends MMFlutterViewActivity implements m {

    /* renamed from: v, reason: collision with root package name */
    public final String f87127v = "MM.Mig.MigrationActivity";

    /* renamed from: w, reason: collision with root package name */
    public boolean f87128w;

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i0 i0Var = i0.f355834a;
        boolean zF = i0Var.f();
        String str = this.f87127v;
        if (!zF) {
            m2.e(str, "Migration is not initialized", null);
            finish();
            return;
        }
        ((ur.a) ((g2) n0.c(g2.class))).da();
        i0Var.i(this);
        h70 h70VarD = i0Var.d();
        if (v1.b(h70VarD)) {
            m2.j(str, "Keep screen on, status=" + h70VarD, null);
            this.f87128w = true;
            getWindow().addFlags(128);
        }
        Looper.getMainLooper().isCurrentThread();
        m2.j("MM.Mig.MigrationGlobalHolder", "[onActivityCreate] preCount=" + i0.f355836c + " instance=" + this, null);
        i0.f355836c = i0.f355836c + 1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i0 i0Var = i0.f355834a;
        i0Var.k(this);
        ((ur.a) ((g2) n0.c(g2.class))).aa();
        Looper.getMainLooper().isCurrentThread();
        m2.j("MM.Mig.MigrationGlobalHolder", "[onActivityDestroy] preCount=" + i0.f355836c + ", instance=" + this, null);
        int i16 = i0.f355836c + (-1);
        i0.f355836c = i16;
        if (i16 == 0) {
            i0Var.a();
        }
        if (i0.f355836c < 0) {
            m2.e("MM.Mig.MigrationGlobalHolder", "[onActivityDestroy] !!! Fix activityCount < 0", null);
            i0.f355836c = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // sg1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v2() {
        /*
            r8 = this;
            sg1.i0 r0 = sg1.i0.f355834a
            gf5.h70 r0 = r0.d()
            boolean r1 = r8.f87128w
            gf5.h70 r2 = gf5.h70.NOTIFY_CODE_UI_SHOW_QRCODE
            r3 = 0
            r4 = 1
            r5 = 128(0x80, float:1.8E-43)
            r6 = 0
            java.lang.String r7 = r8.f87127v
            if (r1 != 0) goto L41
            boolean r1 = sg1.v1.b(r0)
            if (r1 != 0) goto L23
            if (r0 != r2) goto L1d
            r1 = r4
            goto L1e
        L1d:
            r1 = r3
        L1e:
            if (r1 == 0) goto L21
            goto L23
        L21:
            r1 = r3
            goto L24
        L23:
            r1 = r4
        L24:
            if (r1 == 0) goto L41
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Keep screen on, status="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r6)
            r8.f87128w = r4
            android.view.Window r0 = r8.getWindow()
            r0.addFlags(r5)
            goto L70
        L41:
            boolean r1 = r8.f87128w
            if (r1 == 0) goto L70
            boolean r1 = sg1.v1.b(r0)
            if (r1 != 0) goto L54
            if (r0 != r2) goto L4f
            r1 = r4
            goto L50
        L4f:
            r1 = r3
        L50:
            if (r1 == 0) goto L53
            goto L54
        L53:
            r4 = r3
        L54:
            if (r4 != 0) goto L70
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Turn off keep screen on, status="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r6)
            r8.f87128w = r3
            android.view.Window r0 = r8.getWindow()
            r0.clearFlags(r5)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.migration.MigrationActivity.v2():void");
    }
}
