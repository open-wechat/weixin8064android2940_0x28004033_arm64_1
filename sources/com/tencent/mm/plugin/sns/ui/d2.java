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
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class d2 extends n1 {
    public String A;

    /* renamed from: g, reason: collision with root package name */
    public String f158339g;

    /* renamed from: h, reason: collision with root package name */
    public String f158340h;

    /* renamed from: i, reason: collision with root package name */
    public String f158341i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f158342j;

    /* renamed from: k, reason: collision with root package name */
    public String f158343k;

    /* renamed from: l, reason: collision with root package name */
    public String f158344l;

    /* renamed from: m, reason: collision with root package name */
    public int f158345m;

    /* renamed from: n, reason: collision with root package name */
    public View f158346n;

    /* renamed from: o, reason: collision with root package name */
    public CdnImageView f158347o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f158348p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f158349q;

    /* renamed from: r, reason: collision with root package name */
    public int f158350r;

    /* renamed from: s, reason: collision with root package name */
    public final int f158351s;

    /* renamed from: t, reason: collision with root package name */
    public String f158352t;

    /* renamed from: u, reason: collision with root package name */
    public String f158353u;

    /* renamed from: v, reason: collision with root package name */
    public String f158354v;

    /* renamed from: w, reason: collision with root package name */
    public String f158355w;

    /* renamed from: x, reason: collision with root package name */
    public String f158356x;

    /* renamed from: y, reason: collision with root package name */
    public tv0.w f158357y;

    /* renamed from: z, reason: collision with root package name */
    public int f158358z;

    public d2(MMActivity mMActivity, int i16) {
        super(mMActivity);
        this.f158339g = "";
        this.f158340h = "";
        this.f158341i = "";
        this.f158342j = null;
        this.f158346n = null;
        this.f158347o = null;
        this.f158348p = null;
        this.f158349q = false;
        this.f158352t = "";
        this.f158353u = "";
        this.f158354v = "";
        this.f158355w = "";
        this.f158356x = "";
        this.f158357y = null;
        this.f158358z = 1;
        this.A = "";
        if (i16 == 33) {
            this.f158351s = 49;
        } else {
            this.f158351s = 22;
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2w, (ViewGroup) null);
        this.f158346n = viewInflate;
        this.f158347o = (CdnImageView) viewInflate.findViewById(R.id.h9t);
        this.f158348p = (TextView) this.f158346n.findViewById(R.id.odj);
        if (this.f158349q) {
            View viewFindViewById = this.f158346n.findViewById(R.id.nh7);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/EmotionListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/EmotionListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f158346n.findViewById(R.id.nh7);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/EmotionListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/EmotionListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f158348p.setText(this.f158340h);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f158341i)) {
            this.f158347o.setVisibility(0);
            this.f158347o.setUrl(this.f158341i);
        } else if (com.tencent.mm.sdk.platformtools.x8.M0(null)) {
            this.f158347o.setVisibility(8);
        } else {
            this.f158347o.setVisibility(0);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(null);
            this.f158342j = bitmapC;
            this.f158347o.setImageBitmap(bitmapC);
        }
        pw3.x0.A0(this.f158347o, mMActivity);
        View view = this.f158346n;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r17, int r18, nn5.i r19, java.lang.String r20, java.util.List r21, wq4.i24 r22, java.util.LinkedList r23, int r24, boolean r25, java.util.List r26, com.tencent.mm.pointers.PInt r27, java.lang.String r28, int r29, int r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.d2.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        super.e();
        Bitmap bitmap = this.f158342j;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f158342j.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f158357y = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getIntExtra("Ksnsupload_width", -1);
        mMActivity.getIntent().getIntExtra("Ksnsupload_height", -1);
        this.f158345m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158339g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158340h = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_imgurl");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f158341i = stringExtra3;
        this.f158356x = mMActivity.getIntent().getStringExtra("KsnsUpload_imgPath");
        this.f158349q = mMActivity.getIntent().getBooleanExtra("ksnsis_video", false);
        String stringExtra4 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f158343k = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f158344l = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("KContentObjDesc");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f158353u = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("KUploadProduct_UserData");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f158352t = stringExtra7;
        String stringExtra8 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.f158354v = stringExtra8;
        String stringExtra9 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        this.f158355w = stringExtra9;
        this.f158350r = mMActivity.getIntent().getIntExtra("KUploadProduct_subType", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f158358z = 1;
        } else {
            this.f158358z = 0;
        }
        String stringExtra10 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.A = stringExtra10 != null ? stringExtra10 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmotionListShareWidget");
        return false;
    }
}
