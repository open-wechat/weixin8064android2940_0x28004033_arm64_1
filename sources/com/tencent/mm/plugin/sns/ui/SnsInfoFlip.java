package com.tencent.mm.plugin.sns.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMPageControlView;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import com.tencent.mm.ui.widget.cropview.DragExitCropLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.function.BiConsumer;
import wq4.nu2;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class SnsInfoFlip extends FlipView implements SubsamplingScaleImageView.OnStateChangedListener, tw4.d8, SubsamplingScaleImageView.ScaleChangeReportListener {

    /* renamed from: c2 */
    public static final /* synthetic */ int f157421c2 = 0;
    public MMPageControlView A1;
    public Runnable B1;
    public final com.tencent.mm.sdk.platformtools.q3 C1;
    public String D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public long I1;
    public int J1;
    public boolean K1;
    public boolean L1;
    public final HashMap M1;
    public ph N1;
    public int O1;
    public boolean P1;
    public View Q1;
    public tw4.b8 R1;
    public ci S1;
    public bi T1;
    public ai U1;
    public Context V;
    public final HashMap V1;
    public MMViewPager W;
    public TouchMediaPreviewLayout W1;
    public boolean X1;
    public boolean Y1;
    public final HashSet Z1;

    /* renamed from: a2 */
    public final HashMap f157422a2;

    /* renamed from: b2 */
    public final HashMap f157423b2;

    /* renamed from: l1 */
    public boolean f157424l1;

    /* renamed from: p0 */
    public di f157425p0;

    /* renamed from: p1 */
    public final HashMap f157426p1;

    /* renamed from: q1 */
    public final HashMap f157427q1;

    /* renamed from: r1 */
    public final HashMap f157428r1;

    /* renamed from: s1 */
    public boolean f157429s1;

    /* renamed from: t1 */
    public boolean f157430t1;

    /* renamed from: u1 */
    public boolean f157431u1;

    /* renamed from: v1 */
    public boolean f157432v1;

    /* renamed from: w1 */
    public boolean f157433w1;

    /* renamed from: x0 */
    public tw4.f0 f157434x0;

    /* renamed from: x1 */
    public List f157435x1;

    /* renamed from: y0 */
    public boolean f157436y0;

    /* renamed from: y1 */
    public boolean f157437y1;

    /* renamed from: z1 */
    public float f157438z1;

    public SnsInfoFlip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f157436y0 = false;
        this.f157424l1 = true;
        this.f157426p1 = new HashMap();
        this.f157427q1 = new HashMap();
        this.f157428r1 = new HashMap();
        this.f157429s1 = false;
        this.f157430t1 = false;
        this.f157431u1 = false;
        this.f157432v1 = false;
        this.f157433w1 = true;
        this.f157437y1 = true;
        this.f157438z1 = 1.0f;
        this.B1 = null;
        this.C1 = new com.tencent.mm.sdk.platformtools.q3();
        this.D1 = "";
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = false;
        this.H1 = false;
        this.I1 = 0L;
        this.J1 = 0;
        this.K1 = true;
        this.L1 = false;
        this.M1 = new HashMap();
        this.N1 = null;
        this.O1 = 0;
        this.P1 = false;
        this.R1 = null;
        this.V1 = new HashMap();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = new HashSet();
        this.f157422a2 = new HashMap();
        this.f157423b2 = new HashMap();
        p(context);
    }

    public static /* synthetic */ tw4.f0 A(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        tw4.f0 f0Var = snsInfoFlip.f157434x0;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return f0Var;
    }

    public static /* synthetic */ tw4.f0 B(SnsInfoFlip snsInfoFlip, tw4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        snsInfoFlip.f157434x0 = f0Var;
        SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return f0Var;
    }

    public static /* synthetic */ boolean C(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        boolean z16 = snsInfoFlip.L1;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return z16;
    }

    public static /* synthetic */ List D(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        List list = snsInfoFlip.f157435x1;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return list;
    }

    public static void E(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        Context context = snsInfoFlip.V;
        if (context instanceof SnsBrowseUI) {
            ((SnsBrowseUI) context).k7();
        } else {
            if (snsInfoFlip.f157430t1) {
                ((MMActivity) context).finish();
                SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            }
            snsInfoFlip.C1.post(new rh(snsInfoFlip));
        }
        SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public static /* synthetic */ boolean F(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        boolean z16 = snsInfoFlip.G1;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return z16;
    }

    public static /* synthetic */ HashMap G(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        HashMap map = snsInfoFlip.V1;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return map;
    }

    public static /* synthetic */ HashMap H(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        HashMap map = snsInfoFlip.M1;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return map;
    }

    public static /* synthetic */ MMViewPager I(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = snsInfoFlip.W;
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return mMViewPager;
    }

    public static /* synthetic */ di J(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = snsInfoFlip.f157425p0;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return diVar;
    }

    public static /* synthetic */ q84 K(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        q84 mediaObj = snsInfoFlip.getMediaObj();
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return mediaObj;
    }

    public static /* synthetic */ TouchMediaPreviewLayout L(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        TouchMediaPreviewLayout touchMediaPreviewLayout = snsInfoFlip.W1;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return touchMediaPreviewLayout;
    }

    public static void M(SnsInfoFlip snsInfoFlip, View view) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("scaleTouchView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (view instanceof OnlineVideoView) {
            OnlineVideoView onlineVideoView = (OnlineVideoView) view;
            snsInfoFlip.j0(onlineVideoView.getRoot(), onlineVideoView.getVideoView());
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildAt(0) instanceof FlexibleVideoView) {
                FlexibleVideoView flexibleVideoView = (FlexibleVideoView) viewGroup.getChildAt(0);
                snsInfoFlip.j0(flexibleVideoView, flexibleVideoView);
            } else if (viewGroup.getChildAt(0) instanceof FlexibleLivePhotoView) {
                FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) viewGroup.getChildAt(0);
                snsInfoFlip.j0(flexibleLivePhotoView.getScaleMediaParent(), flexibleLivePhotoView.getScaleMediaParent());
            } else if (viewGroup.getChildAt(0) instanceof zy0.c) {
                zy0.b bVar = (zy0.b) ((zy0.c) viewGroup.getChildAt(0));
                snsInfoFlip.j0(bVar.getScaleParent(), bVar.getScaleParent());
            }
        }
        SnsMethodCalculate.markEndTimeMs("scaleTouchView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public static /* synthetic */ bi N(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        bi biVar = snsInfoFlip.T1;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return biVar;
    }

    public static /* synthetic */ boolean O(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        boolean z16 = snsInfoFlip.f157429s1;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return z16;
    }

    public static String a0(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("packageReportKey", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        String str2 = str + "_" + i16;
        SnsMethodCalculate.markEndTimeMs("packageReportKey", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return str2;
    }

    private q84 getMediaObj() {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        nu2 selectItem = getSelectItem();
        if (selectItem == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        q84 q84Var = selectItem.f406016d;
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return q84Var;
    }

    private int getReportNetworkType() {
        SnsMethodCalculate.markStartTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (com.tencent.mm.sdk.platformtools.w4.o(context)) {
            SnsMethodCalculate.markEndTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 1;
        }
        if (com.tencent.mm.sdk.platformtools.w4.p(context)) {
            SnsMethodCalculate.markEndTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 2;
        }
        if (com.tencent.mm.sdk.platformtools.w4.q(context)) {
            SnsMethodCalculate.markEndTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 3;
        }
        if (com.tencent.mm.sdk.platformtools.w4.y(context)) {
            SnsMethodCalculate.markEndTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 4;
        }
        SnsMethodCalculate.markEndTimeMs("getReportNetworkType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return 0;
    }

    private void p(Context context) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.I1 = System.currentTimeMillis();
        this.V = context;
        MMViewPager mMViewPager = (MMViewPager) View.inflate(context, R.layout.cs6, this).findViewById(R.id.ghs);
        this.W = mMViewPager;
        mMViewPager.setVerticalFadingEdgeEnabled(false);
        this.W.setHorizontalFadingEdgeEnabled(false);
        this.W.setOffscreenPageLimit(1);
        this.W.setSingleClickOverListener(new sh(this));
        this.W.setScaleFinishListener(this);
        this.W.setScaleChangeReportListener(this);
        MMPageControlView mMPageControlView = (MMPageControlView) findViewById(R.id.plr);
        this.A1 = mMPageControlView;
        mMPageControlView.setIndicatorLayoutRes(R.layout.cv4);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A1.getLayoutParams();
        int iC = layoutParams.bottomMargin + com.tencent.mm.ui.nk.c(getContext());
        layoutParams.bottomMargin = iC;
        this.O1 = iC + is4.a.b(getContext(), 6);
        this.A1.setLayoutParams(layoutParams);
        pw3.x0.f331598b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_big_pic_bound, 3200);
        ph phVar = new ph(context);
        this.N1 = phVar;
        SnsMethodCalculate.markStartTimeMs("onAlive", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageTransSheetManager", "onAlive", null);
        phVar.f160194b.alive();
        SnsMethodCalculate.markEndTimeMs("onAlive", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public static /* synthetic */ MMPageControlView z(SnsInfoFlip snsInfoFlip) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMPageControlView mMPageControlView = snsInfoFlip.A1;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return mMPageControlView;
    }

    public Pair P(int i16) {
        SnsMethodCalculate.markStartTimeMs("getLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        View viewE = this.f157425p0.e(i16);
        if (viewE instanceof ViewGroup) {
            boolean z16 = false;
            View childAt = ((ViewGroup) viewE).getChildAt(0);
            if (childAt instanceof DragExitCropLayout) {
                childAt = ((ViewGroup) childAt).getChildAt(0);
                z16 = true;
            }
            if (childAt instanceof FlexibleLivePhotoView) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "getLivePhotoView >> pos: %d is %d", Integer.valueOf(i16), Integer.valueOf(childAt.hashCode()));
                Pair pair = new Pair((FlexibleLivePhotoView) childAt, Boolean.valueOf(z16));
                SnsMethodCalculate.markEndTimeMs("getLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                return pair;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsInfoFlip", "getLivePhotoView >> pos: %d is null", Integer.valueOf(i16));
        Pair pair2 = new Pair(null, Boolean.FALSE);
        SnsMethodCalculate.markEndTimeMs("getLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return pair2;
    }

    public void Q() {
        SnsMethodCalculate.markStartTimeMs("hideImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsTimelineImgBottomBar imgBottomBarView = getImgBottomBarView();
        if (imgBottomBarView != null && imgBottomBarView.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "hideImgBottomBarView >> position: %d", Integer.valueOf(getPosition()));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(imgBottomBarView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "hideImgBottomBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imgBottomBarView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(imgBottomBarView, "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "hideImgBottomBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hideImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public boolean R(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isLivePhotoMedia", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        boolean z16 = q84Var.X != null;
        SnsMethodCalculate.markEndTimeMs("isLivePhotoMedia", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean S(wq4.q84 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "isOnlineLivePhoto"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            wq4.q84 r2 = r6.X
            if (r2 == 0) goto L26
            android.os.Vibrator r2 = pw3.x0.f331597a
            java.lang.String r2 = "isLocalLivePhoto"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.data.SnsUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.String r6 = r6.f408099d
            java.lang.String r4 = "pre_temp_sns_live_photo"
            boolean r6 = r6.startsWith(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            if (r6 != 0) goto L26
            r6 = 1
            goto L27
        L26:
            r6 = 0
        L27:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsInfoFlip.S(wq4.q84):boolean");
    }

    public final void T() {
        SnsMethodCalculate.markStartTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (!this.f157424l1) {
            SnsMethodCalculate.markEndTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        di diVar = this.f157425p0;
        if (diVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoFlip", "longClickOver, adapter is null.", null);
            SnsMethodCalculate.markEndTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        nu2 nu2VarL = diVar.l(this.W.getCurrentItem());
        if (nu2VarL == null || (com.tencent.mm.sdk.platformtools.x8.K0(nu2VarL.f406017e) && !w())) {
            SnsMethodCalculate.markEndTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        View.OnLongClickListener onLongClickListener = this.F;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(this.W);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "longClick %b", Boolean.valueOf(nu2VarL.f406020h));
        if (nu2VarL.f406020h) {
            i0(nu2VarL);
            SnsMethodCalculate.markEndTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55481e = 1L;
        if (this.G1) {
            galleryTranslateReportStruct.f55482f = 6L;
        } else {
            galleryTranslateReportStruct.f55482f = 7L;
        }
        q84 q84Var = this.f157425p0.l(this.W.getCurrentItem()).f406016d;
        galleryTranslateReportStruct.q(q84Var.f408102g);
        galleryTranslateReportStruct.k();
        x(q84Var, com.tencent.mm.plugin.sns.model.i1.l(q84Var), nu2VarL.f406017e, q84Var.f408099d, 1);
        SnsMethodCalculate.markEndTimeMs("longClickAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void U() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar != null) {
            diVar.notifyDataSetChanged();
        }
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V(java.util.List r11, java.lang.String r12, int r13, com.tencent.mm.plugin.sns.ui.r4 r14, com.tencent.mm.plugin.sns.ui.m4 r15) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsInfoFlip.V(java.util.List, java.lang.String, int, com.tencent.mm.plugin.sns.ui.r4, com.tencent.mm.plugin.sns.ui.m4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(wq4.q84 r20, int r21, java.lang.String r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsInfoFlip.W(wq4.q84, int, java.lang.String):void");
    }

    public void X() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156558v = null;
        this.f156559w = "";
        this.f156560x = null;
        this.f156561y = null;
        if (this.B != null) {
            CancelDealQBarStrEvent cancelDealQBarStrEvent = new CancelDealQBarStrEvent();
            Activity activity = (Activity) this.f156550n;
            dl.q1 q1Var = cancelDealQBarStrEvent.f51372g;
            q1Var.f213891b = activity;
            q1Var.f213890a = this.B.f149281d;
            cancelDealQBarStrEvent.e();
            this.B = null;
        }
        this.A.clear();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.FlipView");
        di diVar = this.f157425p0;
        if (diVar != null) {
            diVar.o();
            this.f157425p0.i();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void Y(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar != null) {
            if (z16) {
                diVar.notifyDataSetChanged();
            }
            Z();
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public final void Z() {
        SnsMethodCalculate.markStartTimeMs("onSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar == null || diVar.l(this.W.getCurrentItem()) == null) {
            SnsMethodCalculate.markEndTimeMs("onSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        int currentItem = this.W.getCurrentItem();
        if (this.f157429s1 && this.f157425p0.getCount() > 1) {
            this.A1.setVisibility(0);
            this.A1.setPage(currentItem);
        }
        q84 q84Var = this.f157425p0.l(this.W.getCurrentItem()).f406016d;
        this.Z1.add(q84Var.f408099d);
        String str = this.f157425p0.l(this.W.getCurrentItem()).f406017e;
        String str2 = q84Var.f408099d;
        SnsMethodCalculate.markStartTimeMs("resetFailId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.D1) || !this.D1.equals(str2)) {
            this.D1 = "";
            SnsMethodCalculate.markEndTimeMs("resetFailId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        } else {
            SnsMethodCalculate.markEndTimeMs("resetFailId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        }
        W(q84Var, currentItem, str);
        SnsMethodCalculate.markEndTimeMs("onSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void b0() {
        SnsMethodCalculate.markStartTimeMs("recordLoadCancel", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (!this.G1) {
            SnsMethodCalculate.markEndTimeMs("recordLoadCancel", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        HashMap map = this.f157422a2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadCancel >> reportInfoMapSize\uff1a%d", Integer.valueOf(map.size()));
        map.forEach(new BiConsumer() { // from class: com.tencent.mm.plugin.sns.ui.SnsInfoFlip$$b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                int i16 = SnsInfoFlip.f157421c2;
                SnsInfoFlip snsInfoFlip = this.f157441a;
                snsInfoFlip.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$recordLoadCancel$3", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadCancel key:%s", (String) obj);
                snsInfoFlip.e0((zh) obj2, 2);
                SnsMethodCalculate.markEndTimeMs("lambda$recordLoadCancel$3", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            }
        });
        map.clear();
        SnsMethodCalculate.markEndTimeMs("recordLoadCancel", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public final void c0(String str, q84 q84Var, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("recordLoadStart", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoFlip", "recordLoadStart error for null media", null);
            SnsMethodCalculate.markEndTimeMs("recordLoadStart", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        if (!this.G1) {
            SnsMethodCalculate.markEndTimeMs("recordLoadStart", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        String str2 = q84Var.f408099d;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadStart, snsId:%s, mediaId:%s downloadType:%d reason:%d downloadScene:%d", str, str2, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        String strA0 = a0(str2, i17);
        zh zhVar = new zh();
        zhVar.f161814a = getCount();
        zhVar.f161822i = str;
        zhVar.f161816c = getReportNetworkType();
        zhVar.f161819f = System.currentTimeMillis();
        zhVar.f161818e = q84Var;
        zhVar.f161823j = i17;
        zhVar.f161824k = i18;
        if (i19 == 0) {
            zhVar.f161817d = i19;
            HashMap map = this.f157422a2;
            if (!map.containsKey(strA0)) {
                map.put(strA0, zhVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadStart, put to report map key: %s", strA0);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadStart, put to need load map key: %s", str2);
            this.f157423b2.put(str2, zhVar);
        }
        SnsMethodCalculate.markEndTimeMs("recordLoadStart", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public boolean d0(String str) {
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int i16 = 0;
        if (this.f157425p0 == null || this.f157435x1 == null) {
            SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return false;
        }
        while (i16 >= 0) {
            SnsMethodCalculate.markStartTimeMs("removeInItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (this.f157425p0 == null) {
                SnsMethodCalculate.markEndTimeMs("removeInItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            } else {
                while (i16 < this.f157435x1.size()) {
                    nu2 nu2VarL = this.f157425p0.l(i16);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(nu2VarL.f406017e) && nu2VarL.f406017e.equals(str)) {
                        this.f157435x1.remove(i16);
                        SnsMethodCalculate.markEndTimeMs("removeInItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        break;
                    }
                    i16++;
                }
                SnsMethodCalculate.markEndTimeMs("removeInItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            }
            i16 = -1;
        }
        this.f157425p0.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return true;
    }

    public final void e0(zh zhVar, int i16) {
        String str;
        SnsMethodCalculate.markStartTimeMs("reportBigPicLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        zhVar.f161820g = System.currentTimeMillis();
        zhVar.f161816c = getReportNetworkType();
        zhVar.f161821h = zhVar.f161820g - zhVar.f161819f;
        zhVar.f161815b = i16;
        q84 q84Var = zhVar.f161818e;
        int i17 = q84Var.S;
        s84 s84Var = new s84();
        int i18 = zhVar.f161823j;
        if (i18 == 2) {
            s84Var = q84Var.f408109p;
            str = "0";
        } else if (i18 == 10) {
            s84Var = q84Var.f408117s1;
            str = "2000";
        } else if (i18 == 11) {
            s84Var = q84Var.f408131y1;
            str = "1000";
        } else {
            str = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[16];
        objArr[0] = Integer.valueOf(zhVar.f161814a);
        objArr[1] = Integer.valueOf(zhVar.f161815b);
        objArr[2] = Long.valueOf(zhVar.f161821h);
        objArr[3] = Integer.valueOf(zhVar.f161816c);
        objArr[4] = Integer.valueOf(zhVar.f161817d);
        objArr[5] = Float.valueOf(s84Var.f409683f);
        objArr[6] = zhVar.f161822i;
        objArr[7] = Long.valueOf(zhVar.f161819f);
        objArr[8] = Float.valueOf(s84Var.f409681d);
        objArr[9] = Float.valueOf(s84Var.f409682e);
        objArr[10] = Float.valueOf(s84Var.f409683f);
        objArr[11] = Integer.valueOf(i17);
        objArr[12] = Integer.valueOf(zhVar.f161818e.X != null ? 1 : 0);
        objArr[13] = Integer.valueOf(zhVar.f161818e.Y + 1);
        objArr[14] = Integer.valueOf(zhVar.f161824k);
        objArr[15] = str;
        g0Var.c(11601, objArr);
        Object[] objArr2 = new Object[13];
        objArr2[0] = Integer.valueOf(zhVar.f161814a);
        objArr2[1] = Integer.valueOf(zhVar.f161815b);
        objArr2[2] = Long.valueOf(zhVar.f161821h);
        objArr2[3] = Integer.valueOf(zhVar.f161816c);
        objArr2[4] = zhVar.f161822i;
        objArr2[5] = Long.valueOf(zhVar.f161819f);
        objArr2[6] = Float.valueOf(s84Var.f409681d);
        objArr2[7] = Float.valueOf(s84Var.f409682e);
        objArr2[8] = Float.valueOf(s84Var.f409683f);
        objArr2[9] = Integer.valueOf(i17);
        objArr2[10] = "";
        objArr2[11] = Boolean.valueOf(zhVar.f161818e.X != null);
        objArr2[12] = Integer.valueOf(zhVar.f161818e.Y);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport report big pic load, picNum:%d, loadResult:%d, loadCostTime:%d, networkType:%d ,publishid:%s,startTimes:%d,width:%f,height:%f,size:%f,mediaType:%d,path:%sisLivePhoto:%b,index:%d ", objArr2);
        SnsMethodCalculate.markEndTimeMs("reportBigPicLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public final void f0(int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        nu2 nu2VarL = this.f157425p0.l(i16);
        if (nu2VarL == null) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        q84 q84Var = nu2VarL.f406016d;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        String str = nu2VarL.f406017e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 == null || snsInfoJ1.getTimeLine().ContentObj == null) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        LinkedList linkedList = snsInfoJ1.getTimeLine().ContentObj.f408750h;
        if (linkedList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        int i18 = 0;
        while (true) {
            i17 = -1;
            if (i18 >= linkedList.size()) {
                i18 = -1;
                break;
            } else if (((q84) linkedList.get(i18)).f408099d.equals(q84Var.f408099d)) {
                break;
            } else {
                i18++;
            }
        }
        String strT0 = pw3.x0.t0(snsInfoJ1.field_snsId);
        int i19 = q84Var.f408100e == 6 || R(q84Var) ? 2 : 1;
        gx3.w0 w0Var = gx3.w0.f256930a;
        int i26 = this.D;
        SnsMethodCalculate.markStartTimeMs("snsUIScene2Report", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
        if (i26 == 1) {
            i17 = 3;
        } else if (i26 == 2) {
            i17 = 4;
        } else if (i26 == 4 || i26 == 5) {
            i17 = 5;
        }
        SnsMethodCalculate.markEndTimeMs("snsUIScene2Report", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
        w0Var.b(i17, i19, strT0, i18);
        SnsMethodCalculate.markEndTimeMs("reportScaleAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public boolean g0(tw4.f0 f0Var, int i16) {
        ai aiVar;
        SnsMethodCalculate.markStartTimeMs("setFirstViewLoad", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (f0Var == null || !this.K1 || (aiVar = this.U1) == null) {
            SnsMethodCalculate.markEndTimeMs("setFirstViewLoad", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return false;
        }
        this.K1 = false;
        int i17 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        q84 q84Var = ((nu2) ((SnsBrowseUI$$b) aiVar).f157093a.get(i16)).f406016d;
        String str = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "set bitmap place holder,path:%s\uff0cmediaId: %s", str, q84Var.f408099d);
        if (com.tencent.mm.vfs.w6.k(str)) {
            boolean z16 = ew3.a.f224402a;
            SnsMethodCalculate.markStartTimeMs("decode", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            System.currentTimeMillis();
            Bitmap bitmapB = com.tencent.mm.memory.o.c().b(str, null);
            System.currentTimeMillis();
            com.tencent.mm.memory.r rVarC = com.tencent.mm.memory.r.c(bitmapB);
            SnsMethodCalculate.markEndTimeMs("decode", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            if (rVarC != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "set bitmap place holder success mediaId: %s", q84Var.f408099d);
                Bitmap bitmap = rVarC.f64962d;
                f0Var.setBitmapPlaceHolder(bitmap);
                f0Var.r(bitmap.getWidth(), bitmap.getHeight());
                f0Var.n(0.0f, true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("setFirstViewLoad", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public q84 getCntMedia() {
        SnsMethodCalculate.markStartTimeMs("getCntMedia", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (this.f157425p0 != null) {
            int currentItem = this.W.getCurrentItem();
            List list = this.f157435x1;
            if (list != null && currentItem < list.size()) {
                q84 q84Var = this.f157425p0.l(currentItem).f406016d;
                SnsMethodCalculate.markEndTimeMs("getCntMedia", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                return q84Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCntMedia", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return null;
    }

    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar == null) {
            SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 0;
        }
        int count = diVar.getCount();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return count;
    }

    public nu2 getCurrentFlipItem() {
        List list;
        SnsMethodCalculate.markStartTimeMs("getCurrentFlipItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int currentItem = this.W.getCurrentItem();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "getCurrentFlipItem pos: %d size: %d", Integer.valueOf(currentItem), Integer.valueOf(this.f157435x1.size()));
        if (currentItem < 0 || (list = this.f157435x1) == null || list.size() <= currentItem) {
            SnsMethodCalculate.markEndTimeMs("getCurrentFlipItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        nu2 nu2Var = (nu2) this.f157435x1.get(currentItem);
        SnsMethodCalculate.markEndTimeMs("getCurrentFlipItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return nu2Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public View getCurrentImageView() {
        SnsMethodCalculate.markStartTimeMs("getCurrentImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        Object obj = this.f157434x0;
        if (!(obj instanceof View)) {
            SnsMethodCalculate.markEndTimeMs("getCurrentImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        View view = (View) obj;
        SnsMethodCalculate.markEndTimeMs("getCurrentImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return view;
    }

    public View getCurrentView() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar == null || (i16 = this.F1) == -1) {
            SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        View viewE = diVar.e(i16);
        SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return viewE;
    }

    public List<nu2> getFlipList() {
        SnsMethodCalculate.markStartTimeMs("getFlipList", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        List<nu2> list = this.f157435x1;
        SnsMethodCalculate.markEndTimeMs("getFlipList", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return list;
    }

    public com.tencent.mm.storage.w6 getFromScene() {
        SnsMethodCalculate.markStartTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        com.tencent.mm.storage.w6 w6Var = this.C;
        SnsMethodCalculate.markEndTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return w6Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public MMViewPager getGallery() {
        SnsMethodCalculate.markStartTimeMs("getGallery", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = this.W;
        SnsMethodCalculate.markEndTimeMs("getGallery", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return mMViewPager;
    }

    public SnsTimelineImgBottomBar getImgBottomBarView() {
        SnsMethodCalculate.markStartTimeMs("getImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        View currentView = getCurrentView();
        if (!(currentView instanceof ViewGroup)) {
            SnsMethodCalculate.markEndTimeMs("getImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) currentView;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof SnsTimelineImgBottomBar) {
                SnsTimelineImgBottomBar snsTimelineImgBottomBar = (SnsTimelineImgBottomBar) childAt;
                SnsMethodCalculate.markEndTimeMs("getImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                return snsTimelineImgBottomBar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return null;
    }

    public int getNumOfFileExist() {
        SnsMethodCalculate.markStartTimeMs("getNumOfFileExist", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int i16 = 0;
        int i17 = 0;
        for (nu2 nu2Var : this.f157435x1) {
            com.tencent.mm.plugin.sns.model.l4.Na();
            if (com.tencent.mm.vfs.w6.k(com.tencent.mm.plugin.sns.model.i1.l(nu2Var.f406016d))) {
                i16++;
            }
            i17++;
            if (i17 > 9) {
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getNumOfFileExist", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public int getPosition() {
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int i16 = this.F1;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return i16;
    }

    public int getSelectCount() {
        SnsMethodCalculate.markStartTimeMs("getSelectCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int size = this.Z1.size();
        SnsMethodCalculate.markEndTimeMs("getSelectCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return size;
    }

    public String getSelectId() {
        SnsMethodCalculate.markStartTimeMs("getSelectId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        nu2 selectItem = getSelectItem();
        if (selectItem == null) {
            SnsMethodCalculate.markEndTimeMs("getSelectId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        String str = selectItem.f406017e;
        SnsMethodCalculate.markEndTimeMs("getSelectId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return str;
    }

    public nu2 getSelectItem() {
        SnsMethodCalculate.markStartTimeMs("getSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = this.W;
        if (mMViewPager == null || this.f157425p0 == null) {
            SnsMethodCalculate.markEndTimeMs("getSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        nu2 nu2VarL = this.f157425p0.l(mMViewPager.getCurrentItem());
        SnsMethodCalculate.markEndTimeMs("getSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return nu2VarL;
    }

    public FlexibleLivePhotoView getSelectLivePhotoView() {
        q84 q84Var;
        SnsMethodCalculate.markStartTimeMs("getSelectLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        nu2 selectItem = getSelectItem();
        if (selectItem == null || (q84Var = selectItem.f406016d) == null || !S(q84Var)) {
            SnsMethodCalculate.markEndTimeMs("getSelectLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) P(getSelectPos()).first;
        SnsMethodCalculate.markEndTimeMs("getSelectLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return flexibleLivePhotoView;
    }

    public int getSelectPos() {
        SnsMethodCalculate.markStartTimeMs("getSelectPos", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = this.W;
        if (mMViewPager == null) {
            SnsMethodCalculate.markEndTimeMs("getSelectPos", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return -1;
        }
        int currentItem = mMViewPager.getCurrentItem();
        SnsMethodCalculate.markEndTimeMs("getSelectPos", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return currentItem;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public String getSelectedMediaId() {
        SnsMethodCalculate.markStartTimeMs("getSelectedMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        q84 cntMedia = getCntMedia();
        if (cntMedia == null) {
            SnsMethodCalculate.markEndTimeMs("getSelectedMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return null;
        }
        String str = cntMedia.f408099d;
        SnsMethodCalculate.markEndTimeMs("getSelectedMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return str;
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public long getSnsId() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        di diVar = this.f157425p0;
        if (diVar == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 0L;
        }
        nu2 nu2VarL = diVar.l(this.W.getCurrentItem());
        String str = nu2VarL == null ? "" : nu2VarL.f406017e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return 0L;
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        long j16 = snsInfoJ1 != null ? snsInfoJ1.field_snsId : 0L;
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return j16;
    }

    public float getWidthModHeight() {
        SnsMethodCalculate.markStartTimeMs("getWidthModHeight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        float f16 = this.f157438z1;
        SnsMethodCalculate.markEndTimeMs("getWidthModHeight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return f16;
    }

    public void h0() {
        SnsMethodCalculate.markStartTimeMs("showImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsTimelineImgBottomBar imgBottomBarView = getImgBottomBarView();
        if (imgBottomBarView != null && imgBottomBarView.getVisibility() == 8) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "showImgBottomBarView >> position: %d", Integer.valueOf(getPosition()));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(imgBottomBarView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "showImgBottomBarView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            imgBottomBarView.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(imgBottomBarView, "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "showImgBottomBarView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(imgBottomBarView, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "showImgBottomBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imgBottomBarView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(imgBottomBarView, "com/tencent/mm/plugin/sns/ui/SnsInfoFlip", "showImgBottomBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imgBottomBarView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
        SnsMethodCalculate.markEndTimeMs("showImgBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public boolean i(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("dispatchXY", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("dispatchXY", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return true;
    }

    public void i0(nu2 nu2Var) {
        SnsMethodCalculate.markStartTimeMs("showTranlateLongClickBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        ph phVar = this.N1;
        phVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showMenuForOCRTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        if (nu2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageTransSheetManager", "showMenuForOCRTranslateResult item is NULL", null);
            SnsMethodCalculate.markEndTimeMs("showMenuForOCRTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(phVar.f160193a, 0, false);
            i1Var.f198461i = new nh(phVar);
            i1Var.f198469q = new oh(phVar, nu2Var);
            i1Var.u();
            SnsMethodCalculate.markEndTimeMs("showMenuForOCRTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        }
        SnsMethodCalculate.markEndTimeMs("showTranlateLongClickBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public final void j0(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("touchView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (view2 != null && view != null) {
            Rect rect = new Rect();
            view2.getGlobalVisibleRect(rect);
            if (rect.bottom - rect.top > 0) {
                this.W1.setRealViewHeight(r7 - r3);
                this.W1.setViewRect(rect);
            }
            this.W1.b(view);
        }
        SnsMethodCalculate.markEndTimeMs("touchView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onCenterChanged(PointF pointF, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCenterChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("onCenterChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.ScaleChangeReportListener
    public void onDoubleClickScale(float f16) {
        SnsMethodCalculate.markStartTimeMs("onDoubleClickScale", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        gx3.w0.f256930a.a(1, f16);
        SnsMethodCalculate.markEndTimeMs("onDoubleClickScale", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.ScaleChangeReportListener
    public void onFingerScaleEnd(float f16) {
        SnsMethodCalculate.markStartTimeMs("onFingerScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        gx3.w0.f256930a.a(2, f16);
        SnsMethodCalculate.markEndTimeMs("onFingerScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView, com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        String str2;
        SnsInfoFlip snsInfoFlip;
        q84 q84Var;
        String str3;
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        super.onImageFinish(str, i16, z16);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Boolean.valueOf(this.f157425p0 == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "onImageFinish, mediaId: %s,downloadType:%d isOK: %s, null == adapter: %s.", objArr);
        di diVar = this.f157425p0;
        if (diVar == null) {
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        final q84 q84Var2 = diVar.l(this.W.getCurrentItem()).f406016d;
        if (!z16 && q84Var2 != null && (str3 = q84Var2.f408099d) != null && str3.equals(str)) {
            Context context = this.V;
            co.a.makeText(context, context.getString(R.string.j_9), 0).show();
            this.D1 = str;
        }
        int i17 = z16 ? 1 : 3;
        if (this.G1) {
            SnsMethodCalculate.markStartTimeMs("recordLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            SnsMethodCalculate.markStartTimeMs("getMediaObjWithMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            Iterator it = this.f157435x1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("getMediaObjWithMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    q84Var = null;
                    break;
                } else {
                    nu2 nu2Var = (nu2) it.next();
                    if (nu2Var.f406016d.f408099d.equals(str)) {
                        q84Var = nu2Var.f406016d;
                        SnsMethodCalculate.markEndTimeMs("getMediaObjWithMediaId", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        break;
                    }
                }
            }
            if (q84Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoFlip", "BigImageReport recordEnd, mediaId: %s no in item", str);
                SnsMethodCalculate.markEndTimeMs("recordLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport recordLoadEnd, result:%d, mediaId:%s downloadType:%d", Integer.valueOf(i17), str, Integer.valueOf(i16));
                String strA0 = a0(str, i16);
                HashMap map = this.f157422a2;
                if (map.containsKey(strA0)) {
                    zh zhVar = (zh) map.remove(strA0);
                    if (zhVar == null) {
                        SnsMethodCalculate.markEndTimeMs("recordLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport infoMap has key: %s", strA0);
                        e0(zhVar, i17);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsInfoFlip", "BigImageReport infoMap no has key: %s", strA0);
                }
                HashMap map2 = this.f157423b2;
                if (map2.containsKey(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "BigImageReport need to load info to remove: %s", str);
                    map2.remove(str);
                }
                SnsMethodCalculate.markEndTimeMs("recordLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            }
        }
        if (q84Var2 != null && (str2 = q84Var2.f408099d) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "img download finish, refresh ui, media id: %s. and mediaLocal id %s", str2, Integer.valueOf(q84Var2.f408116s));
            di diVar2 = this.f157425p0;
            diVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            SnsInfoFlip snsInfoFlip2 = diVar2.f158385r;
            int size = D(snsInfoFlip2).size();
            int i18 = 0;
            while (true) {
                if (i18 >= size) {
                    SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    break;
                }
                nu2 nu2VarL = diVar2.l(i18);
                if (nu2VarL != null && nu2VarL.f406016d.f408099d.equals(str)) {
                    if (!snsInfoFlip2.S(nu2VarL.f406016d)) {
                        diVar2.s(i18, i16, str, z16);
                        SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                        break;
                    }
                    FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) snsInfoFlip2.P(i18).first;
                    if (flexibleLivePhotoView != null) {
                        SnsMethodCalculate.markStartTimeMs("updateLivePhotoViewByLoadBigImageFinish", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                        snsInfoFlip = snsInfoFlip2;
                        flexibleLivePhotoView.m("updateLivePhotoViewByLoadBigImageFinish isOk: " + z16);
                        if (!z16) {
                            flexibleLivePhotoView.f159295w = tz3.f.f368342f;
                            View view = flexibleLivePhotoView.f159281f;
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleLivePhotoView", "updateLivePhotoViewByLoadBigImageFinish", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleLivePhotoView", "updateLivePhotoViewByLoadBigImageFinish", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        } else if (flexibleLivePhotoView.f159295w == tz3.f.f368341e) {
                            flexibleLivePhotoView.p();
                        }
                        SnsMethodCalculate.markEndTimeMs("updateLivePhotoViewByLoadBigImageFinish", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                    } else {
                        snsInfoFlip = snsInfoFlip2;
                    }
                } else {
                    snsInfoFlip = snsInfoFlip2;
                }
                i18++;
                snsInfoFlip2 = snsInfoFlip;
            }
            if (q84Var2.f408099d.equals(str) && this.H1) {
                if (q84Var2.X != null) {
                    Context context2 = this.V;
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsInfoFlip$$c
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i19) {
                            int i26 = SnsInfoFlip.f157421c2;
                            SnsInfoFlip snsInfoFlip3 = this.f157442d;
                            snsInfoFlip3.getClass();
                            SnsMethodCalculate.markStartTimeMs("lambda$onImageFinish$2", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            snsInfoFlip3.o(q84Var2);
                            SnsMethodCalculate.markEndTimeMs("lambda$onImageFinish$2", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        }
                    };
                    SnsMethodCalculate.markStartTimeMs("showEditLiveAlert", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper");
                    kotlin.jvm.internal.o.g(context2, "context");
                    tw4.e1.B(context2, is4.a.r(context2, R.string.o9i), "", is4.a.r(context2, R.string.o9h), is4.a.r(context2, R.string.sg), false, onClickListener, a14.c.f576d);
                    SnsMethodCalculate.markEndTimeMs("showEditLiveAlert", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper");
                } else {
                    o(q84Var2);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onScaleChanged(float f16, float f17, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScaleChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("onScaleChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onScaleFinish(float f16) {
        SnsMethodCalculate.markStartTimeMs("onScaleFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("getSnsImageLoadScaleLimit", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        float fMa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_sns_image_load_scale_limit, 1.1f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.SnsConfig", "getSnsImageLoadScaleLimit:" + fMa, null);
        SnsMethodCalculate.markEndTimeMs("getSnsImageLoadScaleLimit", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (f16 >= fMa) {
            q84 mediaObj = getMediaObj();
            if (mediaObj == null) {
                SnsMethodCalculate.markEndTimeMs("onScaleFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                return;
            }
            di diVar = this.f157425p0;
            SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            int iM = diVar.m(mediaObj);
            SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            if (iM == 3 || iM == 4) {
                di diVar2 = this.f157425p0;
                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                HashSet hashSet = diVar2.f158380m;
                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                if (hashSet.contains(mediaObj.f408099d)) {
                    SnsMethodCalculate.markEndTimeMs("onScaleFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    return;
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "start load uhd image id:%s", mediaObj.f408099d);
                di diVar3 = this.f157425p0;
                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                HashSet hashSet2 = diVar3.f158380m;
                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                hashSet2.add(mediaObj.f408099d);
                com.tencent.mm.storage.w6 w6Var = this.C;
                int i16 = getSelectItem().f406018f;
                com.tencent.mm.storage.w6 w6Var2 = new com.tencent.mm.storage.w6(w6Var.f183870a);
                w6Var2.f183871b = i16;
                boolean zP0 = com.tencent.mm.plugin.sns.model.l4.Na().p0(mediaObj, 2, w6Var2, mediaObj.N);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", "onScaleFinish to load uhd image %b", Boolean.valueOf(zP0));
                if (!zP0) {
                    SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(getSelectItem().f406017e);
                    c0(snsInfoJ1 != null ? pw3.x0.t0(snsInfoJ1.field_snsId) : "", mediaObj, getSelectItem().f406019g, 10, 2, 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScaleFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView, com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        q84 q84Var;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        super.onSightFinish(str, z16);
        StringBuilder sb6 = new StringBuilder("onSightFinish ");
        sb6.append(str);
        sb6.append(" ");
        sb6.append(z16);
        sb6.append(" ");
        sb6.append(this.f157425p0 == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoFlip", sb6.toString(), null);
        di diVar = this.f157425p0;
        if (diVar == null) {
            SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            return;
        }
        if (!z16 && diVar.l(this.W.getCurrentItem()) != null && (q84Var = this.f157425p0.l(this.W.getCurrentItem()).f406016d) != null && (str2 = q84Var.f408099d) != null && str2.equals(str)) {
            Context context = this.V;
            co.a.makeText(context, context.getString(R.string.j__), 0).show();
            this.D1 = str;
        }
        this.f157425p0.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    @Override // com.tencent.mm.plugin.sns.ui.FlipView
    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        boolean z16 = this.G1;
        SnsMethodCalculate.markEndTimeMs("isFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        return z16;
    }

    public void setCurrentImageView(tw4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("setCurrentImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157434x0 = f0Var;
        SnsMethodCalculate.markEndTimeMs("setCurrentImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setEnableHorLongBmpMode(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnableHorLongBmpMode", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157432v1 = z16;
        SnsMethodCalculate.markEndTimeMs("setEnableHorLongBmpMode", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setEnableSingleClickOver(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnableSingleClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157433w1 = z16;
        SnsMethodCalculate.markEndTimeMs("setEnableSingleClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setFirstItemLoadListener(ai aiVar) {
        SnsMethodCalculate.markStartTimeMs("setFirstItemLoadListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.U1 = aiVar;
        SnsMethodCalculate.markEndTimeMs("setFirstItemLoadListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setFromScene(com.tencent.mm.storage.w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("setFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.C = w6Var;
        SnsMethodCalculate.markEndTimeMs("setFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setGalleyLongClickOverListener(tw4.b8 b8Var) {
        SnsMethodCalculate.markStartTimeMs("setGalleyLongClickOverListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.R1 = b8Var;
        SnsMethodCalculate.markEndTimeMs("setGalleyLongClickOverListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setInfoType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setInfoType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("setInfoType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setIsAd(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157436y0 = z16;
        SnsMethodCalculate.markEndTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setIsFromMainTimeline(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.G1 = z16;
        SnsMethodCalculate.markEndTimeMs("setIsFromMainTimeline", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setIsSoonEnterPhotoEditUI(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsSoonEnterPhotoEditUI", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.H1 = z16;
        SnsMethodCalculate.markEndTimeMs("setIsSoonEnterPhotoEditUI", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setItems(List<nu2> list) {
        SnsMethodCalculate.markStartTimeMs("setItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157435x1 = list;
        SnsMethodCalculate.markEndTimeMs("setItems", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setOnDeleteAllAction(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("setOnDeleteAllAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.B1 = runnable;
        SnsMethodCalculate.markEndTimeMs("setOnDeleteAllAction", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setOnPageScrollChangeListener(bi biVar) {
        SnsMethodCalculate.markStartTimeMs("setOnPageScrollChangeListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.T1 = biVar;
        SnsMethodCalculate.markEndTimeMs("setOnPageScrollChangeListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setOnPageSelectListener(ci ciVar) {
        SnsMethodCalculate.markStartTimeMs("setOnPageSelectListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.S1 = ciVar;
        SnsMethodCalculate.markEndTimeMs("setOnPageSelectListener", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setShowLongClickMenu(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowLongClickMenu", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157424l1 = z16;
        SnsMethodCalculate.markEndTimeMs("setShowLongClickMenu", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setShowPageControl(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowPageControl", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157429s1 = z16;
        SnsMethodCalculate.markEndTimeMs("setShowPageControl", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setShowTitle(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShowTitle", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157431u1 = z16;
        SnsMethodCalculate.markEndTimeMs("setShowTitle", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setTouchFinish(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setTouchFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f157430t1 = z16;
        SnsMethodCalculate.markEndTimeMs("setTouchFinish", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setUIFromScene(int i16) {
        SnsMethodCalculate.markStartTimeMs("setUIFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.D = i16;
        SnsMethodCalculate.markEndTimeMs("setUIFromScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setUseFixAnimation(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setUseFixAnimation", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.L1 = z16;
        SnsMethodCalculate.markEndTimeMs("setUseFixAnimation", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public void setVideoScene(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVideoScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.J1 = i16;
        SnsMethodCalculate.markEndTimeMs("setVideoScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
    }

    public SnsInfoFlip(Context context) throws Resources.NotFoundException {
        super(context);
        this.f157436y0 = false;
        this.f157424l1 = true;
        this.f157426p1 = new HashMap();
        this.f157427q1 = new HashMap();
        this.f157428r1 = new HashMap();
        this.f157429s1 = false;
        this.f157430t1 = false;
        this.f157431u1 = false;
        this.f157432v1 = false;
        this.f157433w1 = true;
        this.f157437y1 = true;
        this.f157438z1 = 1.0f;
        this.B1 = null;
        this.C1 = new com.tencent.mm.sdk.platformtools.q3();
        this.D1 = "";
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = false;
        this.H1 = false;
        this.I1 = 0L;
        this.J1 = 0;
        this.K1 = true;
        this.L1 = false;
        this.M1 = new HashMap();
        this.N1 = null;
        this.O1 = 0;
        this.P1 = false;
        this.R1 = null;
        this.V1 = new HashMap();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = new HashSet();
        this.f157422a2 = new HashMap();
        this.f157423b2 = new HashMap();
        p(context);
    }
}
