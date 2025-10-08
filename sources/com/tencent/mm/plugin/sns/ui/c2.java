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
public class c2 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public String f158252g;

    /* renamed from: h, reason: collision with root package name */
    public String f158253h;

    /* renamed from: i, reason: collision with root package name */
    public String f158254i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f158255j;

    /* renamed from: k, reason: collision with root package name */
    public String f158256k;

    /* renamed from: l, reason: collision with root package name */
    public String f158257l;

    /* renamed from: m, reason: collision with root package name */
    public int f158258m;

    /* renamed from: n, reason: collision with root package name */
    public View f158259n;

    /* renamed from: o, reason: collision with root package name */
    public CdnImageView f158260o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f158261p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f158262q;

    /* renamed from: r, reason: collision with root package name */
    public int f158263r;

    /* renamed from: s, reason: collision with root package name */
    public String f158264s;

    /* renamed from: t, reason: collision with root package name */
    public String f158265t;

    /* renamed from: u, reason: collision with root package name */
    public String f158266u;

    /* renamed from: v, reason: collision with root package name */
    public String f158267v;

    /* renamed from: w, reason: collision with root package name */
    public String f158268w;

    /* renamed from: x, reason: collision with root package name */
    public tv0.w f158269x;

    /* renamed from: y, reason: collision with root package name */
    public int f158270y;

    /* renamed from: z, reason: collision with root package name */
    public String f158271z;

    public c2(MMActivity mMActivity) {
        super(mMActivity);
        this.f158252g = "";
        this.f158253h = "";
        this.f158254i = "";
        this.f158255j = null;
        this.f158259n = null;
        this.f158260o = null;
        this.f158261p = null;
        this.f158262q = false;
        this.f158264s = "";
        this.f158265t = "";
        this.f158266u = "";
        this.f158267v = "";
        this.f158268w = "";
        this.f158269x = null;
        this.f158270y = 1;
        this.f158271z = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2w, (ViewGroup) null);
        this.f158259n = viewInflate;
        this.f158260o = (CdnImageView) viewInflate.findViewById(R.id.h9t);
        this.f158261p = (TextView) this.f158259n.findViewById(R.id.odj);
        if (this.f158262q) {
            View viewFindViewById = this.f158259n.findViewById(R.id.nh7);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/EmojiShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/EmojiShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f158259n.findViewById(R.id.nh7);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/EmojiShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/EmojiShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f158261p.setText(this.f158253h);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f158254i)) {
            this.f158260o.setVisibility(0);
            this.f158260o.setUrl(this.f158254i);
        } else if (com.tencent.mm.sdk.platformtools.x8.M0(null)) {
            this.f158260o.setVisibility(8);
        } else {
            this.f158260o.setVisibility(0);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(null);
            this.f158255j = bitmapC;
            this.f158260o.setImageBitmap(bitmapC);
        }
        pw3.x0.A0(this.f158260o, mMActivity);
        View view = this.f158259n;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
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
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.c2.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        super.e();
        Bitmap bitmap = this.f158255j;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f158255j.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f158269x = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getIntExtra("Ksnsupload_width", -1);
        mMActivity.getIntent().getIntExtra("Ksnsupload_height", -1);
        this.f158258m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158252g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158253h = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_imgurl");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f158254i = stringExtra3;
        this.f158268w = mMActivity.getIntent().getStringExtra("KsnsUpload_imgPath");
        this.f158262q = mMActivity.getIntent().getBooleanExtra("ksnsis_video", false);
        String stringExtra4 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f158256k = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f158257l = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("KContentObjDesc");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f158265t = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("KUploadProduct_UserData");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f158264s = stringExtra7;
        String stringExtra8 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.f158266u = stringExtra8;
        String stringExtra9 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        this.f158267v = stringExtra9;
        this.f158263r = mMActivity.getIntent().getIntExtra("KUploadProduct_subType", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f158270y = 1;
        } else {
            this.f158270y = 0;
        }
        String stringExtra10 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f158271z = stringExtra10 != null ? stringExtra10 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmojiShareWidget");
        return false;
    }
}
