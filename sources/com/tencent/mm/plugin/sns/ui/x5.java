package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.i24;
import wq4.k94;
import wq4.l94;
import wq4.ly5;

/* loaded from: classes4.dex */
public class x5 extends n1 {

    /* renamed from: g */
    public String f161621g;

    /* renamed from: h */
    public String f161622h;

    /* renamed from: i */
    public String f161623i;

    /* renamed from: j */
    public String f161624j;

    /* renamed from: k */
    public String f161625k;

    /* renamed from: l */
    public boolean f161626l;

    /* renamed from: m */
    public View f161627m;

    /* renamed from: n */
    public ImageView f161628n;

    /* renamed from: o */
    public ImageView f161629o;

    /* renamed from: p */
    public ImageIndicatorView f161630p;

    /* renamed from: q */
    public tv0.p f161631q;

    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.a();
    }

    public x5(MMActivity mMActivity) {
        super(mMActivity);
        this.f161621g = "";
        this.f161627m = null;
        this.f161628n = null;
        this.f161629o = null;
        this.f161630p = null;
        this.f161631q = null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        l94 l94Var;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.cro, (ViewGroup) null);
        this.f161627m = viewInflate;
        this.f161628n = (ImageView) viewInflate.findViewById(R.id.n8n);
        this.f161629o = (ImageView) this.f161627m.findViewById(R.id.n8m);
        this.f161630p = (ImageIndicatorView) this.f161627m.findViewById(R.id.n8k);
        tv0.p pVar = this.f161631q;
        if (pVar != null && (l94Var = pVar.f367132a) != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.L0(l94Var.getList(6))) {
                k94 k94Var = (k94) l94Var.getList(6).get(0);
                Pair pairJ = tv0.y.j((int) k94Var.getFloat(2), (int) k94Var.getFloat(3), mMActivity, false);
                this.f161627m.setLayoutParams(new ViewGroup.LayoutParams(((Integer) pairJ.first).intValue(), ((Integer) pairJ.second).intValue()));
                this.f161627m.requestLayout();
                boolean zIsEmpty = TextUtils.isEmpty(k94Var.getString(4));
                b32.l lVar = b32.l.f11570a;
                if (zIsEmpty) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    lVar.d(k94Var.getString(1), this.f161628n, oe2.o1.C);
                } else {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    lVar.d(k94Var.getString(4), this.f161628n, oe2.o1.C);
                }
            }
            this.f161629o.setVisibility(0);
            this.f161630p.setVisibility(8);
            this.f161627m.setOnClickListener(new w5(this));
        }
        View view = this.f161627m;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(36, mMActivity);
        tv0.p pVar = this.f161631q;
        if (pVar != null) {
            SnsMethodCalculate.markStartTimeMs("setMegaVideoShareObject", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            h8Var.f154464f.ContentObj.f408759t = pVar.f367132a;
            SnsMethodCalculate.markEndTimeMs("setMegaVideoShareObject", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 4);
        }
        h8Var.C(this.f161621g);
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
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161622h)) {
            h8Var.J(this.f161622h);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161623i)) {
            String str4 = this.f161623i;
            h8Var.I(str4 != null ? str4 : "");
        }
        h8Var.A(i24Var);
        h8Var.r(str2);
        h8Var.H(this.f161624j);
        h8Var.K(this.f161625k);
        m(h8Var);
        int i27 = h8Var.i();
        if (this.f161626l) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Q = i27;
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        boolean z16 = this.f161631q != null;
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f161621g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("KPublisherId");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f161624j = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f161625k = stringExtra3;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f161622h = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f161623i = stringExtra5;
        this.f161626l = mMActivity.getIntent().getBooleanExtra("ksnsupload_finder_need_report", false);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.R = mMActivity.getIntent().getLongExtra("finder_feed_id", 0L);
        String stringExtra6 = mMActivity.getIntent().getStringExtra("ksnsupload_mega_video_object_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra6, "finderMegaVideo", null)) != null) {
            tv0.p pVar = new tv0.p();
            this.f161631q = pVar;
            pVar.f367132a = pp2.h4.t("", mapC);
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        return false;
    }
}
