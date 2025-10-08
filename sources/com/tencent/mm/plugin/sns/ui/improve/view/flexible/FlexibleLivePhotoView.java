package com.tencent.mm.plugin.sns.ui.improve.view.flexible;

import a14.b;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import br.u;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsInfoFlip;
import com.tencent.mm.plugin.sns.ui.gi;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.r4;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.nk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import nz3.p;
import ph5.c1;
import pw3.x0;
import rd5.t0;
import ty3.k;
import tz3.e;
import tz3.f;
import tz3.l;
import tz3.q;
import tz3.v0;
import tz3.w0;
import vj.w7;
import wq4.nu2;
import wq4.q84;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\b\u0016\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB%\b\u0016\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000e\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleLivePhotoView;", "Landroid/widget/RelativeLayout;", "", "visibility", "Loh5/f0;", "setDefaultLivePhotoPlayTagVisibility", "Lcom/tencent/mm/ui/base/MultiTouchImageView;", "getThumbImageView", "Landroid/view/View;", "getScaleMediaParent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tz3/f", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FlexibleLivePhotoView extends RelativeLayout {
    public static final /* synthetic */ int F = 0;
    public int A;
    public boolean B;
    public long C;
    public final boolean D;
    public final w0 E;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f159279d;

    /* renamed from: e, reason: collision with root package name */
    public final MultiTouchImageView f159280e;

    /* renamed from: f, reason: collision with root package name */
    public final View f159281f;

    /* renamed from: g, reason: collision with root package name */
    public final FlexibleVideoView f159282g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f159283h;

    /* renamed from: i, reason: collision with root package name */
    public final View f159284i;

    /* renamed from: m, reason: collision with root package name */
    public final v0 f159285m;

    /* renamed from: n, reason: collision with root package name */
    public final q84 f159286n;

    /* renamed from: o, reason: collision with root package name */
    public final int f159287o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f159288p;

    /* renamed from: q, reason: collision with root package name */
    public final int f159289q;

    /* renamed from: r, reason: collision with root package name */
    public final w6 f159290r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f159291s;

    /* renamed from: t, reason: collision with root package name */
    public final p f159292t;

    /* renamed from: u, reason: collision with root package name */
    public final int f159293u;

    /* renamed from: v, reason: collision with root package name */
    public final b f159294v;

    /* renamed from: w, reason: collision with root package name */
    public f f159295w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f159296x;

    /* renamed from: y, reason: collision with root package name */
    public int f159297y;

    /* renamed from: z, reason: collision with root package name */
    public int f159298z;

    public FlexibleLivePhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f159287o = -1;
        this.f159289q = -1;
        this.f159293u = -1;
        this.f159295w = f.f368340d;
        ad.b(getContext()).inflate(R.layout.dug, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.rpg);
        o.f(viewFindViewById, "findViewById(...)");
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) viewFindViewById;
        this.f159280e = multiTouchImageView;
        multiTouchImageView.setCustomScaleType(ImageView.ScaleType.FIT_CENTER);
        View viewFindViewById2 = findViewById(R.id.rph);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f159281f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rpf);
        o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3;
        this.f159283h = viewGroup;
        viewGroup.setOnClickListener(new e(this));
        ((u) ((w7) n0.c(w7.class))).aa(viewGroup);
        View viewFindViewById4 = findViewById(R.id.rpi);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159279d = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpj);
        o.f(viewFindViewById5, "findViewById(...)");
        FlexibleVideoView flexibleVideoView = (FlexibleVideoView) viewFindViewById5;
        this.f159282g = flexibleVideoView;
        flexibleVideoView.getVideoContainer().setAlpha(0.0f);
        View viewFindViewById6 = findViewById(R.id.t66);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f159284i = viewFindViewById6;
    }

    public static final /* synthetic */ View a(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getImageLoadProgressBar$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        View view = flexibleLivePhotoView.f159281f;
        SnsMethodCalculate.markEndTimeMs("access$getImageLoadProgressBar$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return view;
    }

    public static final /* synthetic */ q84 b(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getMediaObj$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        q84 q84Var = flexibleLivePhotoView.f159286n;
        SnsMethodCalculate.markEndTimeMs("access$getMediaObj$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return q84Var;
    }

    public static final /* synthetic */ int c(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getPosition$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        int i16 = flexibleLivePhotoView.f159287o;
        SnsMethodCalculate.markEndTimeMs("access$getPosition$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return i16;
    }

    public static final /* synthetic */ v0 d(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getSnsInfoFlipCallback$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        v0 v0Var = flexibleLivePhotoView.f159285m;
        SnsMethodCalculate.markEndTimeMs("access$getSnsInfoFlipCallback$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return v0Var;
    }

    public static final /* synthetic */ MultiTouchImageView e(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getThumbImageView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        MultiTouchImageView multiTouchImageView = flexibleLivePhotoView.f159280e;
        SnsMethodCalculate.markEndTimeMs("access$getThumbImageView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return multiTouchImageView;
    }

    public static final /* synthetic */ ImageView f(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getThumbLoadingView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        ImageView imageView = flexibleLivePhotoView.f159279d;
        SnsMethodCalculate.markEndTimeMs("access$getThumbLoadingView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return imageView;
    }

    public static final /* synthetic */ FlexibleVideoView g(FlexibleLivePhotoView flexibleLivePhotoView) {
        SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        FlexibleVideoView flexibleVideoView = flexibleLivePhotoView.f159282g;
        SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return flexibleVideoView;
    }

    public static final void h(FlexibleLivePhotoView flexibleLivePhotoView) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("access$prepareLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        flexibleLivePhotoView.getClass();
        SnsMethodCalculate.markStartTimeMs("prepareLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        StringBuilder sb6 = new StringBuilder("prepareLivePhotoVideoView curPosition: ");
        v0 v0Var = flexibleLivePhotoView.f159285m;
        if (v0Var == null) {
            o.o("snsInfoFlipCallback");
            throw null;
        }
        sb6.append(((gi) v0Var).a());
        flexibleLivePhotoView.m(sb6.toString());
        k kVar = new k(0, "", 0L);
        boolean zY = gp.b.y();
        tz3.o oVar = new tz3.o(flexibleLivePhotoView);
        FlexibleVideoView flexibleVideoView = flexibleLivePhotoView.f159282g;
        flexibleVideoView.setOnPlayComplete(oVar);
        flexibleVideoView.setOnFirstFrameAvailable(new tz3.p(flexibleLivePhotoView));
        flexibleLivePhotoView.m("prepareLivePhotoVideoView isNeedPreDownload: " + flexibleLivePhotoView.k());
        p pVar = flexibleLivePhotoView.f159292t;
        q84 q84Var = flexibleLivePhotoView.f159286n;
        if (pVar == null || q84Var == null) {
            SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            StringBuilder sb7 = new StringBuilder("hashCode: ");
            sb7.append(flexibleLivePhotoView.hashCode());
            sb7.append(",mediaId: ");
            sb7.append(q84Var != null ? q84Var.f408099d : null);
            sb7.append(",snsId: ");
            sb7.append(x0.t0(pVar != null ? pVar.G0() : 0L));
            sb7.append(",position: ");
            sb7.append(flexibleLivePhotoView.f159287o);
            sb7.append(",bigImgState: ");
            sb7.append(flexibleLivePhotoView.f159295w);
            sb7.append(",useFixAni: ");
            sb7.append(flexibleLivePhotoView.f159288p);
            sb7.append(",isFromTimeLine: ");
            sb7.append(flexibleLivePhotoView.f159291s);
            sb7.append(",mediaIndex: ");
            sb7.append(q84Var != null ? Integer.valueOf(q84Var.Y) : null);
            m2.e("MicroMsg.FlexibleLivePhotoView", "FlexibleLivePhotoView " + sb7.toString() + " >> data is error", null);
            SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            SnsMethodCalculate.markEndTimeMs("prepareLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        } else {
            flexibleLivePhotoView.f159282g.n(pVar, q84Var.X, false, k1.CONTAIN, zY, false, Boolean.FALSE, false, R.color.a9e, kVar, flexibleLivePhotoView.k());
            b bVar = flexibleLivePhotoView.f159294v;
            if (bVar == null) {
                o.o("shareHelper");
                throw null;
            }
            Context context = flexibleLivePhotoView.getContext();
            o.f(context, "getContext(...)");
            o.d(pVar);
            int i16 = q84Var.Y;
            SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            bVar.f571e = (q84) ph5.n0.Y(dx3.f.a(pVar.m1()), i16);
            bVar.f573g = pVar;
            bVar.f574h = i16;
            StringBuilder sb8 = new StringBuilder("prepare >> id: ");
            sb8.append(pVar.f1());
            sb8.append(" localId: ");
            sb8.append(pVar.c1());
            sb8.append("mediaIndex: ");
            sb8.append(i16);
            sb8.append(" mediaId: ");
            q84 q84Var2 = bVar.f571e;
            sb8.append(q84Var2 != null ? q84Var2.f408099d : null);
            m2.j("MicroMsg.SnsLivePhotoShareHelper", sb8.toString(), null);
            bVar.f569c = context;
            bVar.f568b.d(context, flexibleVideoView, pVar);
            bVar.f575i.alive();
            SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            SnsMethodCalculate.markEndTimeMs("prepareLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        }
        SnsMethodCalculate.markEndTimeMs("access$prepareLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    public static final /* synthetic */ void i(FlexibleLivePhotoView flexibleLivePhotoView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setDefaultLivePhotoPlayTagVisibility", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        flexibleLivePhotoView.setDefaultLivePhotoPlayTagVisibility(i16);
        SnsMethodCalculate.markEndTimeMs("access$setDefaultLivePhotoPlayTagVisibility", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    public static void q(FlexibleLivePhotoView flexibleLivePhotoView, int i16, int i17, boolean z16, Bitmap bitmap, int i18, Object obj) {
        SnsMethodCalculate.markStartTimeMs("setLiveTagLayoutMargin$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        if ((i18 & 4) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        Bitmap bitmap2 = (i18 & 8) != 0 ? null : bitmap;
        flexibleLivePhotoView.getClass();
        SnsMethodCalculate.markStartTimeMs("setLiveTagLayoutMargin", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        v0 v0Var = flexibleLivePhotoView.f159285m;
        if (v0Var == null) {
            o.o("snsInfoFlipCallback");
            throw null;
        }
        q qVar = new q(flexibleLivePhotoView, i16, i17, z17, bitmap2);
        SnsMethodCalculate.markStartTimeMs("getOutSideBottomMargin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        SnsInfoFlip snsInfoFlip = ((gi) v0Var).f158643b.f158385r;
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("getOutSideBottomMargin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (snsInfoFlip.f157429s1) {
            qVar.a(snsInfoFlip.A1.getVisibility() == 0 ? snsInfoFlip.O1 : nk.c(snsInfoFlip.getContext()));
        } else {
            r4 r4Var = snsInfoFlip.f156546g;
            if (r4Var != null) {
                r4Var.a(qVar);
            } else {
                m2.s("MicroMsg.SnsInfoFlip", "footer callback is null", null);
                qVar.a(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getOutSideBottomMargin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("getOutSideBottomMargin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        SnsMethodCalculate.markEndTimeMs("setLiveTagLayoutMargin", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("setLiveTagLayoutMargin$default", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    private final void setDefaultLivePhotoPlayTagVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDefaultLivePhotoPlayTagVisibility", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        if (this.D) {
            this.f159283h.setVisibility(i16);
        }
        SnsMethodCalculate.markEndTimeMs("setDefaultLivePhotoPlayTagVisibility", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    public final View getScaleMediaParent() {
        SnsMethodCalculate.markStartTimeMs("getScaleMediaParent", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("getScaleMediaParent", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return this.f159284i;
    }

    public final MultiTouchImageView getThumbImageView() {
        SnsMethodCalculate.markStartTimeMs("getThumbImageView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("getThumbImageView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return this.f159280e;
    }

    public final boolean j() {
        SnsMethodCalculate.markStartTimeMs("checkShowTranslateResImg", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        if (this.f159286n == null) {
            SnsMethodCalculate.markEndTimeMs("checkShowTranslateResImg", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            return false;
        }
        v0 v0Var = this.f159285m;
        if (v0Var == null) {
            o.o("snsInfoFlipCallback");
            throw null;
        }
        gi giVar = (gi) v0Var;
        SnsMethodCalculate.markStartTimeMs("getSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        nu2 nu2VarL = giVar.f158643b.l(giVar.f158642a);
        SnsMethodCalculate.markEndTimeMs("getSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        if (nu2VarL == null) {
            m2.s("MicroMsg.FlexibleLivePhotoView", "checkShowTranslateResImg >> item is null", null);
            SnsMethodCalculate.markEndTimeMs("checkShowTranslateResImg", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            return false;
        }
        if (nu2VarL.f406020h) {
            String str = nu2VarL.f406021i;
            if (com.tencent.mm.vfs.w6.k(str)) {
                m("go to show trans img");
                ((t0) t0.f344539d).p(new l(str, this));
                SnsMethodCalculate.markEndTimeMs("checkShowTranslateResImg", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowTranslateResImg", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k() {
        /*
            r11 = this;
            java.lang.String r0 = "isNeedPreDownLoad"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            tz3.v0 r3 = r11.f159285m
            if (r3 == 0) goto L8b
            com.tencent.mm.plugin.sns.ui.gi r3 = (com.tencent.mm.plugin.sns.ui.gi) r3
            int r3 = r3.a()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "isNeedPreDownLoad >> position: "
            r4.<init>(r5)
            int r5 = r11.f159287o
            r4.append(r5)
            java.lang.String r6 = " selectPos: "
            r4.append(r6)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r6 = "MicroMsg.FlexibleLivePhotoView"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r2)
            r4 = 1
            if (r5 != r3) goto L38
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        L38:
            fz3.e r3 = fz3.e.f234392a
            java.lang.String r3 = "preDownloadLivePhotoVideo"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            java.lang.Class<qt.e> r7 = qt.e.class
            bv4.m r7 = bv4.n0.c(r7)
            qt.e r7 = (qt.e) r7
            pt.a r7 = (pt.a) r7
            boolean r7 = r7.da()
            r8 = 0
            if (r7 == 0) goto L71
            java.lang.String r7 = "preDownloadLivePhotoVideoExpt"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r5)
            qy1.d r9 = qy1.d.g()
            com.tencent.mm.repairer.config.livephoto.RCSnsLivePhotoPreDownload r10 = new com.tencent.mm.repairer.config.livephoto.RCSnsLivePhotoPreDownload
            r10.<init>()
            int r9 = r9.c(r10)
            if (r9 != r4) goto L6a
            r9 = r4
            goto L6b
        L6a:
            r9 = r8
        L6b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r5)
            if (r9 == 0) goto L71
            goto L72
        L71:
            r4 = r8
        L72:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "isNeedPreDownLoad >> isAutoDownloadAdjacent "
            r3.<init>(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r3, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        L8b:
            java.lang.String r0 = "snsInfoFlipCallback"
            kotlin.jvm.internal.o.o(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView.k():boolean");
    }

    public final boolean l() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        boolean z16 = this.f159282g.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        return z16;
    }

    public final void m(String msg) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        o.g(msg, "msg");
        StringBuilder sb6 = new StringBuilder("hashCode: ");
        sb6.append(hashCode());
        sb6.append(",mediaId: ");
        q84 q84Var = this.f159286n;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append(",snsId: ");
        p pVar = this.f159292t;
        sb6.append(x0.t0(pVar != null ? pVar.G0() : 0L));
        sb6.append(",position: ");
        sb6.append(this.f159287o);
        sb6.append(",bigImgState: ");
        sb6.append(this.f159295w);
        sb6.append(",useFixAni: ");
        sb6.append(this.f159288p);
        sb6.append(",isFromTimeLine: ");
        sb6.append(this.f159291s);
        sb6.append(",mediaIndex: ");
        sb6.append(q84Var != null ? Integer.valueOf(q84Var.Y) : null);
        m2.j("MicroMsg.FlexibleLivePhotoView", "FlexibleLivePhotoView " + sb6.toString() + " >> " + msg, null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    public final void n() {
        SnsMethodCalculate.markStartTimeMs("onClickToPlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.FlexibleLivePhotoView", "onClickToPlay >> " + jCurrentTimeMillis + ' ' + this.C, null);
        if (jCurrentTimeMillis - this.C > 500) {
            m2.j("MicroMsg.FlexibleLivePhotoView", "click to play", null);
            this.C = jCurrentTimeMillis;
            if (j()) {
                if (this.f159295w != f.f368342f) {
                    m2.j("MicroMsg.FlexibleLivePhotoView", "click is translate img", null);
                    this.B = true;
                    o();
                }
                SnsMethodCalculate.markEndTimeMs("onClickToPlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                return;
            }
            f fVar = this.f159295w;
            if (fVar == f.f368340d || fVar == f.f368342f) {
                p();
                this.B = true;
            } else if (fVar == f.f368343g) {
                this.B = true;
                o();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onClickToPlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    public final void o() {
        SnsMethodCalculate.markStartTimeMs("playLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        v0 v0Var = this.f159285m;
        if (v0Var == null) {
            o.o("snsInfoFlipCallback");
            throw null;
        }
        int iA = ((gi) v0Var).a();
        StringBuilder sb6 = new StringBuilder("playLivePhotoVideoView curPosition: ");
        sb6.append(iA);
        sb6.append(" position: ");
        int i16 = this.f159287o;
        sb6.append(i16);
        sb6.append(" isReadyCanPlay: ");
        sb6.append(this.B);
        sb6.append(" isPlaying: ");
        sb6.append(l());
        m(sb6.toString());
        if (i16 == iA && this.B && !l()) {
            this.B = false;
            FlexibleVideoView flexibleVideoView = this.f159282g;
            flexibleVideoView.setVisibility(0);
            flexibleVideoView.u(0, false);
            flexibleVideoView.l(false, false, false);
            p pVar = this.f159292t;
            if (pVar != null && this.f159286n != null) {
                o.d(pVar);
                String strF1 = pVar.f1();
                SnsMethodCalculate.markStartTimeMs("reportClickToPlayLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoReportHelper");
                StringBuilder sb7 = new StringBuilder("reportClickToPlayLivePhoto >> ");
                sb7.append(strF1);
                sb7.append(' ');
                sb7.append(i16);
                sb7.append(' ');
                int i17 = this.f159293u;
                sb7.append(i17);
                m2.j("MicroMsg.SnsLivePhotoReportHelper", sb7.toString(), null);
                ((a) ((v) n0.c(v.class))).yc("livephoto_bnt", "view_clk", c1.j(new oh5.l("sns_feed_id", strF1), new oh5.l("photoindex", Integer.valueOf(i16)), new oh5.l("livephoto_scene", Integer.valueOf(i17))), 33050);
                SnsMethodCalculate.markEndTimeMs("reportClickToPlayLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoReportHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("playLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "prepareLivePhoto"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r0.m(r1)
            wq4.q84 r3 = r0.f159286n
            if (r3 != 0) goto L15
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        L15:
            com.tencent.mm.ui.base.MultiTouchImageView r4 = r0.f159280e
            r5 = 2131319669(0x7f095b75, float:1.825791E38)
            java.lang.Object r6 = r4.getTag(r5)
            if (r6 == 0) goto L2d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.jvm.internal.o.d(r3)
            java.lang.String r7 = r3.f408099d
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 != 0) goto L32
        L2d:
            r6 = 8
            r4.setVisibility(r6)
        L32:
            kotlin.jvm.internal.o.d(r3)
            java.lang.String r3 = r3.f408099d
            r4.setTag(r5, r3)
            r3 = 0
            java.lang.String r5 = "snsInfoFlipCallback"
            tz3.v0 r6 = r0.f159285m
            if (r6 == 0) goto Lc5
            r7 = r6
            com.tencent.mm.plugin.sns.ui.gi r7 = (com.tencent.mm.plugin.sns.ui.gi) r7
            int r7 = r7.a()
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3"
            int r9 = r0.f159287o
            if (r9 != r7) goto L7f
            if (r6 == 0) goto L7b
            r7 = r6
            com.tencent.mm.plugin.sns.ui.gi r7 = (com.tencent.mm.plugin.sns.ui.gi) r7
            java.lang.String r10 = "setCurrentImageView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r8)
            com.tencent.mm.plugin.sns.ui.di r7 = r7.f158643b
            com.tencent.mm.plugin.sns.ui.SnsInfoFlip r7 = r7.f158385r
            r7.setCurrentImageView(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r8)
            r4.getClass()
            if (r6 == 0) goto L77
            r7 = r6
            com.tencent.mm.plugin.sns.ui.gi r7 = (com.tencent.mm.plugin.sns.ui.gi) r7
            boolean r7 = r7.b(r4, r9)
            if (r7 == 0) goto L7f
            r7 = 0
            r4.setVisibility(r7)
            goto L7f
        L77:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        L7b:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        L7f:
            boolean r4 = r18.j()
            if (r4 == 0) goto L89
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        L89:
            tz3.f r4 = tz3.f.f368341e
            r0.f159295w = r4
            com.tencent.mm.plugin.sns.model.i1 r9 = com.tencent.mm.plugin.sns.model.l4.Na()
            wq4.q84 r10 = r0.f159286n
            com.tencent.mm.ui.base.MultiTouchImageView r11 = r0.f159280e
            int r12 = r0.f159289q
            r13 = 1
            com.tencent.mm.storage.w6 r14 = r0.f159290r
            r15 = 0
            if (r6 == 0) goto Lc1
            com.tencent.mm.plugin.sns.ui.gi r6 = (com.tencent.mm.plugin.sns.ui.gi) r6
            java.lang.String r3 = "getSnsId"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r8)
            com.tencent.mm.plugin.sns.ui.di r4 = r6.f158643b
            com.tencent.mm.plugin.sns.ui.SnsInfoFlip r4 = r4.f158385r
            long r4 = r4.getSnsId()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r8)
            java.lang.String r16 = pw3.x0.t0(r4)
            tz3.n r3 = new tz3.n
            r3.<init>(r0)
            r17 = r3
            r9.o(r10, r11, r12, r13, r14, r15, r16, r17)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        Lc1:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        Lc5:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView.p():void");
    }

    public FlexibleLivePhotoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f159287o = -1;
        this.f159289q = -1;
        this.f159293u = -1;
        this.f159295w = f.f368340d;
        ad.b(getContext()).inflate(R.layout.dug, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.rpg);
        o.f(viewFindViewById, "findViewById(...)");
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) viewFindViewById;
        this.f159280e = multiTouchImageView;
        multiTouchImageView.setCustomScaleType(ImageView.ScaleType.FIT_CENTER);
        View viewFindViewById2 = findViewById(R.id.rph);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f159281f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rpf);
        o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3;
        this.f159283h = viewGroup;
        viewGroup.setOnClickListener(new e(this));
        ((u) ((w7) n0.c(w7.class))).aa(viewGroup);
        View viewFindViewById4 = findViewById(R.id.rpi);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159279d = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpj);
        o.f(viewFindViewById5, "findViewById(...)");
        FlexibleVideoView flexibleVideoView = (FlexibleVideoView) viewFindViewById5;
        this.f159282g = flexibleVideoView;
        flexibleVideoView.getVideoContainer().setAlpha(0.0f);
        View viewFindViewById6 = findViewById(R.id.t66);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f159284i = viewFindViewById6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleLivePhotoView(Context context, q84 mediaObj, int i16, boolean z16, int i17, w6 fromScene, boolean z17, p pVar, boolean z18, int i18, w0 recordLoadImgCallback, v0 snsFlipOperationCallback) {
        super(context);
        o.g(mediaObj, "mediaObj");
        o.g(fromScene, "fromScene");
        o.g(recordLoadImgCallback, "recordLoadImgCallback");
        o.g(snsFlipOperationCallback, "snsFlipOperationCallback");
        this.f159287o = -1;
        this.f159289q = -1;
        this.f159293u = -1;
        this.f159295w = f.f368340d;
        ad.b(getContext()).inflate(R.layout.dug, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.rpg);
        o.f(viewFindViewById, "findViewById(...)");
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) viewFindViewById;
        this.f159280e = multiTouchImageView;
        multiTouchImageView.setCustomScaleType(ImageView.ScaleType.FIT_CENTER);
        View viewFindViewById2 = findViewById(R.id.rph);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f159281f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rpf);
        o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3;
        this.f159283h = viewGroup;
        viewGroup.setOnClickListener(new e(this));
        ((u) ((w7) n0.c(w7.class))).aa(viewGroup);
        View viewFindViewById4 = findViewById(R.id.rpi);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f159279d = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rpj);
        o.f(viewFindViewById5, "findViewById(...)");
        FlexibleVideoView flexibleVideoView = (FlexibleVideoView) viewFindViewById5;
        this.f159282g = flexibleVideoView;
        flexibleVideoView.getVideoContainer().setAlpha(0.0f);
        View viewFindViewById6 = findViewById(R.id.t66);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f159284i = viewFindViewById6;
        this.f159286n = mediaObj;
        this.f159287o = i16;
        this.f159288p = z16;
        this.f159289q = i17;
        this.f159290r = fromScene;
        this.f159291s = z17;
        this.f159292t = pVar;
        this.D = z18;
        this.E = recordLoadImgCallback;
        this.f159285m = snsFlipOperationCallback;
        this.f159293u = i18;
        this.f159294v = new b(i18);
        m("construct");
    }
}
