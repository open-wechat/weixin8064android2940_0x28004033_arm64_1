package com.tencent.mm.pluginsdk.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PageActivityEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.g0;
import eo.h;
import g70.f;
import h70.j;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import ji1.l0;
import nt0.kc;
import pp4.a;
import pp4.c0;
import pp4.d0;
import pp4.e0;
import pp4.f0;
import rg0.j1;
import tw4.m9;
import v55.e;

/* loaded from: classes13.dex */
public class RequestFloatWindowPermissionDialog extends AbsRequestFloatWindowPermissionDialog {

    /* renamed from: h, reason: collision with root package name */
    public static f0 f179226h;

    /* renamed from: i, reason: collision with root package name */
    public static l0 f179227i;

    /* renamed from: m, reason: collision with root package name */
    public static final CopyOnWriteArrayList f179228m = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public g0 f179229f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f179230g = false;

    public static void F6(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        Iterator it = f179228m.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(absRequestFloatWindowPermissionDialog);
        }
    }

    public static void H6(Context context, int i16, String str, a aVar, l0 l0Var, boolean z16, boolean z17, String str2) {
        if (((f) ((j) n0.c(j.class))).ya(a3.f181960a)) {
            return;
        }
        f179226h = new f0(aVar);
        f179227i = l0Var;
        Intent intent = new Intent(context, (Class<?>) RequestFloatWindowPermissionDialog.class);
        intent.putExtra("warning_content", str);
        if (z16) {
            intent.addFlags(805306368);
        }
        e.a(context, intent, str, RequestFloatWindowPermissionDialog.class.getCanonicalName(), z17, str2, false);
    }

    public static void I6(Context context, int i16, String str, a aVar, boolean z16, boolean z17, String str2) {
        H6(context, i16, str, aVar, null, z16, z17, str2);
    }

    public static void J6(Context context, String str, a aVar, boolean z16, String str2) {
        I6(context, -1, str, new f0(new f0(aVar)), z16, false, str2);
    }

    public final void G6() {
        if (getIntent() == null) {
            m2.e("MicroMsg.RequestFloatWindowPermissionDialog", "Intent is null", null);
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            m2.e("MicroMsg.RequestFloatWindowPermissionDialog", "invalid params", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(this);
        f0Var.g(R.string.fb9);
        String string = extras.getString("warning_content");
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.f198335s = string;
        f0Var.e(R.string.fb6);
        aVar.F = new c0(this);
        aVar.H = new d0(this);
        f0Var.f(h.c(23) ? R.string.fb8 : R.string.fb7);
        f0Var.f198396b.E = new e0(this);
        g0 g0VarA = f0Var.a();
        this.f179229f = g0VarA;
        g0VarA.setCanceledOnTouchOutside(false);
        this.f179229f.show();
        l0 l0Var = f179227i;
        if (l0Var != null) {
            l0Var.a();
        }
        j1.u().d().x(y2.USERINFO_FINDER_LIVE_PERMISSION_DIALOG_SHOWTIME_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        f0 f0Var = f179226h;
        if (f0Var == null) {
            finish();
            return;
        }
        if (i16 == 1234) {
            if (((f) ((j) n0.c(j.class))).ya(a3.f181960a)) {
                f179226h.a(this);
            } else {
                f179226h.c(this);
            }
        } else {
            f0Var.c(this);
        }
        f179226h.d();
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        G6();
        PageActivityEvent pageActivityEvent = new PageActivityEvent();
        pageActivityEvent.f51952g.getClass();
        hashCode();
        pageActivityEvent.e();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f0 f0Var = f179226h;
        if (f0Var != null && f0Var.f329715a != null) {
            if (((f) ((j) n0.c(j.class))).ya(a3.f181960a)) {
                m2.j("MicroMsg.RequestFloatWindowPermissionDialog", "checkCallback allow", null);
                f179226h.a(this);
            } else {
                m2.j("MicroMsg.RequestFloatWindowPermissionDialog", "checkCallback cancel", null);
                f179226h.b(this);
            }
            f179226h.d();
        }
        super.onDestroy();
        PageActivityEvent pageActivityEvent = new PageActivityEvent();
        pageActivityEvent.f51952g.getClass();
        hashCode();
        pageActivityEvent.e();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        g0 g0Var = this.f179229f;
        if (g0Var != null) {
            g0Var.dismiss();
            this.f179229f = null;
        }
        G6();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m9.a(false, null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m9.a(true, null);
    }
}
