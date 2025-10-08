package com.tencent.mm.plugin.profile.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsTagListEvent;
import com.tencent.mm.autogen.events.SnsFinishBlockUserEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsPermissionReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.x;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.plugin.sns.storage.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import cw3.q0;
import dl.pv;
import eo4.e;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import lv0.j;
import nt0.b2;
import pw3.x0;
import r53.i3;
import rg0.j1;
import s44.r1;
import s53.i0;
import wq4.lq4;
import wq4.nq4;
import wq4.oq4;
import yf3.ha;
import yf3.ia;
import yf3.ja;
import yf3.ka;
import yf3.la;
import yf3.ma;
import yf3.na;

/* loaded from: classes7.dex */
public class PermissionSettingUI2 extends MMActivity implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public MMSwitchBtn f144996e;

    /* renamed from: f, reason: collision with root package name */
    public MMSwitchBtn f144997f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f144998g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f144999h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145000i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f145001m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f145002n = false;

    /* renamed from: o, reason: collision with root package name */
    public r3 f145003o = null;

    /* renamed from: p, reason: collision with root package name */
    public String f145004p = "";

    /* renamed from: q, reason: collision with root package name */
    public d3 f145005q = null;

    /* renamed from: r, reason: collision with root package name */
    public boolean f145006r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f145007s = false;

    /* renamed from: t, reason: collision with root package name */
    public long f145008t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f145009u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f145010v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final long f145011w = System.currentTimeMillis();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    public final int K6() {
        d3 d3Var = this.f145005q;
        if (d3Var == null || d3Var.B2()) {
            if (this.f145005q != null) {
                return j1.u().d().r(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0) == 1 ? 6 : 5;
            }
            return 0;
        }
        boolean zA2 = this.f145005q.A2();
        ?? r06 = zA2;
        if (((m2) q0.f()).d1(this.f145004p, 5L)) {
            r06 = (zA2 ? 1 : 0) | 2;
        }
        if (r06 == 0) {
            return 4;
        }
        return r06;
    }

    public final void L6() {
        Resources resources;
        int i16;
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145004p, true);
        this.f145005q = d3VarN;
        d3VarN.c2(this.f145004p);
        this.f144998g.setVisibility(this.f145005q.B2() ? 0 : 8);
        this.f144999h.setVisibility(this.f145005q.B2() ? 8 : 0);
        View viewFindViewById = findViewById(R.id.kds);
        int i17 = (this.f145001m && this.f145005q.B2()) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f145000i.setVisibility(this.f145005q.B2() ? 0 : 8);
        boolean zA2 = this.f145005q.A2();
        boolean zD1 = ((m2) q0.f()).d1(this.f145004p, 5L);
        this.f144996e.setCheck(zA2);
        int i18 = this.f145005q.I;
        TextView textView = (TextView) findViewById(R.id.kdv);
        if (i18 == 1) {
            textView.setText(R.string.jdc);
        } else if (i18 == 2) {
            textView.setText(R.string.jdb);
        }
        TextView textView2 = (TextView) findViewById(R.id.f42507ke4);
        if (i18 == 1) {
            textView2.setText(R.string.j9h);
        } else if (i18 == 2) {
            textView2.setText(R.string.j9g);
        }
        this.f144997f.setCheck(zD1);
        ((View) ((View) this.f144999h.getParent()).getParent()).setClickable(!this.f145002n);
        TextView textView3 = (TextView) findViewById(R.id.f43251na3);
        if (this.f145002n) {
            resources = getResources();
            i16 = R.color.f36062tk;
        } else {
            resources = getResources();
            i16 = R.color.a0c;
        }
        textView3.setTextColor(resources.getColor(i16));
        if (!d3.d4(this.f145004p) || !"3552365301".equals(this.f145005q.V0())) {
            View viewFindViewById2 = findViewById(R.id.kdr);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById3 = findViewById(R.id.nxt);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = findViewById(R.id.kdq);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(viewFindViewById4, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = findViewById(R.id.kdr);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        a.f(viewFindViewById5, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        setResult(-1, new Intent());
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c9e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.f145005q != null && d3.d4(this.f145004p) && "3552365301".equals(this.f145005q.V0())) {
            setMMTitle(R.string.jdf);
        } else {
            setMMTitle(R.string.hhq);
        }
        setBackBtn(new ha(this));
        this.f144998g = (WeImageView) findViewById(R.id.nxq);
        this.f144999h = (WeImageView) findViewById(R.id.n_y);
        this.f144996e = (MMSwitchBtn) findViewById(R.id.kdq).findViewById(R.id.kdu);
        this.f144997f = (MMSwitchBtn) findViewById(R.id.n6q).findViewById(R.id.f42506ke3);
        TextView textView = (TextView) findViewById(R.id.nxr);
        this.f145000i = textView;
        if (textView instanceof TextView) {
            textView.setText(r1.f() ? R.string.hnd : R.string.hnc);
        }
        ((View) this.f144998g.getParent()).setOnClickListener(new ia(this));
        ((View) ((View) this.f144999h.getParent()).getParent()).setOnClickListener(new ja(this));
        this.f144996e.setSwitchListener(new ka(this));
        this.f144997f.setSwitchListener(new la(this));
        findViewById(R.id.jrr).setOnClickListener(new ma(this));
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        this.f145001m = z16;
        if (!z16) {
            View viewFindViewById = findViewById(R.id.nxt);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.i();
        j1.n().f345592b.a(291, this);
        j1.i();
        j1.n().f345592b.a(x.CTRL_INDEX, this);
        this.f145004p = getIntent().getStringExtra("sns_permission_userName");
        this.f145008t = getIntent().getLongExtra("sns_permission_snsinfo_svr_id", 0L);
        this.f145009u = getIntent().getIntExtra("sns_permission_block_scene", 0);
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f145004p, true);
        this.f145005q = d3VarN;
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsPermissionUI2", "the error cause by get contact by %s", this.f145004p);
            finish();
        }
        this.f145005q.c2(this.f145004p);
        initView();
        GetSnsTagListEvent getSnsTagListEvent = new GetSnsTagListEvent();
        getSnsTagListEvent.f51760g.f213834a = 1;
        getSnsTagListEvent.e();
        this.f145010v = K6();
        l1.fa(getIntent(), 19, 1, this.f145004p);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.i();
        j1.n().f345592b.s(291, this);
        j1.i();
        j1.n().f345592b.s(x.CTRL_INDEX, this);
        long j16 = this.f145008t;
        if (j16 != 0 && j16 != -1) {
            SnsFinishBlockUserEvent snsFinishBlockUserEvent = new SnsFinishBlockUserEvent();
            boolean z16 = this.f145007s;
            pv pvVar = snsFinishBlockUserEvent.f52149g;
            pvVar.f213876a = z16;
            pvVar.f213877b = this.f145008t;
            snsFinishBlockUserEvent.e();
        }
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int iK6 = K6();
        SnsPermissionReportStruct snsPermissionReportStruct = new SnsPermissionReportStruct();
        snsPermissionReportStruct.f57765d = snsPermissionReportStruct.b("Username", this.f145004p, true);
        snsPermissionReportStruct.f57766e = snsPermissionReportStruct.b("PublishId", x0.t0(this.f145008t), true);
        snsPermissionReportStruct.f57767f = this.f145010v;
        snsPermissionReportStruct.f57768g = iK6;
        snsPermissionReportStruct.f57769h = this.f145009u;
        snsPermissionReportStruct.f57770i = (int) (System.currentTimeMillis() - this.f145011w);
        snsPermissionReportStruct.k();
        SystemClock.elapsedRealtime();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPermissionUI2", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
        if (n1Var.getType() == 291) {
            r3 r3Var = this.f145003o;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f145003o = null;
            }
            L6();
            if (this.f145006r) {
                this.f145007s = true;
            }
        }
        if (n1Var.getType() != 681) {
            return;
        }
        j jVar = (j) n1Var;
        List list = jVar.f300839f;
        nq4 nq4Var = jVar.f300838e.f300834b.f300836a;
        int i18 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i18 >= arrayList.size()) {
                return;
            }
            if (((i0) arrayList.get(i18)).b() == 72) {
                oq4 oq4Var = nq4Var.f405927e;
                if (oq4Var != null && ((Integer) oq4Var.f406740e.get(i18)).intValue() == -3400) {
                    this.f145002n = true;
                    j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 1);
                    this.f145005q.i3();
                    b2.h0(this.f145005q);
                    String str2 = ((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d;
                    if (x8.K0(str2)) {
                        ((TextView) findViewById(R.id.nxr)).getText().toString();
                    } else {
                        this.f145000i.setText(str2);
                    }
                    L6();
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
                    r1Var.g(((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d);
                    r1Var.a(true);
                    r1Var.j(getString(R.string.hmr));
                    r1Var.m(R.string.hms);
                    r1Var.b(new na(this));
                    r1Var.o();
                    return;
                }
                oq4 oq4Var2 = nq4Var.f405927e;
                if (oq4Var2 != null && ((Integer) oq4Var2.f406740e.get(i18)).intValue() == 0 && !this.f145005q.B2()) {
                    j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0);
                }
            }
            i18++;
        }
    }
}
