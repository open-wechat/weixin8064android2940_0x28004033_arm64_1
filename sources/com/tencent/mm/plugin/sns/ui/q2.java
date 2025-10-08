package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderShareMomentReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.i24;
import wq4.ly5;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes4.dex */
public class q2 extends n1 {

    /* renamed from: g */
    public String f160314g;

    /* renamed from: h */
    public String f160315h;

    /* renamed from: i */
    public String f160316i;

    /* renamed from: j */
    public String f160317j;

    /* renamed from: k */
    public String f160318k;

    /* renamed from: l */
    public boolean f160319l;

    /* renamed from: m */
    public View f160320m;

    /* renamed from: n */
    public ImageView f160321n;

    /* renamed from: o */
    public ImageView f160322o;

    /* renamed from: p */
    public ImageIndicatorView f160323p;

    /* renamed from: q */
    public tv0.k f160324q;

    /* renamed from: r */
    public int f160325r;

    /* renamed from: s */
    public int f160326s;

    /* renamed from: t */
    public final IListener f160327t;

    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.a();
    }

    public q2(MMActivity mMActivity) {
        super(mMActivity);
        this.f160314g = "";
        this.f160320m = null;
        this.f160321n = null;
        this.f160322o = null;
        this.f160323p = null;
        this.f160324q = null;
        this.f160325r = -1;
        this.f160326s = 0;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f160327t = new IListener<FinderPostStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.FinderMediaWidget$1
            {
                this.__eventId = 1254966226;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                dl.uc ucVar;
                q2 q2Var;
                tv0.k kVar;
                um2 um2Var;
                um2 um2Var2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$1");
                FinderPostStatusEvent finderPostStatusEvent = (FinderPostStatusEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$1");
                if (finderPostStatusEvent != null && (ucVar = finderPostStatusEvent.f51661g) != null && ucVar.f214234a > 0 && (kVar = (q2Var = this.f156541d).f160324q) != null && (um2Var = kVar.f367127a) != null && um2Var.getLong(9) == ucVar.f214234a) {
                    if (!ucVar.f214235b || (um2Var2 = ucVar.f214236c) == null) {
                        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
                        q2Var.f160325r = 1;
                        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
                    } else {
                        q2Var.f160324q.f367127a = um2Var2;
                        FinderShareMomentReportStruct finderShareMomentReportStructX = com.tencent.mm.plugin.sns.statistics.l0.f155111l0.x();
                        finderShareMomentReportStructX.f54983e = finderShareMomentReportStructX.b("Feedid", q2Var.f160324q.f367127a.getString(0), true);
                        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
                        q2Var.f160325r = 0;
                        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$1");
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        um2 um2Var;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.cro, (ViewGroup) null);
        this.f160320m = viewInflate;
        this.f160321n = (ImageView) viewInflate.findViewById(R.id.n8n);
        this.f160322o = (ImageView) this.f160320m.findViewById(R.id.n8m);
        this.f160323p = (ImageIndicatorView) this.f160320m.findViewById(R.id.n8k);
        tv0.k kVar = this.f160324q;
        if (kVar != null && (um2Var = kVar.f367127a) != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.L0(um2Var.getList(7))) {
                sm2 sm2Var = (sm2) um2Var.getList(7).get(0);
                if (um2Var.getInteger(5) == 4) {
                    Pair pairJ = tv0.y.j((int) sm2Var.getFloat(3), (int) sm2Var.getFloat(4), mMActivity, false);
                    this.f160320m.setLayoutParams(new ViewGroup.LayoutParams(((Integer) pairJ.first).intValue(), ((Integer) pairJ.second).intValue()));
                    this.f160320m.requestLayout();
                } else {
                    Pair pairL = tv0.y.l((int) sm2Var.getFloat(3), (int) sm2Var.getFloat(4), mMActivity);
                    this.f160320m.setLayoutParams(new ViewGroup.LayoutParams(((Integer) pairL.first).intValue(), ((Integer) pairL.second).intValue()));
                    this.f160320m.requestLayout();
                }
                String string = (sm2Var.getString(8) == null || sm2Var.getString(8).isEmpty()) ? sm2Var.getString(2) : sm2Var.getString(8);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.l.f11570a.d(string, this.f160321n, oe2.o1.C);
            }
            if (um2Var.getInteger(5) == 4) {
                this.f160322o.setVisibility(0);
                this.f160323p.setVisibility(8);
            } else if (um2Var.getInteger(5) == 2) {
                this.f160322o.setVisibility(0);
                this.f160323p.setVisibility(8);
                this.f160323p.f160785e = um2Var.getInteger(6);
            } else {
                this.f160322o.setVisibility(8);
                this.f160323p.setVisibility(8);
                this.f160323p.f160785e = um2Var.getInteger(6);
            }
            this.f160320m.setOnClickListener(new p2(this));
        }
        View view = this.f160320m;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        int i27 = this.f160326s;
        int i28 = i27 == 38 ? 50 : i27 == 45 ? 59 : 28;
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(i28, mMActivity);
        tv0.k kVar = this.f160324q;
        if (kVar != null) {
            h8Var.M(kVar);
        }
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 4);
        }
        if (i28 == 59) {
            h8Var.D(mMActivity.getResources().getString(R.string.gj0));
        }
        h8Var.C(this.f160314g);
        h8Var.s(str);
        String stringExtra = mMActivity.getIntent().getStringExtra("ksnsupload_link_desc");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        h8Var.B(stringExtra);
        h8Var.w(linkedList);
        h8Var.G(i16);
        if (z16) {
            h8Var.y(1);
        } else {
            h8Var.y(0);
        }
        h8Var.x(list2);
        LinkedList linkedList2 = new LinkedList();
        if (list != null) {
            new LinkedList();
            ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
            List listB = qp4.c.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (!((ArrayList) listB).contains(str3)) {
                    ly5 ly5Var = new ly5();
                    ly5Var.f404517d = str3;
                    linkedList2.add(ly5Var);
                }
            }
        }
        if (iVar != null) {
            h8Var.U(iVar.f312929d, iVar.f312930e);
        }
        h8Var.X(linkedList2);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160315h)) {
            h8Var.J(this.f160315h);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160316i)) {
            String str4 = this.f160316i;
            h8Var.I(str4 != null ? str4 : "");
        }
        h8Var.A(i24Var);
        h8Var.r(str2);
        h8Var.H(this.f160317j);
        h8Var.K(this.f160318k);
        if (o()) {
            int i29 = this.f160325r;
            SnsInfo snsInfo = h8Var.f154466h;
            if (i29 == -1) {
                SnsMethodCalculate.markStartTimeMs("setPostHolding", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                if (snsInfo != null) {
                    snsInfo.setPostHolding();
                }
                SnsMethodCalculate.markEndTimeMs("setPostHolding", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            } else if (i29 == 1) {
                SnsMethodCalculate.markStartTimeMs("setPostDie", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                if (snsInfo != null) {
                    snsInfo.setItemDie();
                }
                SnsMethodCalculate.markEndTimeMs("setPostDie", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            }
        }
        m(h8Var);
        int i36 = h8Var.i();
        if (this.f160325r == 1) {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.x().f54985g = 1L;
            l0Var.d();
            l0Var.S = 0;
        } else {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.S = i36;
        }
        if (this.f160319l) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Q = i36;
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        super.e();
        this.f160327t.dead();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        boolean z16 = this.f160324q != null;
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f160314g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("KPublisherId");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f160317j = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f160318k = stringExtra3;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f160315h = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f160316i = stringExtra5;
        this.f160319l = mMActivity.getIntent().getBooleanExtra("ksnsupload_finder_need_report", false);
        int intExtra = mMActivity.getIntent().getIntExtra("finder_post_from_sns_type", 3);
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.R = mMActivity.getIntent().getLongExtra("finder_feed_id", 0L);
        this.f160326s = mMActivity.getIntent().getIntExtra("Ksnsupload_type", 0);
        String stringExtra6 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_object_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra6, "finderFeed", null)) != null) {
            tv0.k kVar = new tv0.k();
            this.f160324q = kVar;
            kVar.f367127a = pp2.h4.k("", mapC);
        }
        String strL = pw3.x0.l();
        l0Var.x().f54982d = intExtra;
        FinderShareMomentReportStruct finderShareMomentReportStructX = l0Var.x();
        finderShareMomentReportStructX.f54986h = finderShareMomentReportStructX.b("MonmentSessionId", strL, true);
        tv0.k kVar2 = this.f160324q;
        if (kVar2 != null && kVar2.f367127a != null) {
            FinderShareMomentReportStruct finderShareMomentReportStructX2 = l0Var.x();
            finderShareMomentReportStructX2.f54983e = finderShareMomentReportStructX2.b("Feedid", this.f160324q.f367127a.getString(0), true);
        }
        this.f160327t.alive();
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        boolean zO = o();
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return zO;
    }

    public boolean o() {
        um2 um2Var;
        SnsMethodCalculate.markStartTimeMs("isLocalFinderFeed", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        tv0.k kVar = this.f160324q;
        boolean z16 = false;
        if (kVar != null && (um2Var = kVar.f367127a) != null && um2Var.getLong(9) > 0 && pw3.x0.E0(this.f160324q.f367127a.getString(0)) <= 0 && com.tencent.mm.sdk.platformtools.x8.K0(this.f160324q.f367127a.getString(8))) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isLocalFinderFeed", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        return false;
    }
}
