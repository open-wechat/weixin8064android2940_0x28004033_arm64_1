package com.tencent.mm.plugin.brandservice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bu0.m;
import bu0.x2;
import bu0.z;
import ck1.d0;
import ck1.e0;
import ck1.f0;
import ck1.h0;
import ck1.i1;
import ck1.j0;
import ck1.j1;
import ck1.k0;
import ck1.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kq1.a;
import lq1.v;
import nt0.b2;
import qq1.c;
import r53.i3;
import vj.o;
import wq4.at6;
import wq4.zi;

/* loaded from: classes7.dex */
public class EnterpriseBizContactListUI extends MMActivity {

    /* renamed from: p */
    public static final /* synthetic */ int f88569p = 0;

    /* renamed from: e */
    public j1 f88570e;

    /* renamed from: f */
    public String f88571f;

    /* renamed from: g */
    public EnterpriseBizContactListView f88572g;

    /* renamed from: h */
    public View f88573h;

    /* renamed from: i */
    public q3 f88574i;

    /* renamed from: n */
    public long f88576n;

    /* renamed from: m */
    public boolean f88575m = false;

    /* renamed from: o */
    public long f88577o = 0;

    public final void K6(List list) {
        List<at6> list2 = list;
        if (list == null) {
            LinkedList linkedList = new LinkedList();
            at6 at6Var = new at6();
            at6Var.f395100d = 1;
            at6Var.f395101e = getString(R.string.c13);
            at6Var.f395102f = "https://" + w9.a(R.string.fyw) + "/node/wework/images/icon_im.48490d44c5.png";
            linkedList.add(at6Var);
            list2 = linkedList;
        }
        ArrayList arrayList = new ArrayList();
        for (at6 at6Var2 : list2) {
            if (at6Var2.f395100d != 2) {
                n0 n0Var = new n0();
                n0Var.f401715e = new d3();
                n0Var.f401716f = new o();
                n0Var.f24517g = true;
                n0Var.f24518h = at6Var2;
                arrayList.add(n0Var);
            }
        }
        this.f88572g.setFixedBrandServiceItem(arrayList);
        this.f88572g.i();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f88577o = System.currentTimeMillis() / 1000;
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a94;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        LinkedList linkedList;
        o oVarB;
        setMMTitle(((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f88571f, true).k2());
        setBackBtn(new d0(this));
        if (!x8.K0(this.f88571f) && (oVarB = z.b(this.f88571f)) != null && oVarB.P0()) {
            j1 j1Var = this.f88570e;
            j1Var.getClass();
            addIconOptionMenu(1, R.string.cl, R.raw.actionbar_icon_dark_add, new i1(j1Var));
        }
        this.f88573h = findViewById(R.id.dh3);
        EnterpriseBizContactListView enterpriseBizContactListView = (EnterpriseBizContactListView) findViewById(R.id.dh1);
        this.f88572g = enterpriseBizContactListView;
        enterpriseBizContactListView.setFatherBizName(this.f88571f);
        this.f88572g.setExcludeBizChat(true);
        EnterpriseBizContactListView enterpriseBizContactListView2 = this.f88572g;
        enterpriseBizContactListView2.getClass();
        enterpriseBizContactListView2.setOnItemClickListener(new j0(enterpriseBizContactListView2));
        if (enterpriseBizContactListView2.getMode() == 0) {
            enterpriseBizContactListView2.setOnItemLongClickListener(new k0(enterpriseBizContactListView2));
        }
        this.f88572g.setEmptyListener(new e0(this));
        try {
            m mVarX0 = x2.Ia().x0(this.f88571f);
            zi ziVar = new zi();
            ziVar.parseFrom(mVarX0.field_raw_attrs);
            linkedList = ziVar.f416029d;
        } catch (Throwable unused) {
            linkedList = null;
        }
        K6(linkedList);
        x2.Ia().g1(this.f88571f, new h0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        j1 j1Var = this.f88570e;
        if (j1Var != null) {
            j1Var.a(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("enterprise_biz_name");
        this.f88571f = stringExtra;
        this.f88570e = new j1(this, stringExtra);
        this.f88576n = System.currentTimeMillis() / 1000;
        q3 q3Var = this.f88574i;
        if (q3Var == null) {
            this.f88574i = new f0(this);
        } else {
            q3Var.removeMessages(1);
        }
        this.f88574i.sendEmptyMessageDelayed(1, 500L);
        ((a) ((a) ((v) bv4.n0.c(v.class))).Ld(this, c.EnterpriseBizContactListUI)).sd(this, qq1.a.EnterpriseBiz);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f88572g != null) {
            ((ArrayList) x2.Ta().f17852a).clear();
        }
        long j16 = this.f88576n;
        if (j16 > 0) {
            long j17 = this.f88577o;
            if (j17 > 0) {
                long j18 = j17 - j16;
                m mVarX0 = x2.Ia().x0(this.f88571f);
                g0.INSTANCE.c(13465, "", Integer.valueOf(mVarX0 != null ? mVarX0.field_qyUin : 0), 0, Integer.valueOf(mVarX0 != null ? mVarX0.field_userUin : 0), 2, Long.valueOf(j18));
            }
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!b2.H(this.f88571f)) {
            m2.e("MicroMsg.BrandService.EnterpriseBizContactListUI", "%s !isContact", this.f88571f);
            finish();
            return;
        }
        initView();
        if (this.f88575m) {
            return;
        }
        int intExtra = getIntent().getIntExtra("enterprise_from_scene", 5);
        EnterpriseBizContactListView enterpriseBizContactListView = this.f88572g;
        int contactCount = enterpriseBizContactListView != null ? enterpriseBizContactListView.getContactCount() : -1;
        m mVarX0 = x2.Ia().x0(this.f88571f);
        g0.INSTANCE.c(12892, this.f88571f, Integer.valueOf(intExtra), Integer.valueOf(contactCount), "", 0, 0, 0, 0, 0, 0, Integer.valueOf(mVarX0 != null ? mVarX0.field_qyUin : 0), Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L));
        this.f88575m = true;
    }
}
