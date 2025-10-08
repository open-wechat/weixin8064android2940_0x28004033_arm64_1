package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public class mw extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public String f159961g;

    /* renamed from: h, reason: collision with root package name */
    public String f159962h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f159963i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f159964j;

    /* renamed from: k, reason: collision with root package name */
    public WXMediaMessage f159965k;

    /* renamed from: l, reason: collision with root package name */
    public tv0.w f159966l;

    /* renamed from: m, reason: collision with root package name */
    public int f159967m;

    /* renamed from: n, reason: collision with root package name */
    public int f159968n;

    /* renamed from: o, reason: collision with root package name */
    public String f159969o;

    public mw(MMActivity mMActivity) {
        super(mMActivity);
        this.f159961g = "";
        this.f159962h = "";
        this.f159963i = false;
        this.f159964j = false;
        this.f159965k = null;
        this.f159966l = null;
        this.f159968n = 1;
        this.f159969o = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        WXMediaMessage wXMediaMessage;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.TextWidget");
        WXMediaMessage wXMediaMessage2 = this.f159965k;
        if (wXMediaMessage2 != null) {
            wXMediaMessage2.description = str;
            WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage2.mediaObject;
            if (iMediaObject != null && (iMediaObject instanceof WXTextObject)) {
                ((WXTextObject) iMediaObject).text = str;
            }
        }
        com.tencent.mm.plugin.sns.model.h8 h8VarS = com.tencent.mm.plugin.sns.model.l4.Vc().s(this.f159965k, str, this.f159961g, this.f159962h);
        if (h8VarS == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextWidget", "packHelper == null, %s, %s", this.f159961g, this.f159962h);
            SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.TextWidget");
            return false;
        }
        pInt.value = h8VarS.k();
        if (i18 > dw3.a.f216871a) {
            h8VarS.t(1, 4);
        }
        h8VarS.N(this.f159967m);
        if (this.f159963i) {
            h8VarS.N(5);
        }
        h8VarS.w(linkedList);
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
        h8VarS.X(linkedList2);
        if (iVar != null) {
            h8VarS.U(iVar.f312929d, iVar.f312930e);
        }
        h8VarS.A(i24Var);
        if (z16) {
            h8VarS.y(1);
        } else {
            h8VarS.y(0);
        }
        h8VarS.x(list2);
        h8VarS.G(i16);
        h8VarS.O(null, null, null, i19, i26);
        h8VarS.E(this.f159968n, this.f159969o);
        if (this.f159964j && (wXMediaMessage = this.f159965k) != null) {
            h8VarS.R(wXMediaMessage.mediaTagName);
            String str4 = this.f159961g;
            WXMediaMessage wXMediaMessage3 = this.f159965k;
            h8VarS.T(str4, wXMediaMessage3.messageExt, wXMediaMessage3.messageAction);
        }
        m(h8VarS);
        int i27 = h8VarS.i();
        tv0.w wVar = this.f159966l;
        if (wVar != null) {
            wVar.a(i27);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(this.f159966l);
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        this.f159994d.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.TextWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.TextWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.TextWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f159966l = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getStringExtra("Kdescription");
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f159961g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f159962h = stringExtra2;
        this.f159963i = mMActivity.getIntent().getBooleanExtra("KThrid_app", false);
        this.f159964j = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        this.f159967m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        this.f159965k = new SendMessageToWX.Req(mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline")).message;
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f159968n = 1;
        } else {
            this.f159968n = 0;
        }
        String stringExtra3 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f159969o = stringExtra3 != null ? stringExtra3 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.TextWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.TextWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.TextWidget");
        return false;
    }
}
