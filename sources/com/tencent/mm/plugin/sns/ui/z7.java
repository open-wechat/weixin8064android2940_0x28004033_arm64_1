package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public class z7 extends n1 {
    public String A;

    /* renamed from: g, reason: collision with root package name */
    public String f161785g;

    /* renamed from: h, reason: collision with root package name */
    public String f161786h;

    /* renamed from: i, reason: collision with root package name */
    public String f161787i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f161788j;

    /* renamed from: k, reason: collision with root package name */
    public String f161789k;

    /* renamed from: l, reason: collision with root package name */
    public String f161790l;

    /* renamed from: m, reason: collision with root package name */
    public int f161791m;

    /* renamed from: n, reason: collision with root package name */
    public View f161792n;

    /* renamed from: o, reason: collision with root package name */
    public CdnImageView f161793o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f161794p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f161795q;

    /* renamed from: r, reason: collision with root package name */
    public int f161796r;

    /* renamed from: s, reason: collision with root package name */
    public String f161797s;

    /* renamed from: t, reason: collision with root package name */
    public String f161798t;

    /* renamed from: u, reason: collision with root package name */
    public String f161799u;

    /* renamed from: v, reason: collision with root package name */
    public String f161800v;

    /* renamed from: w, reason: collision with root package name */
    public String f161801w;

    /* renamed from: x, reason: collision with root package name */
    public tv0.w f161802x;

    /* renamed from: y, reason: collision with root package name */
    public final int f161803y;

    /* renamed from: z, reason: collision with root package name */
    public int f161804z;

    public z7(MMActivity mMActivity, int i16) {
        super(mMActivity);
        this.f161785g = "";
        this.f161786h = "";
        this.f161787i = "";
        this.f161788j = null;
        this.f161792n = null;
        this.f161793o = null;
        this.f161794p = null;
        this.f161795q = false;
        this.f161797s = "";
        this.f161798t = "";
        this.f161799u = "";
        this.f161800v = "";
        this.f161801w = "";
        this.f161802x = null;
        this.f161803y = 9;
        this.f161804z = 1;
        this.A = "";
        this.f161803y = i16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2w, (ViewGroup) null);
        this.f161792n = viewInflate;
        this.f161793o = (CdnImageView) viewInflate.findViewById(R.id.h9t);
        this.f161794p = (TextView) this.f161792n.findViewById(R.id.odj);
        if (this.f161795q) {
            View viewFindViewById = this.f161792n.findViewById(R.id.nh7);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/ProductWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/ProductWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f161792n.findViewById(R.id.nh7);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/ProductWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/ProductWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f161794p.setText(this.f161786h);
        if (this.f161803y == 13) {
            this.f161794p.setText(this.f161786h + "\n" + this.f161798t);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161787i)) {
            this.f161793o.setVisibility(0);
            this.f161793o.setUrl(this.f161787i);
        } else if (com.tencent.mm.sdk.platformtools.x8.M0(null)) {
            this.f161793o.setVisibility(8);
        } else {
            this.f161793o.setVisibility(0);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(null);
            this.f161788j = bitmapC;
            this.f161793o.setImageBitmap(bitmapC);
        }
        pw3.x0.A0(this.f161793o, mMActivity);
        View view = this.f161792n;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) throws Throwable {
        d30.z zVar;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        int i27 = this.f161803y;
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(i27, mMActivity);
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            h8Var.t(1, 2);
        }
        h8Var.C(this.f161786h);
        h8Var.B(this.f161798t);
        h8Var.D(this.f161785g);
        h8Var.s(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161801w)) {
            h8Var.d(com.tencent.mm.vfs.w6.O(this.f161801w, 0, -1), this.f161798t, this.f161786h, this.f161796r, this.f161797s);
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161787i) && (zVar = (d30.z) bv4.n0.c(d30.z.class)) != null) {
            Bitmap bitmapFa = ((c30.i) zVar).fa(this.f161787i);
            if (bitmapFa != null) {
                h8Var.c(com.tencent.mm.sdk.platformtools.x.a(bitmapFa), "", "");
            }
        }
        if (iVar != null) {
            h8Var.U(iVar.f312929d, iVar.f312930e);
        }
        h8Var.E(this.f161804z, this.A);
        h8Var.N(this.f161791m);
        h8Var.Q(this.f161789k);
        h8Var.P(this.f161790l);
        h8Var.w(linkedList);
        h8Var.G(i16);
        h8Var.O(null, null, null, i19, i26);
        if (z16) {
            h8Var.y(1);
        } else {
            h8Var.y(0);
        }
        h8Var.x(list2);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f161800v)) {
            h8Var.J(this.f161800v);
            h8Var.I(this.f161799u);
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
        h8Var.X(linkedList2);
        h8Var.A(i24Var);
        m(h8Var);
        int i28 = h8Var.i();
        tv0.w wVar = this.f161802x;
        if (wVar != null) {
            wVar.a(i28);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(this.f161802x);
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        super.e();
        Bitmap bitmap = this.f161788j;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f161788j.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.ProductWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f161802x = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getIntExtra("Ksnsupload_width", -1);
        mMActivity.getIntent().getIntExtra("Ksnsupload_height", -1);
        this.f161791m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f161785g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f161786h = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_imgurl");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f161787i = stringExtra3;
        this.f161801w = mMActivity.getIntent().getStringExtra("KsnsUpload_imgPath");
        this.f161795q = mMActivity.getIntent().getBooleanExtra("ksnsis_video", false);
        String stringExtra4 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f161789k = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f161790l = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("KContentObjDesc");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f161798t = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("KUploadProduct_UserData");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f161797s = stringExtra7;
        String stringExtra8 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.f161799u = stringExtra8;
        String stringExtra9 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        this.f161800v = stringExtra9;
        this.f161796r = mMActivity.getIntent().getIntExtra("KUploadProduct_subType", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f161804z = 1;
        } else {
            this.f161804z = 0;
        }
        String stringExtra10 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.A = stringExtra10 != null ? stringExtra10 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.ProductWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.ProductWidget");
        return false;
    }
}
