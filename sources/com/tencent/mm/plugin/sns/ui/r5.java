package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public class r5 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public final String f160430g;

    /* renamed from: h, reason: collision with root package name */
    public String f160431h;

    /* renamed from: i, reason: collision with root package name */
    public String f160432i;

    /* renamed from: j, reason: collision with root package name */
    public int f160433j;

    /* renamed from: k, reason: collision with root package name */
    public String f160434k;

    /* renamed from: l, reason: collision with root package name */
    public String f160435l;

    /* renamed from: m, reason: collision with root package name */
    public String f160436m;

    /* renamed from: n, reason: collision with root package name */
    public String f160437n;

    /* renamed from: o, reason: collision with root package name */
    public String f160438o;

    /* renamed from: p, reason: collision with root package name */
    public View f160439p;

    /* renamed from: q, reason: collision with root package name */
    public CdnImageView f160440q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f160441r;

    /* renamed from: s, reason: collision with root package name */
    public wq4.gd f160442s;

    /* renamed from: t, reason: collision with root package name */
    public final int f160443t;

    /* renamed from: u, reason: collision with root package name */
    public final String f160444u;

    public r5(MMActivity mMActivity) {
        super(mMActivity);
        this.f160430g = "";
        this.f160439p = null;
        this.f160440q = null;
        this.f160441r = null;
        this.f160442s = null;
        this.f160443t = 1;
        this.f160444u = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2w, (ViewGroup) null);
        this.f160439p = viewInflate;
        viewInflate.setOnClickListener(new q5(this));
        this.f160440q = (CdnImageView) this.f160439p.findViewById(R.id.h9t);
        this.f160441r = (TextView) this.f160439p.findViewById(R.id.odj);
        ImageView imageView = (ImageView) this.f160439p.findViewById(R.id.nh7);
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(mMActivity, R.raw.icons_outlined_video_call, -1));
        imageView.setVisibility(0);
        this.f160440q.setVisibility(0);
        wq4.gd gdVar = this.f160442s;
        if (gdVar != null) {
            this.f160440q.setUrl(gdVar.f399818h);
            this.f160441r.setText(this.f160442s.f399817g);
        }
        pw3.x0.A0(this.f160440q, mMActivity);
        View view = this.f160439p;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(33, mMActivity);
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 4);
        }
        h8Var.C(this.f160430g);
        h8Var.s(str);
        String stringExtra = mMActivity.getIntent().getStringExtra("ksnsupload_link_desc");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        h8Var.B(stringExtra);
        wq4.gd gdVar = this.f160442s;
        TimeLineObject timeLineObject = h8Var.f154464f;
        if (gdVar != null) {
            SnsMethodCalculate.markStartTimeMs("setShareMPVideo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            timeLineObject.ContentObj.f408756q = gdVar;
            SnsMethodCalculate.markEndTimeMs("setShareMPVideo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        h8Var.E(this.f160443t, this.f160444u);
        h8Var.N(this.f160433j);
        h8Var.Q(this.f160431h);
        h8Var.P(this.f160432i);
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
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160436m)) {
            h8Var.J(this.f160436m);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160437n)) {
            String str4 = this.f160437n;
            h8Var.I(str4 != null ? str4 : "");
        }
        h8Var.A(i24Var);
        h8Var.r(str2);
        h8Var.H(this.f160434k);
        h8Var.K(this.f160435l);
        SnsMethodCalculate.markStartTimeMs("setContentattr", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        timeLineObject.contentattr = 0;
        SnsMethodCalculate.markEndTimeMs("setContentattr", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        m(h8Var);
        h8Var.i();
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f160436m = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f160437n = stringExtra2;
        this.f160433j = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra3 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f160431h = stringExtra3;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f160432i = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("KPublisherId");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f160434k = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f160435l = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("ksnsupload_mp_video_xml");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f160438o = stringExtra7;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra7) && (mapC = com.tencent.mm.sdk.platformtools.da.c(this.f160438o, "mmbrandmpvideo", null)) != null) {
            this.f160442s = tv0.q.c("", mapC);
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MPVideoWidget");
        return false;
    }
}
