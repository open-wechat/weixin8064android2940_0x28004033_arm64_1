package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.i24;
import wq4.ly5;
import wq4.s12;

/* loaded from: classes4.dex */
public class o2 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public String f160060g;

    /* renamed from: h, reason: collision with root package name */
    public String f160061h;

    /* renamed from: i, reason: collision with root package name */
    public String f160062i;

    /* renamed from: j, reason: collision with root package name */
    public String f160063j;

    /* renamed from: k, reason: collision with root package name */
    public String f160064k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f160065l;

    /* renamed from: m, reason: collision with root package name */
    public final int f160066m;

    /* renamed from: n, reason: collision with root package name */
    public tv0.h f160067n;

    /* renamed from: o, reason: collision with root package name */
    public View f160068o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f160069p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f160070q;

    /* renamed from: r, reason: collision with root package name */
    public View f160071r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f160060g = "";
        this.f160066m = 34;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View b() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.o2.b():android.view.View");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        s12 s12VarB;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        int iO = o();
        MMActivity context = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(iO, context);
        tv0.h hVar = this.f160067n;
        if (hVar != null) {
            h8Var.L(hVar);
        }
        kotlin.jvm.internal.o.d(pInt);
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 4);
        }
        h8Var.C(this.f160060g);
        h8Var.s(str);
        kotlin.jvm.internal.o.d(context);
        String stringExtra = context.getIntent().getStringExtra("ksnsupload_link_desc");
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
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160061h)) {
            h8Var.J(this.f160061h);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f160062i)) {
            String str4 = this.f160062i;
            h8Var.I(str4 != null ? str4 : "");
        }
        h8Var.A(i24Var);
        h8Var.r(str2);
        h8Var.H(this.f160063j);
        h8Var.K(this.f160064k);
        m(h8Var);
        kotlin.jvm.internal.o.f(context, "context");
        p(context, h8Var);
        int i27 = h8Var.i();
        if (this.f160065l) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Q = i27;
        }
        tv0.h hVar2 = this.f160067n;
        if (hVar2 != null && (s12VarB = hVar2.b()) != null) {
            ((f12.y0) ((m00.i0) bv4.n0.c(m00.i0.class))).da(false, s12VarB);
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        context.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        boolean z16 = this.f160067n != null;
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        s12 s12VarB;
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        kotlin.jvm.internal.o.d(mMActivity);
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f160060g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("KPublisherId");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f160063j = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f160064k = stringExtra3;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f160061h = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f160062i = stringExtra5;
        this.f160065l = mMActivity.getIntent().getBooleanExtra("ksnsupload_finder_need_report", false);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.R = mMActivity.getIntent().getLongExtra("finder_feed_id", 0L);
        String stringExtra6 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_live_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra6, "finderLive", null)) != null) {
            tv0.h hVar = new tv0.h();
            this.f160067n = hVar;
            hVar.d("", mapC);
        }
        tv0.h hVar2 = this.f160067n;
        if (hVar2 != null && (s12VarB = hVar2.b()) != null) {
            ((f12.y0) ((m00.i0) bv4.n0.c(m00.i0.class))).da(true, s12VarB);
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return true;
    }

    public int o() {
        SnsMethodCalculate.markStartTimeMs("getSnsType", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        SnsMethodCalculate.markEndTimeMs("getSnsType", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return this.f160066m;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        return false;
    }

    public void p(MMActivity context, com.tencent.mm.plugin.sns.model.h8 packHelper) {
        SnsMethodCalculate.markStartTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(packHelper, "packHelper");
        SnsMethodCalculate.markEndTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.FinderLiveWidget");
    }
}
