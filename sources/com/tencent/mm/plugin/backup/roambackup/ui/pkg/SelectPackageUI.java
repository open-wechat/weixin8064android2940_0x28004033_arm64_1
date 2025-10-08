package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.hardware.usb.UsbAccessory;
import android.os.Bundle;
import android.os.Looper;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.u;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jh1.i1;
import jh1.j0;
import jh1.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh1.q;
import rd5.t0;
import rd5.u0;
import sh1.a5;
import sh1.b5;
import sh1.k4;
import sh1.l4;
import sh1.o4;
import sh1.p4;
import sh1.q4;
import sh1.r4;
import sh1.s4;
import sh1.t4;
import sh1.x3;
import sh1.y4;
import sh1.z4;
import tt.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "<init>", "()V", "sh1/x3", "sh1/k4", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SelectPackageUI extends MMWizardActivity {

    /* renamed from: r */
    public static final x3 f87446r = new x3(null);

    /* renamed from: s */
    public static WeakReference f87447s;

    /* renamed from: f */
    public LinearLayout f87448f;

    /* renamed from: g */
    public RecyclerView f87449g;

    /* renamed from: m */
    public long f87452m;

    /* renamed from: p */
    public r3 f87455p;

    /* renamed from: q */
    public boolean f87456q;

    /* renamed from: h */
    public final List f87450h = new ArrayList();

    /* renamed from: i */
    public final k4 f87451i = new k4();

    /* renamed from: n */
    public String f87453n = "";

    /* renamed from: o */
    public long f87454o = -1;

    public static final void Q6(SelectPackageUI selectPackageUI, boolean z16) {
        if (!z16) {
            RecyclerView recyclerView = selectPackageUI.f87449g;
            if (recyclerView == null) {
                o.o("packageRecyclerView");
                throw null;
            }
            recyclerView.setVisibility(0);
            LinearLayout linearLayout = selectPackageUI.f87448f;
            if (linearLayout == null) {
                o.o("listEmptyLl");
                throw null;
            }
            linearLayout.setVisibility(8);
            selectPackageUI.showOptionMenu(true);
            selectPackageUI.setMMTitle(R.string.a7p);
            selectPackageUI.showActionbarLine();
            int color = selectPackageUI.getColor(R.color.a);
            selectPackageUI.setActionbarColor(color);
            selectPackageUI.setNavigationbarColor(color);
            selectPackageUI.setBackGroundColorResource(R.color.a);
            return;
        }
        RecyclerView recyclerView2 = selectPackageUI.f87449g;
        if (recyclerView2 == null) {
            o.o("packageRecyclerView");
            throw null;
        }
        recyclerView2.setVisibility(8);
        selectPackageUI.showOptionMenu(false);
        selectPackageUI.setMMTitle("");
        selectPackageUI.hideActionbarLine();
        LinearLayout linearLayout2 = selectPackageUI.f87448f;
        if (linearLayout2 == null) {
            o.o("listEmptyLl");
            throw null;
        }
        if (linearLayout2.getVisibility() != 0) {
            LinearLayout linearLayout3 = selectPackageUI.f87448f;
            if (linearLayout3 == null) {
                o.o("listEmptyLl");
                throw null;
            }
            linearLayout3.setAlpha(0.0f);
            LinearLayout linearLayout4 = selectPackageUI.f87448f;
            if (linearLayout4 == null) {
                o.o("listEmptyLl");
                throw null;
            }
            linearLayout4.setVisibility(0);
            LinearLayout linearLayout5 = selectPackageUI.f87448f;
            if (linearLayout5 == null) {
                o.o("listEmptyLl");
                throw null;
            }
            kw4.a.a(linearLayout5, new kw4.i(0.0f, 1, null), 300L, null);
        }
        int color2 = selectPackageUI.getColor(R.color.c);
        selectPackageUI.setActionbarColor(color2);
        selectPackageUI.setNavigationbarColor(color2);
        selectPackageUI.setBackGroundColorResource(R.color.c);
    }

    public final void R6() {
        o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
        m2.j("MicroMsg.SelectPackageUI", "hideLoadingToast", null);
        this.f87456q = false;
        r3 r3Var = this.f87455p;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f87455p = null;
    }

    public final void S6(boolean z16, l lVar) {
        q0.f87256a.g(z16, new o4(System.currentTimeMillis(), this, z16, lVar));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dwb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            StringBuilder sb6 = new StringBuilder("onActivityResult, resultCode=");
            sb6.append(i17);
            sb6.append(", data=");
            sb6.append(intent != null ? Integer.valueOf(intent.hashCode()) : null);
            m2.e("MicroMsg.SelectPackageUI", sb6.toString(), null);
            return;
        }
        if (i16 == 122) {
            long longExtra = intent.getLongExtra("packageId", -1L);
            if (longExtra == -1) {
                return;
            }
            m2.j("MicroMsg.SelectPackageUI", "A new package created. pkgId=" + longExtra, null);
            ((ArrayList) this.f87450h).add(Long.valueOf(longExtra));
            this.f87454o = longExtra;
            return;
        }
        if (i16 != 123) {
            m2.s("MicroMsg.SelectPackageUI", "[onActivityResult] request code = " + i16, null);
            return;
        }
        long longExtra2 = intent.getLongExtra("packageId", -1L);
        if (longExtra2 == -1) {
            return;
        }
        m2.j("MicroMsg.SelectPackageUI", "Restore task is started. pkgId=" + longExtra2, null);
        this.f87454o = longExtra2;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.f87310a.d().a(true);
        if (!((o1) ((x) n0.c(x.class))).ya()) {
            m2.e("MicroMsg.SelectPackageUI", "Roam is disable", null);
            finish();
        }
        f87447s = new WeakReference(this);
        setMMTitle("");
        setBackBtn(new p4(this));
        addIconOptionMenu(0, 0, R.raw.icons_outlined_add2, new q4(this));
        showOptionMenu(false);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.D, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 7L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        View viewFindViewById = findViewById(R.id.s0c);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f87449g = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.f87449g;
        if (recyclerView2 == null) {
            o.o("packageRecyclerView");
            throw null;
        }
        recyclerView2.setItemAnimator(new q());
        RecyclerView recyclerView3 = this.f87449g;
        if (recyclerView3 == null) {
            o.o("packageRecyclerView");
            throw null;
        }
        recyclerView3.setAdapter(this.f87451i);
        this.f87451i.f356290d = new r4(this);
        View viewFindViewById2 = findViewById(R.id.s0b);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87448f = (LinearLayout) viewFindViewById2;
        ((Button) findViewById(R.id.s0a)).setOnClickListener(new s4(this));
        i1 i1Var = i1.f279987a;
        synchronized (i1Var.c()) {
            for (Map.Entry entry : i1Var.c().entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                j0 j0Var = (j0) entry.getValue();
                if ((j0Var instanceof v0) && ((v0) j0Var).f280023x) {
                    m2.j("TaskManager", "Disable show auto backup error, pkgId=" + jLongValue, null);
                    ((v0) j0Var).f280023x = false;
                    if (!j0Var.b() && !((v0) j0Var).p()) {
                        ((v0) j0Var).f279945d = -1L;
                    }
                }
            }
        }
        ((t0) t0.f344539d).p(t4.f356395d);
        u0 u0Var = t0.f344539d;
        final MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        ((t0) u0Var).p(new Runnable() { // from class: sh1.u4
            @Override // java.lang.Runnable
            public final void run() {
                MmAoaManager mmAoaManager2 = mmAoaManager;
                mmAoaManager2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MmAoaManager", "Try to find the target accessory to open", null);
                oh5.l lVarA = mmAoaManager2.a();
                UsbAccessory usbAccessory = (UsbAccessory) lVarA.f319907d;
                boolean zBooleanValue = ((Boolean) lVarA.f319908e).booleanValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MmAoaManager", "accessory = %s, granted = %s", usbAccessory, Boolean.valueOf(zBooleanValue));
                if (usbAccessory != null) {
                    MmAoaManager mmAoaManager3 = MmAoaManager.f87130a;
                    if (zBooleanValue) {
                        mmAoaManager3.c(usbAccessory);
                    } else {
                        mmAoaManager3.f(usbAccessory);
                    }
                }
            }
        });
        onNewIntent(getIntent());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f87447s = null;
        super.onDestroy();
        u.f87310a.d().a(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        if (intent.getBooleanExtra("expandCard", false)) {
            String stringExtra = intent.getStringExtra("deviceId");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f87453n = stringExtra;
            this.f87454o = intent.getLongExtra("packageId", -1L);
            m2.j("MicroMsg.SelectPackageUI", "[onNewIntent] expandByDeviceId=" + this.f87453n + ", expandByPkgId=" + this.f87454o, null);
            return;
        }
        if (!intent.getBooleanExtra("sub-intent", false)) {
            m2.j("MicroMsg.SelectPackageUI", "This intent is not a sub intent.", null);
            return;
        }
        ih1.d dVarB = ih1.d.f270020i.b(intent.getStringExtra("deviceInfo"));
        if (dVarB == null) {
            m2.e("MicroMsg.SelectPackageUI", "Try to start next activity, but not match any target.", null);
            finish();
            return;
        }
        m2.j("MicroMsg.SelectPackageUI", "Find a bound device=" + dVarB, null);
        Intent intent2 = new Intent(this, (Class<?>) CreatePackageUI.class);
        intent2.putExtra("deviceInfo", dVarB.c());
        ((t0) t0.f344539d).B(new l4(this, intent2));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        R6();
        q0.f87256a.p(this.f87451i);
        q0.f87261f = null;
        k4 listener = this.f87451i;
        o.g(listener, "listener");
        q0.f87259d.remove(listener);
        com.tencent.mm.plugin.setting.ui.setting.g gVar = com.tencent.mm.plugin.setting.ui.setting.g.f151584a;
        com.tencent.mm.plugin.setting.ui.setting.g.f151586c = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().addFlags(128);
        TextAppearanceSpan textAppearanceSpan = k4.f356285i;
        k4.f356285i = new TextAppearanceSpan(a3.f181960a, R.style.yc);
        k4.f356287n = new TextAppearanceSpan(a3.f181960a, R.style.yb);
        new PorterDuffColorFilter(a3.f181964e.getColor(R.color.FG_1), PorterDuff.Mode.SRC_IN);
        this.f87456q = true;
        u0 u0Var = t0.f344539d;
        Runnable runnable = new Runnable() { // from class: sh1.x4
            @Override // java.lang.Runnable
            public final void run() {
                x3 x3Var = SelectPackageUI.f87446r;
                SelectPackageUI selectPackageUI = this.f356441d;
                selectPackageUI.getClass();
                kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
                if (!selectPackageUI.f87456q) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "Showing toast is not allowed.", null);
                } else if (selectPackageUI.f87455p != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "Loading toast is showing already.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "showLoadingToast", null);
                    selectPackageUI.f87455p = com.tencent.mm.ui.widget.dialog.r3.g(selectPackageUI, selectPackageUI.getString(R.string.mwe), true, 3, new i5(selectPackageUI));
                }
            }
        };
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 500L, false);
        if (System.currentTimeMillis() - this.f87452m > 300000) {
            S6(false, new y4(this));
            S6(true, new z4(this));
        } else {
            S6(false, new a5(this));
        }
        q0.f87256a.b(this.f87451i);
        q0.f87261f = new b5(this);
        k4 listener = this.f87451i;
        o.g(listener, "listener");
        q0.f87259d.add(listener);
    }
}
