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
public class b2 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public String f158043g;

    /* renamed from: h, reason: collision with root package name */
    public String f158044h;

    /* renamed from: i, reason: collision with root package name */
    public String f158045i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f158046j;

    /* renamed from: k, reason: collision with root package name */
    public String f158047k;

    /* renamed from: l, reason: collision with root package name */
    public String f158048l;

    /* renamed from: m, reason: collision with root package name */
    public int f158049m;

    /* renamed from: n, reason: collision with root package name */
    public View f158050n;

    /* renamed from: o, reason: collision with root package name */
    public CdnImageView f158051o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f158052p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f158053q;

    /* renamed from: r, reason: collision with root package name */
    public int f158054r;

    /* renamed from: s, reason: collision with root package name */
    public String f158055s;

    /* renamed from: t, reason: collision with root package name */
    public String f158056t;

    /* renamed from: u, reason: collision with root package name */
    public String f158057u;

    /* renamed from: v, reason: collision with root package name */
    public String f158058v;

    /* renamed from: w, reason: collision with root package name */
    public String f158059w;

    /* renamed from: x, reason: collision with root package name */
    public tv0.w f158060x;

    /* renamed from: y, reason: collision with root package name */
    public int f158061y;

    /* renamed from: z, reason: collision with root package name */
    public String f158062z;

    public b2(MMActivity mMActivity) {
        super(mMActivity);
        this.f158043g = "";
        this.f158044h = "";
        this.f158045i = "";
        this.f158046j = null;
        this.f158050n = null;
        this.f158051o = null;
        this.f158052p = null;
        this.f158053q = false;
        this.f158055s = "";
        this.f158056t = "";
        this.f158057u = "";
        this.f158058v = "";
        this.f158059w = "";
        this.f158060x = null;
        this.f158061y = 1;
        this.f158062z = "";
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2w, (ViewGroup) null);
        this.f158050n = viewInflate;
        this.f158051o = (CdnImageView) viewInflate.findViewById(R.id.h9t);
        this.f158052p = (TextView) this.f158050n.findViewById(R.id.odj);
        if (this.f158053q) {
            View viewFindViewById = this.f158050n.findViewById(R.id.nh7);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/EmojiListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/EmojiListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f158050n.findViewById(R.id.nh7);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/EmojiListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/EmojiListShareWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f158052p.setText(this.f158044h);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f158045i)) {
            this.f158051o.setVisibility(0);
            this.f158051o.setUrl(this.f158045i);
        } else if (com.tencent.mm.sdk.platformtools.x8.M0(null)) {
            this.f158051o.setVisibility(8);
        } else {
            this.f158051o.setVisibility(0);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(null);
            this.f158046j = bitmapC;
            this.f158051o.setImageBitmap(bitmapC);
        }
        pw3.x0.A0(this.f158051o, mMActivity);
        View view = this.f158050n;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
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
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.b2.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        super.e();
        Bitmap bitmap = this.f158046j;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f158046j.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        MMActivity mMActivity = this.f159994d;
        this.f158060x = tv0.w.f(mMActivity.getIntent());
        mMActivity.getIntent().getIntExtra("Ksnsupload_width", -1);
        mMActivity.getIntent().getIntExtra("Ksnsupload_height", -1);
        this.f158049m = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158043g = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158044h = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_imgurl");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f158045i = stringExtra3;
        this.f158059w = mMActivity.getIntent().getStringExtra("KsnsUpload_imgPath");
        this.f158053q = mMActivity.getIntent().getBooleanExtra("ksnsis_video", false);
        String stringExtra4 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f158047k = stringExtra4;
        String stringExtra5 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f158048l = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("KContentObjDesc");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f158056t = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("KUploadProduct_UserData");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f158055s = stringExtra7;
        String stringExtra8 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.f158057u = stringExtra8;
        String stringExtra9 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        this.f158058v = stringExtra9;
        this.f158054r = mMActivity.getIntent().getIntExtra("KUploadProduct_subType", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f158061y = 1;
        } else {
            this.f158061y = 0;
        }
        String stringExtra10 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f158062z = stringExtra10 != null ? stringExtra10 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.EmojiListShareWidget");
        return false;
    }
}
