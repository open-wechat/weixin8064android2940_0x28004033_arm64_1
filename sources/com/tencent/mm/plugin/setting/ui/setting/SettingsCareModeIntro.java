package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import wq4.pw2;

/* loaded from: classes7.dex */
public class SettingsCareModeIntro extends MMActivity {
    public static final /* synthetic */ int E = 0;
    public TextView A;
    public TextView B;
    public final int C = 1;
    public final int D = 1;

    /* renamed from: e */
    public Button f150949e;

    /* renamed from: f */
    public Button f150950f;

    /* renamed from: g */
    public TextView f150951g;

    /* renamed from: h */
    public TextView f150952h;

    /* renamed from: i */
    public TextView f150953i;

    /* renamed from: m */
    public long f150954m;

    /* renamed from: n */
    public MMSwitchBtn f150955n;

    /* renamed from: o */
    public MMSwitchBtn f150956o;

    /* renamed from: p */
    public MMSwitchBtn f150957p;

    /* renamed from: q */
    public LinearLayout f150958q;

    /* renamed from: r */
    public LinearLayout f150959r;

    /* renamed from: s */
    public TextView f150960s;

    /* renamed from: t */
    public TextView f150961t;

    /* renamed from: u */
    public TextView f150962u;

    /* renamed from: v */
    public TextView f150963v;

    /* renamed from: w */
    public TextView f150964w;

    /* renamed from: x */
    public TextView f150965x;

    /* renamed from: y */
    public View f150966y;

    /* renamed from: z */
    public TextView f150967z;

    public static void K6(SettingsCareModeIntro settingsCareModeIntro) {
        settingsCareModeIntro.getClass();
        mp3.a.a(false);
        AppCompatActivity activity = settingsCareModeIntro.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((z8) zVar.a(activity).a(z8.class)).f152261f = false;
        AppCompatActivity activity2 = settingsCareModeIntro.getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((z8) zVar.a(activity2).a(z8.class)).I3();
    }

    public static void L6(SettingsCareModeIntro settingsCareModeIntro) {
        settingsCareModeIntro.getClass();
        boolean zG = js4.d.g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "updateMuteStatus, lastExtStatus2:" + settingsCareModeIntro.f150954m + " isLargeFont:" + zG, null);
        if (zG) {
            settingsCareModeIntro.f150954m |= 16777216;
        } else {
            settingsCareModeIntro.f150954m &= -16777217;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(settingsCareModeIntro.f150954m));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", settingsCareModeIntro.f150954m);
        int i16 = zG ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 89;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "switch ext change : big font open = " + zG + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
        HashMap map = new HashMap();
        map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(zG ? 1 : 0));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_quite_mode_switch", "view_clk", map, 29254);
    }

    public static void M6(SettingsCareModeIntro settingsCareModeIntro) {
        settingsCareModeIntro.getClass();
        boolean zF = js4.d.f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "updateExtStatus2Values, lastExtStatus2:" + settingsCareModeIntro.f150954m + " isOpen:" + zF, null);
        if (zF) {
            settingsCareModeIntro.f150954m |= 16;
        } else {
            settingsCareModeIntro.f150954m &= -17;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(settingsCareModeIntro.f150954m));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", settingsCareModeIntro.f150954m);
        int i16 = zF ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 76;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "switch ext change : TTS open = " + zF + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
        HashMap map = new HashMap();
        map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(zF ? 1 : 0));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_tts_switch", "view_clk", map, 29254);
    }

    public final void N6() {
        if (((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma() != i90.m0.f268528e) {
            this.A.setVisibility(0);
            this.B.setVisibility(8);
        } else {
            this.A.setVisibility(8);
            this.B.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cl8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        TextView textView = (TextView) findViewById(R.id.heb);
        if (textView != null) {
            com.tencent.mm.ui.oj.p0(textView.getPaint());
        }
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "is care mode open: %s", Boolean.valueOf(((z8) d05.z.f207384a.a(activity).a(z8.class)).f152261f));
        this.f150959r = (LinearLayout) findViewById(R.id.ql7);
        this.f150951g = (TextView) findViewById(R.id.heb);
        this.f150952h = (TextView) findViewById(R.id.hea);
        this.f150953i = (TextView) findViewById(R.id.ql6);
        this.f150949e = (Button) findViewById(R.id.bcy);
        this.f150950f = (Button) findViewById(R.id.bcx);
        this.f150958q = (LinearLayout) findViewById(R.id.qhh);
        this.f150960s = (TextView) findViewById(R.id.qkk);
        this.f150961t = (TextView) findViewById(R.id.qki);
        this.f150962u = (TextView) findViewById(R.id.i3w);
        this.f150963v = (TextView) findViewById(R.id.i3q);
        this.f150964w = (TextView) findViewById(R.id.qm4);
        this.f150965x = (TextView) findViewById(R.id.qm2);
        this.f150966y = findViewById(R.id.t8p);
        this.f150967z = (TextView) findViewById(R.id.t8r);
        this.A = (TextView) findViewById(R.id.t8q);
        this.B = (TextView) findViewById(R.id.t8o);
        this.f150951g.setTextSize(0, is4.a.f(getContext(), R.dimen.h3) * is4.a.m(getContext()));
        this.f150952h.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.f150953i.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.f150950f.setTextSize(0, is4.a.f(getContext(), R.dimen.hv) * is4.a.m(getContext()));
        this.f150960s.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.f150961t.setTextSize(0, is4.a.f(getContext(), R.dimen.b3) * is4.a.m(getContext()));
        this.f150962u.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.f150963v.setTextSize(0, is4.a.f(getContext(), R.dimen.b3) * is4.a.m(getContext()));
        this.f150964w.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.f150965x.setTextSize(0, is4.a.f(getContext(), R.dimen.b3) * is4.a.m(getContext()));
        this.f150967z.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.A.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        this.B.setTextSize(0, is4.a.f(getContext(), R.dimen.b3) * is4.a.m(getContext()));
        AppCompatActivity activity2 = getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        if (!((z8) d05.z.f207384a.a(activity2).a(z8.class)).f152261f) {
            this.f150958q.setVisibility(8);
            this.f150950f.setVisibility(8);
            this.f150959r.setVisibility(0);
            if (((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Fa()) {
                this.f150953i.setText(R.string.n5k);
            } else {
                this.f150953i.setText(R.string.d_g);
            }
            this.f150949e.setVisibility(0);
            this.f150949e.setOnClickListener(new y9(this));
            return;
        }
        this.f150958q.setVisibility(0);
        this.f150949e.setVisibility(8);
        this.f150950f.setVisibility(0);
        this.f150959r.setVisibility(8);
        this.f150950f.setOnClickListener(new o9(this));
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(R.id.i3v);
        this.f150956o = mMSwitchBtn;
        mMSwitchBtn.setCheck(js4.d.f());
        this.f150956o.setSwitchListener(new r9(this));
        MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) findViewById(R.id.qkj);
        this.f150955n = mMSwitchBtn2;
        mMSwitchBtn2.setCheck(js4.d.e());
        this.f150955n.setSwitchListener(new u9(this));
        MMSwitchBtn mMSwitchBtn3 = (MMSwitchBtn) findViewById(R.id.qm3);
        this.f150957p = mMSwitchBtn3;
        mMSwitchBtn3.setCheck(js4.d.g());
        this.f150957p.setSwitchListener(new v9(this));
        this.f150966y.setOnClickListener(new w9(this));
        if (((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Fa()) {
            View view = this.f150966y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById = getContentView().findViewById(R.id.t8n);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f150966y;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = getContentView().findViewById(R.id.t8n);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f150966y.hashCode() && i17 == -1) {
            new Handler(getMainLooper()).postDelayed(new g9(this), 500L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SettingsCareModeIntro);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 29254);
        if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("caremode_setting_succeed", false)) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(js4.d.b() ? R.string.awm : R.string.awd);
            AppCompatActivity context = getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("caremode_setting_succeed", false);
        }
        this.f150954m = nt0.w1.j();
        initView();
        setBackBtn(new h9(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(z8.class);
    }
}
