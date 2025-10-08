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
import d05.z;
import dl.pv;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import je0.c;
import lv0.j;
import nt0.b2;
import pw3.x0;
import r44.f0;
import r53.i3;
import rg0.j1;
import s44.r1;
import s53.i0;
import wq4.lq4;
import wq4.nq4;
import wq4.oq4;
import yf3.ba;
import yf3.ca;
import yf3.da;
import yf3.ea;
import yf3.fa;
import yf3.ga;
import zf3.e;

/* loaded from: classes7.dex */
public class PermissionSettingUI extends MMActivity implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public MMSwitchBtn f144981e;

    /* renamed from: f, reason: collision with root package name */
    public MMSwitchBtn f144982f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f144983g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f144984h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f144985i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f144986m = false;

    /* renamed from: n, reason: collision with root package name */
    public r3 f144987n = null;

    /* renamed from: o, reason: collision with root package name */
    public String f144988o = "";

    /* renamed from: p, reason: collision with root package name */
    public d3 f144989p = null;

    /* renamed from: q, reason: collision with root package name */
    public boolean f144990q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f144991r = false;

    /* renamed from: s, reason: collision with root package name */
    public long f144992s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f144993t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f144994u = 0;

    /* renamed from: v, reason: collision with root package name */
    public final long f144995v = System.currentTimeMillis();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    public final int K6() {
        d3 d3Var = this.f144989p;
        if (d3Var == null || d3Var.B2()) {
            if (this.f144989p != null) {
                return j1.u().d().r(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0) == 1 ? 6 : 5;
            }
            return 0;
        }
        boolean zA2 = this.f144989p.A2();
        ?? r06 = zA2;
        if (((m2) q0.f()).d1(this.f144988o, 5L)) {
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
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f144988o, true);
        this.f144989p = d3VarN;
        d3VarN.c2(this.f144988o);
        this.f144983g.setVisibility(this.f144989p.B2() ? 0 : 8);
        WeImageView weImageView = this.f144984h;
        if (weImageView != null) {
            weImageView.setVisibility(this.f144989p.B2() ? 8 : 0);
        }
        View viewFindViewById = findViewById(R.id.kds);
        int i17 = (this.f144985i && this.f144989p.B2()) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.kdt);
        if (viewFindViewById2 instanceof TextView) {
            ((TextView) viewFindViewById2).setText(r1.f() ? R.string.hna : R.string.hn9);
        }
        boolean zA2 = this.f144989p.A2();
        boolean zD1 = ((m2) q0.f()).d1(this.f144988o, 5L);
        this.f144981e.setCheck(zA2);
        int i18 = this.f144989p.I;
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
        this.f144982f.setCheck(zD1);
        ((View) ((View) this.f144984h.getParent()).getParent()).setClickable(!this.f144986m);
        TextView textView3 = (TextView) findViewById(R.id.f43251na3);
        if (this.f144986m) {
            resources = getResources();
            i16 = R.color.f36062tk;
        } else {
            resources = getResources();
            i16 = R.color.a0c;
        }
        textView3.setTextColor(resources.getColor(i16));
        View viewFindViewById3 = findViewById(R.id.nxr);
        int i19 = this.f144989p.B2() ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i19));
        Collections.reverse(arrayList2);
        a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (viewFindViewById3 instanceof TextView) {
            ((TextView) viewFindViewById3).setText(r1.f() ? R.string.hnd : R.string.hnc);
        }
        if (!d3.d4(this.f144988o) || !"3552365301".equals(this.f144989p.V0())) {
            View viewFindViewById4 = findViewById(R.id.kdr);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(viewFindViewById4, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById5 = findViewById(R.id.nxt);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        a.d(viewFindViewById5, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(viewFindViewById5, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById6 = findViewById(R.id.kdq);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        a.d(viewFindViewById6, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById6.setVisibility(((Integer) arrayList5.get(0)).intValue());
        a.f(viewFindViewById6, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById7 = findViewById(R.id.kdr);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        a.d(viewFindViewById7, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList6.get(0)).intValue());
        a.f(viewFindViewById7, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        return R.layout.c9d;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(e.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.f144989p != null && d3.d4(this.f144988o) && "3552365301".equals(this.f144989p.V0())) {
            setMMTitle(R.string.jdf);
        } else {
            setMMTitle(R.string.hhq);
        }
        setBackBtn(new ba(this));
        this.f144983g = (WeImageView) findViewById(R.id.nxq);
        this.f144984h = (WeImageView) findViewById(R.id.n_y);
        this.f144981e = (MMSwitchBtn) findViewById(R.id.kdq).findViewById(R.id.kdu);
        this.f144982f = (MMSwitchBtn) findViewById(R.id.n6q).findViewById(R.id.f42506ke3);
        ((View) this.f144983g.getParent()).setOnClickListener(new ca(this));
        ((View) ((View) this.f144984h.getParent()).getParent()).setOnClickListener(new da(this));
        boolean booleanExtra = getIntent().getBooleanExtra("INTENT_SOURCE_FROM_PROFILE_MENU", false);
        this.f144981e.setSwitchListener(new ea(this, booleanExtra));
        this.f144982f.setSwitchListener(new fa(this, booleanExtra));
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        this.f144985i = z16;
        if (!z16) {
            View viewFindViewById = findViewById(R.id.nxt);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L6();
        ((e) z.f207384a.a(this).a(e.class)).setValue("not_allow_see_sns_permission_cb_key", !this.f144981e.f197967x ? getResources().getString(R.string.i8m) : getResources().getString(R.string.i8l));
        ((e) z.f207384a.a(this).a(e.class)).setValue("not_see_sns_permission_tv_key", !this.f144982f.f197967x ? getResources().getString(R.string.i8m) : getResources().getString(R.string.i8l));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.i();
        j1.n().f345592b.a(291, this);
        j1.i();
        j1.n().f345592b.a(x.CTRL_INDEX, this);
        this.f144988o = getIntent().getStringExtra("sns_permission_userName");
        this.f144992s = getIntent().getLongExtra("sns_permission_snsinfo_svr_id", 0L);
        this.f144993t = getIntent().getIntExtra("sns_permission_block_scene", 0);
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f144988o, true);
        this.f144989p = d3VarN;
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsPermissionUI", "the error cause by get contact by %s", this.f144988o);
            finish();
        }
        this.f144989p.c2(this.f144988o);
        initView();
        GetSnsTagListEvent getSnsTagListEvent = new GetSnsTagListEvent();
        getSnsTagListEvent.f51760g.f213834a = 1;
        getSnsTagListEvent.e();
        this.f144994u = K6();
        l1.fa(getIntent(), 19, 1, this.f144988o);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.i();
        j1.n().f345592b.s(291, this);
        j1.i();
        j1.n().f345592b.s(x.CTRL_INDEX, this);
        long j16 = this.f144992s;
        if (j16 != 0 && j16 != -1) {
            SnsFinishBlockUserEvent snsFinishBlockUserEvent = new SnsFinishBlockUserEvent();
            boolean z16 = this.f144991r;
            pv pvVar = snsFinishBlockUserEvent.f52149g;
            pvVar.f213876a = z16;
            pvVar.f213877b = this.f144992s;
            snsFinishBlockUserEvent.e();
        }
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int iK6 = K6();
        SnsPermissionReportStruct snsPermissionReportStruct = new SnsPermissionReportStruct();
        snsPermissionReportStruct.f57765d = snsPermissionReportStruct.b("Username", this.f144988o, true);
        snsPermissionReportStruct.f57766e = snsPermissionReportStruct.b("PublishId", x0.t0(this.f144992s), true);
        snsPermissionReportStruct.f57767f = this.f144994u;
        snsPermissionReportStruct.f57768g = iK6;
        snsPermissionReportStruct.f57769h = this.f144993t;
        snsPermissionReportStruct.f57770i = (int) (System.currentTimeMillis() - this.f144995v);
        snsPermissionReportStruct.k();
        SystemClock.elapsedRealtime();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPermissionUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
        if (n1Var.getType() == 291) {
            r3 r3Var = this.f144987n;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f144987n = null;
            }
            L6();
            f0.f341985a.Q(this.f144988o);
            if (this.f144990q) {
                this.f144991r = true;
            }
        }
        if (n1Var.getType() == 681) {
            j jVar = (j) n1Var;
            List list = jVar.f300839f;
            nq4 nq4Var = jVar.f300838e.f300834b.f300836a;
            int i18 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i18 >= arrayList.size()) {
                    break;
                }
                if (((i0) arrayList.get(i18)).b() == 72) {
                    oq4 oq4Var = nq4Var.f405927e;
                    if (oq4Var == null || ((Integer) oq4Var.f406740e.get(i18)).intValue() != -3400) {
                        oq4 oq4Var2 = nq4Var.f405927e;
                        if (oq4Var2 != null && ((Integer) oq4Var2.f406740e.get(i18)).intValue() == 0 && !this.f144989p.B2()) {
                            j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 0);
                        }
                    } else {
                        this.f144986m = true;
                        j1.u().d().x(y2.USERINFO_EXCEED_FRIEND_LIMIT_FLAG_INT_SYNC, 1);
                        this.f144989p.i3();
                        b2.h0(this.f144989p);
                        String str2 = ((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d;
                        if (x8.K0(str2)) {
                            ((TextView) findViewById(R.id.nxr)).getText().toString();
                        } else {
                            ((TextView) findViewById(R.id.nxr)).setText(str2);
                        }
                        L6();
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
                        r1Var.g(((lq4) nq4Var.f405927e.f406741f.get(i18)).f404323d);
                        r1Var.a(true);
                        r1Var.j(getString(R.string.hmr));
                        r1Var.m(R.string.hms);
                        r1Var.b(new ga(this));
                        r1Var.o();
                    }
                }
                i18++;
            }
            f0.f341985a.Q(this.f144988o);
        }
    }
}
