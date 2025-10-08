package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public final class h2 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public String f158666g;

    /* renamed from: h, reason: collision with root package name */
    public String f158667h;

    /* renamed from: i, reason: collision with root package name */
    public String f158668i;

    /* renamed from: j, reason: collision with root package name */
    public String f158669j;

    /* renamed from: k, reason: collision with root package name */
    public String f158670k;

    /* renamed from: l, reason: collision with root package name */
    public String f158671l;

    /* renamed from: m, reason: collision with root package name */
    public int f158672m;

    /* renamed from: n, reason: collision with root package name */
    public int f158673n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f158674o;

    /* renamed from: p, reason: collision with root package name */
    public WXMediaMessage f158675p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f158676q;

    /* renamed from: r, reason: collision with root package name */
    public kotlinx.coroutines.q2 f158677r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f158672m = 1;
        this.f158676q = new HashMap();
    }

    public static final /* synthetic */ String o(h2 h2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        String str = h2Var.f158666g;
        SnsMethodCalculate.markEndTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return str;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        View viewInflate = LayoutInflater.from(this.f159994d).inflate(R.layout.ct_, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.hjz);
        imageView.setBackground(null);
        imageView.setPadding(0, 0, 0, 0);
        String str = this.f158666g;
        if (str == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        imageView.setTag(str);
        HashMap map = this.f158676q;
        String str2 = this.f158666g;
        if (str2 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        Bitmap bitmap = (Bitmap) map.get(str2);
        if (pw3.x0.f(bitmap)) {
            imageView.setImageBitmap(bitmap);
        } else {
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            this.f158677r = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new f2(this, imageView, null), 2, null);
        }
        viewInflate.setOnClickListener(new g2(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) throws Throwable {
        WXMediaMessage wXMediaMessage;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(1, mMActivity);
        LinkedList linkedList2 = new LinkedList();
        String str3 = this.f158666g;
        if (str3 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        pw3.u0 u0Var = new pw3.u0(str3, 2);
        u0Var.f331569e = 2;
        u0Var.f331568d = i16;
        u0Var.f331567c = i17;
        if (iVar != null) {
            u0Var.f331574j = iVar.f312929d;
            u0Var.f331575k = iVar.f312930e;
        }
        u0Var.f331576l = str;
        u0Var.f331579o = false;
        linkedList2.add(u0Var);
        if (iVar != null) {
            h8Var.U(iVar.f312929d, iVar.f312930e);
        }
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 3);
        }
        LinkedList linkedList3 = new LinkedList();
        if (list != null) {
            ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
            List listB = qp4.c.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                if (!((ArrayList) listB).contains(str4)) {
                    ly5 ly5Var = new ly5();
                    ly5Var.f404517d = str4;
                    linkedList3.add(ly5Var);
                }
            }
        }
        h8Var.s(str);
        h8Var.w(linkedList);
        h8Var.A(i24Var);
        h8Var.X(linkedList3);
        h8Var.G(i16);
        h8Var.S(i17);
        if (z16) {
            h8Var.y(1);
        } else {
            h8Var.y(0);
        }
        String str5 = this.f158668i;
        if (str5 == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            String str6 = this.f158668i;
            if (str6 == null) {
                kotlin.jvm.internal.o.o("appId");
                throw null;
            }
            h8Var.J(str6);
        }
        String str7 = this.f158669j;
        if (str7 == null) {
            kotlin.jvm.internal.o.o("appName");
            throw null;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
            String str8 = this.f158669j;
            if (str8 == null) {
                kotlin.jvm.internal.o.o("appName");
                throw null;
            }
            h8Var.I(str8);
        }
        h8Var.N(this.f158673n);
        if (this.f158674o && (wXMediaMessage = this.f158675p) != null) {
            h8Var.R(wXMediaMessage != null ? wXMediaMessage.mediaTagName : null);
        }
        h8Var.O(null, null, null, i19, i26);
        int i27 = this.f158672m;
        String str9 = this.f158671l;
        if (str9 == null) {
            kotlin.jvm.internal.o.o("sdkPackageName");
            throw null;
        }
        h8Var.E(i27, str9);
        h8Var.x(list2);
        String str10 = this.f158670k;
        if (str10 == null) {
            kotlin.jvm.internal.o.o("sessionId");
            throw null;
        }
        h8Var.K(str10);
        String str11 = this.f158667h;
        if (str11 == null) {
            kotlin.jvm.internal.o.o("excerptUrl");
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("addPicExcerptUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "[addPicExcerptUrl] url = " + str11, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str11)) {
            TimeLineObject timeLineObject = h8Var.f154464f;
            timeLineObject.snsExcerptUrl = str11;
            timeLineObject.isExcerpt = true;
        }
        SnsMethodCalculate.markEndTimeMs("addPicExcerptUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        h8Var.V(linkedList2);
        int i28 = h8Var.i();
        Intent intent = new Intent();
        gx3.s.f256908a.f256909a = i28;
        intent.putExtra("sns_local_id", i28);
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        super.e();
        kotlinx.coroutines.q2 q2Var = this.f158677r;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        HashMap map = this.f158676q;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) map.get((String) it.next());
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        map.clear();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        String str = this.f158666g;
        if (str == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("checkMediaFile", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.vfs.w6.k(str);
        SnsMethodCalculate.markEndTimeMs("checkMediaFile", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        if (!z16) {
            tw4.e1.i(this.f159994d, R.string.f49022jh0, R.string.f46545yv);
        }
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f158666g = String.valueOf(mMActivity.getIntent().getStringExtra("sns_kemdia_path"));
        this.f158667h = String.valueOf(mMActivity.getIntent().getStringExtra("sns_exceprt_url"));
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158668i = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158669j = stringExtra2;
        this.f158674o = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        this.f158673n = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra3 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f158670k = stringExtra3;
        Bundle bundleExtra = mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline");
        if (bundleExtra != null) {
            this.f158675p = new SendMessageToWX.Req(bundleExtra).message;
        }
        this.f158672m = mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true) ? 1 : 0;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f158671l = stringExtra4 != null ? stringExtra4 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        return true;
    }
}
