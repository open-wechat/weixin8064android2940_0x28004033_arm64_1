package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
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
public class y6 extends n1 {

    /* renamed from: g */
    public String f161721g;

    /* renamed from: h */
    public boolean f161722h;

    /* renamed from: i */
    public boolean f161723i;

    /* renamed from: j */
    public WXMediaMessage f161724j;

    /* renamed from: k */
    public final boolean f161725k;

    /* renamed from: l */
    public tv0.w f161726l;

    /* renamed from: m */
    public int f161727m;

    /* renamed from: n */
    public int f161728n;

    /* renamed from: o */
    public String f161729o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(MMActivity mMActivity, String str) {
        super(mMActivity);
        boolean zO = o(str);
        this.f161721g = "";
        this.f161722h = false;
        this.f161723i = false;
        this.f161724j = null;
        this.f161725k = false;
        this.f161726l = null;
        this.f161728n = 1;
        this.f161729o = "";
        this.f161725k = zO;
    }

    public static boolean o(String str) {
        SnsMethodCalculate.markStartTimeMs("checkCanPostOnTextWidget", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("checkCanPostOnTextWidget", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
            return false;
        }
        String strReplaceAll = str.replaceAll("[\\p{Cf}]", "");
        boolean zF = ym5.l.f(strReplaceAll);
        strReplaceAll.length();
        SnsMethodCalculate.markEndTimeMs("checkCanPostOnTextWidget", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return zF;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        WXMediaMessage wXMediaMessage;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        MMActivity mMActivity = this.f159994d;
        if (mMActivity.isFinishing()) {
            SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
            return false;
        }
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(2, mMActivity);
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 2);
        }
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
        if (z16) {
            h8Var.y(1);
        } else {
            h8Var.y(0);
        }
        if (iVar != null) {
            h8Var.U(iVar.f312929d, iVar.f312930e);
        }
        h8Var.N(this.f161727m);
        if (this.f161722h) {
            h8Var.N(5);
        }
        if (this.f161723i && (wXMediaMessage = this.f161724j) != null) {
            h8Var.R(wXMediaMessage.mediaTagName);
            String str4 = this.f161721g;
            WXMediaMessage wXMediaMessage2 = this.f161724j;
            h8Var.T(str4, wXMediaMessage2.messageExt, wXMediaMessage2.messageAction);
        }
        h8Var.E(this.f161728n, this.f161729o);
        h8Var.O(null, null, null, i19, i26);
        h8Var.s(str);
        h8Var.w(linkedList);
        h8Var.A(i24Var);
        h8Var.X(linkedList2);
        h8Var.G(i16);
        h8Var.S(i17);
        h8Var.x(list2);
        if (mMActivity instanceof SnsSpringUploadUI) {
            Intent intent = mMActivity.getIntent();
            kx3.h[] hVarArr = kx3.h.f294509d;
            h8Var.j(intent.getIntExtra("spring_feed_type", 0));
        }
        m(h8Var);
        int i27 = h8Var.i();
        tv0.w wVar = this.f161726l;
        if (wVar != null) {
            wVar.a(i27);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(this.f161726l);
        }
        mMActivity.setResult(-1, new Intent());
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return this.f161725k;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f161726l = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getStringExtra("Kdescription");
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f161721g = stringExtra;
        mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        this.f161722h = mMActivity.getIntent().getBooleanExtra("KThrid_app", false);
        this.f161723i = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        this.f161727m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        Bundle bundleExtra = mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline");
        if (bundleExtra != null) {
            this.f161724j = new SendMessageToWX.Req(bundleExtra).message;
        }
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f161728n = 1;
        } else {
            this.f161728n = 0;
        }
        String stringExtra2 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f161729o = stringExtra2 != null ? stringExtra2 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewTextWidget");
        return false;
    }
}
