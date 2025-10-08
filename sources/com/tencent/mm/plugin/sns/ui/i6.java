package com.tencent.mm.plugin.sns.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SightSendResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.SecondCutShareSnsStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsBeforePostImageInfoStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsVideoPublishLogStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.e74;
import wq4.i24;

/* loaded from: classes4.dex */
public class i6 extends n1 implements r04.a, s4 {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public Pair E;
    public Bitmap F;
    public boolean G;
    public boolean H;
    public final r04.b I;

    /* renamed from: J */
    public com.tencent.mm.ui.widget.dialog.r3 f158750J;
    public int K;
    public String L;
    public lf0.g M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public String R;
    public m9 S;
    public sy3.h T;
    public View U;
    public TextView V;
    public uy3.j W;
    public final IListener X;
    public com.tencent.mm.plugin.sns.model.h8 Y;
    public String Z;

    /* renamed from: a0 */
    public ProgressDialog f158751a0;

    /* renamed from: b0 */
    public int f158752b0;

    /* renamed from: c0 */
    public int f158753c0;

    /* renamed from: d0 */
    public nn5.i f158754d0;

    /* renamed from: e0 */
    public String f158755e0;

    /* renamed from: f0 */
    public List f158756f0;

    /* renamed from: g */
    public View f158757g;

    /* renamed from: g0 */
    public i24 f158758g0;

    /* renamed from: h */
    public SightPlayImageView f158759h;

    /* renamed from: h0 */
    public LinkedList f158760h0;

    /* renamed from: i */
    public ImageView f158761i;

    /* renamed from: i0 */
    public int f158762i0;

    /* renamed from: j */
    public String f158763j;

    /* renamed from: j0 */
    public boolean f158764j0;

    /* renamed from: k */
    public String f158765k;

    /* renamed from: k0 */
    public List f158766k0;

    /* renamed from: l */
    public String f158767l;

    /* renamed from: l0 */
    public PInt f158768l0;

    /* renamed from: m */
    public boolean f158769m;

    /* renamed from: m0 */
    public String f158770m0;

    /* renamed from: n */
    public int f158771n;

    /* renamed from: n0 */
    public int f158772n0;

    /* renamed from: o */
    public tv0.w f158773o;

    /* renamed from: o0 */
    public int f158774o0;

    /* renamed from: p */
    public e74 f158775p;

    /* renamed from: p0 */
    public final Runnable f158776p0;

    /* renamed from: q */
    public String f158777q;

    /* renamed from: q0 */
    public final Runnable f158778q0;

    /* renamed from: r */
    public String f158779r;

    /* renamed from: s */
    public String f158780s;

    /* renamed from: t */
    public String f158781t;

    /* renamed from: u */
    public boolean f158782u;

    /* renamed from: v */
    public boolean f158783v;

    /* renamed from: w */
    public WXMediaMessage f158784w;

    /* renamed from: x */
    public String f158785x;

    /* renamed from: y */
    public String f158786y;

    /* renamed from: z */
    public boolean f158787z;

    public i6(MMActivity mMActivity) {
        super(mMActivity);
        this.f158757g = null;
        this.f158761i = null;
        this.f158763j = "";
        this.f158765k = "";
        this.f158767l = "";
        this.f158769m = false;
        this.f158773o = null;
        this.f158775p = new e74();
        this.f158782u = false;
        this.f158783v = false;
        this.f158784w = null;
        this.f158787z = false;
        this.A = false;
        this.B = 0;
        new fo.d();
        this.C = 0;
        this.D = 0;
        this.E = null;
        this.F = null;
        this.G = false;
        this.H = false;
        this.K = 1;
        this.L = "";
        this.N = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = "";
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.X = new IListener<SightSendResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.NewSightWidget$3
            {
                this.__eventId = 2027183784;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSightWidget$3");
                SightSendResultEvent sightSendResultEvent = (SightSendResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSightWidget$3");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "on sight send result callback, type %d", Integer.valueOf(sightSendResultEvent.f52125g.f214020a));
                dl.ru ruVar = sightSendResultEvent.f52125g;
                if (ruVar.f214020a == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "come event done", null);
                    SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    i6 i6Var = this.f156671d;
                    i6Var.f158765k = null;
                    SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    i6Var.f158767l = null;
                    SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    ProgressDialog progressDialog = i6Var.f158751a0;
                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    if (progressDialog != null) {
                        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                        ProgressDialog progressDialog2 = i6Var.f158751a0;
                        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                        progressDialog2.dismiss();
                    }
                    if (ruVar.f214021b && i6Var.Y != null) {
                        i6.r(i6Var);
                    }
                    Boolean boolValueOf = Boolean.valueOf(ruVar.f214021b);
                    Long lValueOf = Long.valueOf(com.tencent.mm.vfs.w6.l(null));
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    String str = i6Var.f158767l;
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "mux finish %B videoPath %s %d md5 %s", boolValueOf, null, lValueOf, str);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSightWidget$3");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.NewSightWidget$3");
                return false;
            }
        };
        this.Y = null;
        this.Z = "";
        this.f158751a0 = null;
        this.f158776p0 = new s6(this);
        this.f158778q0 = new u6(this);
        this.I = new r04.b(mMActivity, this);
    }

    public static /* synthetic */ String o(i6 i6Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        String str = i6Var.R;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return str;
    }

    public static /* synthetic */ boolean p(i6 i6Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        i6Var.f158769m = z16;
        SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return z16;
    }

    public static void q(i6 i6Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        i6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateFakeViewError", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        if (i6Var.f158769m) {
            SnsMethodCalculate.markEndTimeMs("updateFakeViewError", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "updateFakeViewError ", null);
            View view = i6Var.U;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/NewSightWidget", "updateFakeViewError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/NewSightWidget", "updateFakeViewError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MMActivity mMActivity = i6Var.f159994d;
            if (mMActivity instanceof SnsUploadUI) {
                mMActivity.enableOptionMenu(false);
            }
            SnsMethodCalculate.markEndTimeMs("updateFakeViewError", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public static void r(i6 i6Var) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        i6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        com.tencent.mm.plugin.sns.model.h8 h8Var = i6Var.Y;
        if (h8Var == null) {
            SnsMethodCalculate.markEndTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        } else {
            int i16 = h8Var.i();
            String strJ = com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", i16);
            pq3.g3 g3Var = pq3.g3.f329942a;
            i24 i24Var = i6Var.f158758g0;
            MMActivity mMActivity = i6Var.f159994d;
            g3Var.n(strJ, i24Var, mMActivity.getIntent(), i6Var.f158782u && i6Var.f158777q.equals("wxa5e0de08d96cc09d"));
            if (i6Var.f158782u && i6Var.f158777q.equals("wxa5e0de08d96cc09d")) {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.U = i16;
            }
            ProgressDialog progressDialog = i6Var.f158751a0;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "commitDone", null);
            SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
            dl.ru ruVar = sightSendResultEvent.f52125g;
            ruVar.f214020a = 0;
            ruVar.f214021b = true;
            sightSendResultEvent.e();
            i6Var.f158769m = true;
            tv0.w wVar = i6Var.f158773o;
            if (wVar != null) {
                wVar.a(i16);
                com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(i6Var.f158773o);
            }
            com.tencent.mm.plugin.sns.model.l4.cb().a();
            if (mMActivity.getIntent() != null && mMActivity.getIntent().getBooleanExtra("K_go_to_SnsTimeLineUI", false)) {
                r90.o4 o4Var = new r90.o4();
                o4Var.f343512g = false;
                o4Var.f343506a = true;
                ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).ya(mMActivity, null, 7, o4Var);
            }
            mMActivity.setResult(-1, new Intent());
            mMActivity.finish();
            com.tencent.mm.plugin.sns.model.l4.Vc().d();
            SnsMethodCalculate.markEndTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        }
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void A() {
        SnsMethodCalculate.markStartTimeMs("showPreviewView", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        Bitmap bitmap = this.F;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f158759h.setImageBitmap(this.F);
            this.f158759h.d(((Integer) this.E.first).intValue(), ((Integer) this.E.second).intValue());
        }
        SnsMethodCalculate.markEndTimeMs("showPreviewView", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void B() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("showSightCapture", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        this.f158761i.setVisibility(8);
        this.f158759h.o();
        SightPlayImageView sightPlayImageView = this.f158759h;
        MMActivity mMActivity = this.f159994d;
        sightPlayImageView.d(is4.a.b(mMActivity, 100), is4.a.b(mMActivity, 100));
        this.f158759h.setBackgroundResource(R.color.a6n);
        this.f158759h.setImageResource(R.raw.album_post_add_picture_btn);
        SightPlayImageView sightPlayImageView2 = this.f158759h;
        sightPlayImageView2.setContentDescription(sightPlayImageView2.getContext().getString(R.string.j8x));
        int iB = (is4.a.b(mMActivity, 100) * 35) / 100;
        this.f158759h.setPadding(iB, iB, iB, iB);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true)) {
            kk3.c0 c0Var = kk3.c0.f290904a;
            c0Var.l(this.f158765k);
            c0Var.l(this.f158763j);
        }
        SnsMethodCalculate.markEndTimeMs("showSightCapture", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.s4
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        if (obj instanceof e80.g1) {
            e80.g1 g1Var = (e80.g1) obj;
            if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
                e74 e74Var = new e74();
                e74Var.f397992e = true;
                e74Var.f397991d = false;
                e80.f1 f1VarA = g1Var.a();
                com.tencent.mm.plugin.sns.model.g6 g6Var = com.tencent.mm.plugin.sns.model.g6.f154420a;
                String str = f1VarA.f219648b;
                Bundle bundle = g1Var.f219662e;
                g6Var.c(str, bundle, "key_edit_safe_strategy_emotion_info_list");
                boolean z16 = f1VarA.f219647a == e80.h1.f219668d;
                MMActivity mMActivity = this.f159994d;
                if (z16) {
                    String strR = com.tencent.mm.vfs.w6.r(f1VarA.f219648b);
                    String str2 = f1VarA.f219648b;
                    SightCaptureResult sightCaptureResult = new SightCaptureResult(true, str2, f1VarA.f219649c, strR, gg5.y.c(str2), (int) (f1VarA.f219650d / 1000), e74Var);
                    mMActivity.getIntent().putExtra("key_extra_data", bundle);
                    s(sightCaptureResult);
                } else {
                    String str3 = f1VarA.f219648b;
                    this.A = true;
                    mMActivity.getIntent().putExtra("KSightDeleted", this.A);
                    if (mMActivity instanceof SnsUploadUI) {
                        SnsUploadUI snsUploadUI = (SnsUploadUI) mMActivity;
                        snsUploadUI.j7(str3, true, 0, null, null, this.f158771n, null);
                        snsUploadUI.e7(null);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v29 */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = View.inflate(mMActivity, R.layout.d30, null);
        this.f158757g = viewInflate;
        this.f158759h = (SightPlayImageView) viewInflate.findViewById(R.id.o70);
        this.f158761i = (ImageView) this.f158757g.findViewById(R.id.nhn);
        this.U = this.f158757g.findViewById(R.id.otr);
        this.V = (TextView) this.f158757g.findViewById(R.id.dqa);
        mMActivity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.D = is4.a.b(mMActivity, 100);
        this.C = is4.a.b(mMActivity, 100);
        SnsMethodCalculate.markStartTimeMs("loadThumbBitmap", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        if (!TextUtils.isEmpty(this.f158763j) && com.tencent.mm.vfs.w6.k(this.f158763j)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "getBitmapNative thumbPath:%s", this.f158763j);
            this.F = com.tencent.mm.sdk.platformtools.x.d0(this.f158763j);
            y("isPreviewExit", 1);
        }
        if (this.F == null) {
            y("isPreviewExit", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "getVideoThumb videoPath:%s", this.f158765k);
            this.F = s63.d.p(this.f158765k);
        }
        Bitmap bitmap = this.F;
        if (bitmap != null) {
            this.D = bitmap.getHeight();
            int width = this.F.getWidth();
            this.C = width;
            Bitmap bitmap2 = this.F;
            int i16 = this.D;
            boolean z16 = ew3.a.f224402a;
            SnsMethodCalculate.markStartTimeMs("isBitmapBlack", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            int i17 = width / 4;
            int i18 = i16 / 4;
            str = "initView";
            int i19 = i16 / 3;
            str2 = "isPreviewExit";
            int i26 = width / 3;
            ?? r16 = (bitmap2.getPixel(i17, i18) == -16777216 && bitmap2.getPixel(i17, i19) == -16777216 && bitmap2.getPixel(i26, i19) == -16777216 && bitmap2.getPixel(i26, i18) == -16777216 && bitmap2.getPixel(width / 2, i16 / 2) == -16777216) ? 1 : 0;
            SnsMethodCalculate.markEndTimeMs("isBitmapBlack", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            y("isPreviewBlack", Integer.valueOf((int) r16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "isPreviewBitmapBlack:%b", Boolean.valueOf((boolean) r16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "mSightHeight:%s", Integer.valueOf(this.D));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "mSightWidth:%s", Integer.valueOf(this.C));
        } else {
            str = "initView";
            str2 = "isPreviewExit";
        }
        SnsMethodCalculate.markEndTimeMs("loadThumbBitmap", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        this.E = tv0.y.j(this.C, this.D, mMActivity, false);
        Pair pair = this.E;
        Object obj = pair.first;
        Object obj2 = pair.second;
        A();
        this.f158759h.setScaleType(y45.i2.CENTER_CROP);
        this.f158759h.P = true;
        this.V.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.i6$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i6 i6Var = this.f158789d;
                i6Var.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$initView$0", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/NewSightWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", i6Var, array);
                i6Var.z();
                ie0.a.h(i6Var, "com/tencent/mm/plugin/sns/ui/NewSightWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$initView$0", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            }
        });
        this.f158759h.setOnClickListener(new o6(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "videoPath " + this.f158765k + " thumbPath " + this.f158763j + " " + com.tencent.mm.vfs.w6.l(this.f158765k) + " " + com.tencent.mm.vfs.w6.l(this.f158763j), null);
        if (com.tencent.mm.vfs.w6.k(this.f158765k)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "videopath exist videopath %s md5 %s", this.f158765k, this.f158767l);
        }
        SnsMethodCalculate.markStartTimeMs("reportSecondCupJson", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        lf0.g gVar = this.M;
        if (gVar != null) {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setSighWidgetJson", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            int iOptInt = gVar.optInt(WxaLiteAppInfo.KEY_PAGE);
            try {
                l0Var.V.f57249d = Long.parseLong(gVar.optString("from"));
            } catch (NumberFormatException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsReportHelper", "SecondCut set report shareType error", null);
            }
            SecondCutShareSnsStruct secondCutShareSnsStruct = l0Var.V;
            secondCutShareSnsStruct.f57253h = iOptInt;
            secondCutShareSnsStruct.f57254i = gVar.optInt(str2);
            l0Var.V.f57255j = gVar.optInt("isPreviewBlack");
            SnsMethodCalculate.markEndTimeMs("setSighWidgetJson", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            this.M = null;
        }
        SnsMethodCalculate.markEndTimeMs("reportSecondCupJson", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        View view = this.f158757g;
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x038f  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r30, int r31, nn5.i r32, java.lang.String r33, java.util.List r34, wq4.i24 r35, java.util.LinkedList r36, int r37, boolean r38, java.util.List r39, com.tencent.mm.pointers.PInt r40, java.lang.String r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.i6.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleExitAndNeedSave", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "handleExitAndNeedSave >> isNeedSave: %b, backgroundRemuxWorkId: %s", Boolean.valueOf(z16), this.R);
        if (!this.R.isEmpty()) {
            if (this.P) {
                if (z16) {
                    ((js0.g8) ((zj0.o0) bv4.n0.c(zj0.o0.class))).ga(this.R, 6);
                } else {
                    ((js0.g8) ((zj0.o0) bv4.n0.c(zj0.o0.class))).ga(this.R, 5);
                }
            } else if (z16) {
                ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).ga(this.R, 6);
            } else {
                ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).ga(this.R, 5);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleExitAndNeedSave", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        super.e();
        ProgressDialog progressDialog = this.f158751a0;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.X.dead();
        if (pw3.x0.f(null)) {
            throw null;
        }
        r04.b bVar = this.I;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFakeVLogHelper", "release", null);
        xh3.e.f423829a.c(7, bVar);
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        w(false);
        m9 m9Var = this.S;
        if (m9Var != null) {
            m9Var.d();
            this.S = null;
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        boolean z16 = !this.A;
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0474 A[Catch: f -> 0x0477, TRY_LEAVE, TryCatch #1 {f -> 0x0477, blocks: (B:257:0x0453, B:259:0x0460, B:261:0x0466, B:262:0x0470, B:264:0x0474), top: B:290:0x0453 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x034c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 1341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.i6.i(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException, IOException {
        int intExtra;
        Bitmap frameAtTime;
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        if (i16 != 13 || intent == null) {
            intExtra = i16;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "onActivityResult from AlbumRecordContainer", null);
            intExtra = intent.getIntExtra("intent_request_code", -1);
        }
        MMActivity mMActivity = this.f159994d;
        if (intExtra == 9) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "onActivityResult: CONTEXT_MENU_IMAGE_FROM_MMGALLERY", null);
            if (intent.hasExtra("key_video_template_info")) {
                mMActivity.getIntent().putExtra("KSnsVideoTempalteInfo", intent.getByteArrayExtra("key_video_template_info"));
            }
            Bundle bundleExtra = intent.getBundleExtra("key_extra_data");
            if (bundleExtra != null && bundleExtra.getByteArray("key_bg_generate_pb") != null && bundleExtra.getByteArray("key_bg_generate_extra_config") != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "goto vlog mode", null);
                mMActivity.getIntent().getExtras().clear();
                mMActivity.getIntent().putExtra("Kis_take_photo", false);
                mMActivity.getIntent().putExtra("KSnsPostManu", true);
                mMActivity.getIntent().putExtra("Ksnsupload_type", 14);
                mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                kk3.u0.f291005a.b(mMActivity.getIntent(), intent);
                ((SnsUploadUI) mMActivity).e7(null);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                return true;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
            if ((stringArrayListExtra != null && stringArrayListExtra.size() > 0) || !com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("K_SEGMENTVIDEOPATH"))) {
                this.A = false;
                mMActivity.getIntent().putExtra("KSightDeleted", this.A);
                String stringExtra = (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) ? intent.getStringExtra("K_SEGMENTVIDEOPATH") : stringArrayListExtra.get(0);
                mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                mMActivity.getIntent().putExtra("Kis_from_sns_drafg_stg", false);
                String stringExtra2 = intent.getStringExtra("KSEGMENTVIDEOTHUMBPATH");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) || !com.tencent.mm.vfs.w6.k(stringExtra2)) {
                    String str3 = com.tencent.mm.plugin.sns.model.l4.ma() + com.tencent.mm.vfs.w6.q(stringExtra);
                    fo.d dVar = new fo.d();
                    try {
                        try {
                            dVar.setDataSource(stringExtra);
                            je0.a aVar = new je0.a();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            aVar.c(0L);
                            ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/sns/ui/NewSightWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                            je0.c.f279565a.set(aVar);
                            long jLongValue = ((Long) aVar.a(0)).longValue();
                            je0.c.a();
                            frameAtTime = dVar.getFrameAtTime(jLongValue);
                            ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/sns/ui/NewSightWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "savebitmap error %s", e16.getMessage());
                        }
                        if (frameAtTime == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "get bitmap error", null);
                            try {
                                dVar.release();
                            } catch (Exception unused) {
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "getBitmap1 %d %d", Integer.valueOf(frameAtTime.getWidth()), Integer.valueOf(frameAtTime.getHeight()));
                            com.tencent.mm.sdk.platformtools.x.z0(frameAtTime, 80, Bitmap.CompressFormat.JPEG, str3, true);
                            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str3);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "getBitmap2 %d %d", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
                            try {
                                dVar.release();
                            } catch (Exception unused2) {
                            }
                            stringExtra2 = str3;
                        }
                    } catch (Throwable th6) {
                        try {
                            dVar.release();
                        } catch (Exception unused3) {
                        }
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                        throw th6;
                    }
                }
                this.f158767l = com.tencent.mm.vfs.w6.q(stringExtra);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "video path %s thumb path %s and %s %s ", stringExtra, stringExtra2, Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra)), Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra2)));
                com.tencent.mm.plugin.sns.model.g6.f154420a.c(stringExtra, intent.getBundleExtra("key_extra_data"), "key_edit_safe_strategy_emotion_info_list");
                if (mMActivity instanceof SnsUploadUI) {
                    SnsUploadUI snsUploadUI = (SnsUploadUI) mMActivity;
                    snsUploadUI.k7(stringExtra, stringExtra2, this.f158767l, null, false, false);
                    snsUploadUI.e7(null);
                }
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                return true;
            }
            SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
            if (sightCaptureResult != null && !sightCaptureResult.f140004e) {
                s(sightCaptureResult);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                return true;
            }
            this.A = true;
            mMActivity.getIntent().putExtra("KSightDeleted", this.A);
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
            if ((stringArrayListExtra2 == null || stringArrayListExtra2.isEmpty()) && (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "no image selected", null);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                return false;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = stringArrayListExtra2.iterator();
            while (it.hasNext()) {
                it.next();
            }
            boolean booleanExtra = intent.getBooleanExtra("isTakePhoto", false);
            int intExtra2 = intent.getIntExtra("CropImage_filterId", 0);
            if (mMActivity instanceof SnsUploadUI) {
                SnsUploadUI snsUploadUI2 = (SnsUploadUI) mMActivity;
                snsUploadUI2.j7(null, booleanExtra, intExtra2, stringArrayListExtra2, arrayList, this.f158771n, parcelableArrayListExtra);
                snsUploadUI2.e7(null);
            }
        } else if (intExtra == 11) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "onActivityResult: MMSIGHT_CAPTURE", null);
            SightCaptureResult sightCaptureResult2 = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
            if (sightCaptureResult2 != null) {
                if (!sightCaptureResult2.f140004e) {
                    mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                    s(sightCaptureResult2);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    return true;
                }
                this.A = true;
                mMActivity.getIntent().putExtra("KSightDeleted", this.A);
                int intExtra3 = intent.getIntExtra("CropImage_filterId", 0);
                String str4 = sightCaptureResult2.f140012p;
                if (mMActivity instanceof SnsUploadUI) {
                    SnsUploadUI snsUploadUI3 = (SnsUploadUI) mMActivity;
                    snsUploadUI3.j7(str4, true, intExtra3, null, null, this.f158771n, null);
                    snsUploadUI3.e7(null);
                }
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                return true;
            }
        } else if (intExtra == 12) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "onActivityResult: PREVIEW_NEW_SIGHT", null);
            if (intent != null) {
                com.tencent.mm.plugin.sns.statistics.p0 p0Var = com.tencent.mm.plugin.sns.statistics.p0.f155223a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("updateEditPagePlayStopTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoPublishReporter", "sessionId: " + com.tencent.mm.plugin.sns.statistics.p0.f155224b + ", startPlayTimeStamp: " + com.tencent.mm.plugin.sns.statistics.p0.f155229g + ", stopTimeStamp: " + jCurrentTimeMillis, null);
                long j16 = com.tencent.mm.plugin.sns.statistics.p0.f155229g;
                if (j16 == 0 || jCurrentTimeMillis == 0) {
                    str = "onActivityResult";
                    str2 = "com.tencent.mm.plugin.sns.ui.NewSightWidget";
                } else {
                    long j17 = jCurrentTimeMillis - j16;
                    SnsMethodCalculate.markStartTimeMs("updateEditPagePlayTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                    SnsVideoPublishLogStruct snsVideoPublishLogStruct = com.tencent.mm.plugin.sns.statistics.p0.f155225c;
                    long j18 = snsVideoPublishLogStruct.f57879j;
                    str = "onActivityResult";
                    str2 = "com.tencent.mm.plugin.sns.ui.NewSightWidget";
                    snsVideoPublishLogStruct.f57879j = j18 + j17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoPublishReporter", "updateEditPagePlayTime >> sessionId: " + com.tencent.mm.plugin.sns.statistics.p0.f155225c.f57873d + ", time: " + j17 + ", lastPlayTime: " + j18 + ", currentTime: " + com.tencent.mm.plugin.sns.statistics.p0.f155225c.f57879j, null);
                    SnsMethodCalculate.markEndTimeMs("updateEditPagePlayTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                    com.tencent.mm.plugin.sns.statistics.p0.f155229g = 0L;
                }
                SnsMethodCalculate.markEndTimeMs("updateEditPagePlayStopTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
                this.A = intent.getBooleanExtra("sns_update_preview_video_del", false);
                mMActivity.getIntent().putExtra("KSightDeleted", this.A);
                if (!this.A) {
                    String str5 = str;
                    String str6 = str2;
                    boolean z16 = this.U.getVisibility() != 0;
                    SnsMethodCalculate.markEndTimeMs(str5, str6);
                    return z16;
                }
                r04.b bVar = this.I;
                bVar.getClass();
                SnsMethodCalculate.markStartTimeMs("cancelAndDelete", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFakeVLogHelper", "cancelAndDelete", null);
                xh3.e.f423829a.c(7, bVar);
                if (!TextUtils.isEmpty(bVar.f341324d)) {
                    xh3.n nVar = xh3.n.f423880a;
                    String taskId = bVar.f341324d;
                    kotlin.jvm.internal.o.g(taskId, "taskId");
                    xh3.h hVar = xh3.n.f423881b;
                    hVar.getClass();
                    hVar.f423863d.delete(xh3.h.f423862f, "taskId=?", new String[]{taskId});
                }
                SnsMethodCalculate.markEndTimeMs("cancelAndDelete", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
                B();
                w(true);
                m9 m9Var = this.S;
                if (m9Var != null) {
                    m9Var.c(this.R);
                    this.R = "";
                    this.O = false;
                    p0Var.d(false);
                    if (this.U.getVisibility() == 0) {
                        View view = this.U;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/NewSightWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/NewSightWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        return false;
    }

    public final void s(SightCaptureResult sightCaptureResult) {
        SnsMethodCalculate.markStartTimeMs("captureVideo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        this.A = false;
        MMActivity mMActivity = this.f159994d;
        mMActivity.getIntent().putExtra("KSightDeleted", this.A);
        if (mMActivity instanceof SnsUploadUI) {
            ((SnsUploadUI) mMActivity).h7(sightCaptureResult);
        }
        SnsMethodCalculate.markEndTimeMs("captureVideo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public void t() {
        SnsMethodCalculate.markStartTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        x(1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, pw3.x0.l(), Long.valueOf(nt0.kc.c()));
        SightParams sightParams = new SightParams(2, 0);
        String strK = s63.d.k(aw0.m2.fa().da());
        String strM = s63.d.m(strK);
        com.tencent.mm.plugin.sns.statistics.k kVar = com.tencent.mm.plugin.sns.statistics.k.f155107a;
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderB = kVar.b(strK, strM, videoTransPara, videoTransPara.f66757h * 1000, 49);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ignore_remux_without_edit, false)) {
            recordConfigProviderB.f146455d = 2;
        }
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 7;
        recordConfigProviderB.I = videoCaptureReportInfo;
        e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
        ((d80.d2) w0Var).aa(this.f159994d, recordConfigProviderB, new l6(this));
        SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void u() {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("openGallery", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        String strE = com.tencent.mm.sdk.platformtools.a3.e();
        MMActivity mMActivity = this.f159994d;
        String string = mMActivity.getSharedPreferences(strE, 0).getString("gallery", "1");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 2, pw3.x0.l(), Long.valueOf(nt0.kc.c()));
        if (string.equalsIgnoreCase("0")) {
            com.tencent.mm.pluginsdk.ui.tools.g7.c(mMActivity, 2, 1, 0, 1, SnsTimeLineUI.x7(), null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
            intent.putExtra("key_can_select_video_and_pic", !(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false)));
            intent.putExtra("key_check_third_party_video", true);
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            if (ps0.o.f330478a.h()) {
                intent.putExtra("key_sns_publish_template", true);
                iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
            } else {
                iSa = 9;
            }
            intent.putExtra("Gallery_LivePhoto_Need_Query", fz3.e.f234392a.a());
            intent.putExtra("key_can_select_video_and_pic", false);
            com.tencent.mm.pluginsdk.ui.tools.g7.c(this.f159994d, 9, iSa, 4, 3, SnsTimeLineUI.x7(), intent);
        }
        x(2);
        SnsMethodCalculate.markEndTimeMs("openGallery", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void v() {
        SnsMethodCalculate.markStartTimeMs("replaceBackgroundInfo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        if (!this.O || this.f158769m) {
            SnsMethodCalculate.markEndTimeMs("replaceBackgroundInfo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            return;
        }
        this.f158767l = com.tencent.mm.vfs.w6.q(this.f158765k);
        this.O = false;
        MMActivity mMActivity = this.f159994d;
        mMActivity.getIntent().putExtra("KSightThumbPath", this.f158763j);
        mMActivity.getIntent().putExtra("KSightPath", this.f158765k);
        mMActivity.getIntent().putExtra("sight_md5", this.f158767l);
        mMActivity.getIntent().getBundleExtra("key_extra_data").putBoolean("key_is_background_video", false);
        SnsMethodCalculate.markEndTimeMs("replaceBackgroundInfo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void w(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("resetStatus", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        this.f158765k = "";
        this.f158763j = "";
        this.A = z16;
        MMActivity mMActivity = this.f159994d;
        if (z16) {
            mMActivity.getIntent().putExtra("KSightThumbPath", this.f158763j);
            mMActivity.getIntent().putExtra("KSightPath", this.f158765k);
        }
        mMActivity.getIntent().putExtra("KSightDeleted", this.A);
        if (pw3.x0.f(this.F)) {
            this.F.recycle();
            this.F = null;
        }
        if (z16 && (mMActivity instanceof SnsSpringUploadUI)) {
            mMActivity.getIntent().putExtra("Ksnsupload_type", 0);
            ((SnsUploadUI) mMActivity).e7(null);
        }
        SnsMethodCalculate.markEndTimeMs("resetStatus", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void x(int i16) {
        SnsMethodCalculate.markStartTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        SnsBeforePostImageInfoStruct snsBeforePostImageInfoStruct = new SnsBeforePostImageInfoStruct();
        snsBeforePostImageInfoStruct.f57546f = snsBeforePostImageInfoStruct.i();
        snsBeforePostImageInfoStruct.f57544d = i16;
        snsBeforePostImageInfoStruct.f57545e = snsBeforePostImageInfoStruct.b("SessionId", this.f158781t, true);
        snsBeforePostImageInfoStruct.k();
        SnsMethodCalculate.markEndTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void y(String str, Object obj) {
        SnsMethodCalculate.markStartTimeMs("setReportValueToSecondCut", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        lf0.g gVar = this.M;
        if (gVar != null) {
            try {
                gVar.s(str, obj);
            } catch (lf0.f unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "put SecondCut JSON Error", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setReportValueToSecondCut", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }

    public final void z() {
        SnsMethodCalculate.markStartTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "showAddPicDialog: ", null);
        try {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f159994d, 1, false);
            i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.sns.ui.i6$$c
                @Override // tw4.o4
                public final void onCreateMMMenu(tw4.g4 g4Var) {
                    i6 i6Var = this.f158790d;
                    i6Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$showAddPicDialog$1", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    boolean z16 = yy0.o1.f440449a;
                    MMActivity mMActivity = i6Var.f159994d;
                    g4Var.f(0, mMActivity.getString(R.string.u4));
                    g4Var.f(1, mMActivity.getString(R.string.uc));
                    SnsMethodCalculate.markEndTimeMs("lambda$showAddPicDialog$1", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                }
            };
            i1Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.sns.ui.i6$$d
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    i6 i6Var = this.f158791d;
                    i6Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$showAddPicDialog$2", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                    int itemId = menuItem.getItemId();
                    if (itemId == 0) {
                        i6Var.t();
                    } else if (itemId == 1) {
                        i6Var.u();
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$showAddPicDialog$2", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                }
            };
            i1Var.u();
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
    }
}
