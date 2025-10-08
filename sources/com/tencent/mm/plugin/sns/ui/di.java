package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsFlipUIEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public class di extends tw4.q8 {

    /* renamed from: g */
    public final Context f158377g;

    /* renamed from: h */
    public final boolean f158378h;

    /* renamed from: n */
    public String f158381n;

    /* renamed from: r */
    public final /* synthetic */ SnsInfoFlip f158385r;

    /* renamed from: i */
    public final HashMap f158379i = new HashMap();

    /* renamed from: m */
    public final HashSet f158380m = new HashSet();

    /* renamed from: o */
    public final Map f158382o = new HashMap();

    /* renamed from: p */
    public final tz3.e0 f158383p = new tz3.e0();

    /* renamed from: q */
    public boolean f158384q = false;

    public di(SnsInfoFlip snsInfoFlip, Context context) {
        this.f158385r = snsInfoFlip;
        this.f158377g = context;
        SnsInfoFlip.D(snsInfoFlip).size();
        this.f158378h = ((pt.a) ((qt.e) bv4.n0.c(qt.e.class))).da();
    }

    @Override // tw4.q8
    public MultiTouchImageView c(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "position : %d getMultiTouchImageViewByPosition view is null.", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        ji jiVar = (ji) viewE.getTag();
        if (jiVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "position : %d getMultiTouchImageViewByPosition holder is null.", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        if (z16 && jiVar.f159588d.getVisibility() == 8) {
            SnsMethodCalculate.markEndTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        MultiTouchImageView multiTouchImageView = jiVar.f159588d;
        SnsMethodCalculate.markEndTimeMs("getMultiTouchImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return multiTouchImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tw4.q8
    public Object d(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException, NumberFormatException, IOException {
        androidx.lifecycle.c1 c1VarA;
        View view2;
        View view3;
        androidx.lifecycle.c1 c1VarA2;
        OnlineVideoView onlineVideoView;
        ViewGroup viewGroup2;
        FlexibleVideoView flexibleVideoView;
        Object tag;
        int iAbs;
        View view4;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        q84 q84Var = l(i16).f406016d;
        FlexibleVideoView flexibleVideoView2 = null;
        if (q84Var.f408100e == 6) {
            SnsMethodCalculate.markStartTimeMs("fillViewOnlineSight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            nu2 nu2VarL = l(i16);
            if (nu2VarL == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill online sight view, but flip item is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewOnlineSight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            } else {
                String str = nu2VarL.f406017e;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    WeakReference weakReference = (WeakReference) ((HashMap) this.f158382o).get(str);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA2 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    nz3.p pVarO3 = ((pz3.f) ((pz3.g) c1VarA2).C3(pz3.f.class)).O3(str);
                    if (pVarO3 == null || !fz3.d.f234378a.c(pVarO3.m1())) {
                        if (weakReference == null || weakReference.get() == null) {
                            onlineVideoView = new OnlineVideoView(this.f158377g, (AttributeSet) null);
                            ((HashMap) this.f158382o).put(str, new WeakReference(onlineVideoView));
                        } else {
                            onlineVideoView = (OnlineVideoView) weakReference.get();
                        }
                        onlineVideoView.getClass();
                        SnsMethodCalculate.markStartTimeMs("enableSnsEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.J1 = null;
                        onlineVideoView.K1 = true;
                        SnsMethodCalculate.markEndTimeMs("enableSnsEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, this.f158381n)) {
                            n(i16);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "return online sight view %d parent id %s.", Integer.valueOf(onlineVideoView.hashCode()), nu2VarL.f406017e);
                        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
                        if (snsInfoJ1 != null) {
                            SnsInfoFlip snsInfoFlip = this.f158385r;
                            SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            int i17 = snsInfoFlip.J1;
                            SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            onlineVideoView.setScene(i17);
                            onlineVideoView.setSessionId(new rj.v(rg0.j1.b().h()).toString() + "_" + System.currentTimeMillis());
                            onlineVideoView.setSessionTimestamp(System.currentTimeMillis());
                            onlineVideoView.setSnsId(pw3.x0.t0(snsInfoJ1.field_snsId));
                            onlineVideoView.setFilePath(com.tencent.mm.plugin.sns.model.d7.p(nu2VarL.f406016d));
                            onlineVideoView.setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
                            if (gp.b.y()) {
                                onlineVideoView.setMute(true);
                            }
                        }
                        viewGroup2 = onlineVideoView;
                    } else {
                        if (weakReference == null || weakReference.get() == null || !(weakReference.get() instanceof FlexibleVideoView)) {
                            if (((HashMap) this.f158382o).size() >= 3) {
                                Map.Entry entry = null;
                                int i18 = 0;
                                for (Map.Entry entry2 : ((HashMap) this.f158382o).entrySet()) {
                                    View view5 = (View) ((WeakReference) entry2.getValue()).get();
                                    if (view5 != null && (tag = view5.getTag(R.id.s6v)) != null && (iAbs = Math.abs(((Integer) tag).intValue() - i16)) > i18) {
                                        entry = entry2;
                                        i18 = iAbs;
                                    }
                                }
                                if (entry != null && (((WeakReference) entry.getValue()).get() instanceof FlexibleVideoView)) {
                                    ((HashMap) this.f158382o).remove(entry.getKey());
                                    flexibleVideoView2 = (FlexibleVideoView) ((WeakReference) entry.getValue()).get();
                                }
                            }
                            if (flexibleVideoView2 == null) {
                                flexibleVideoView = new FlexibleVideoView(this.f158377g);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "new video view pos:%d", Integer.valueOf(i16));
                            } else {
                                flexibleVideoView = flexibleVideoView2;
                            }
                            ((HashMap) this.f158382o).put(str, new WeakReference(flexibleVideoView));
                        } else {
                            flexibleVideoView = (FlexibleVideoView) weakReference.get();
                        }
                        flexibleVideoView.q(false, true, true);
                        flexibleVideoView.setTag(R.id.s6v, Integer.valueOf(i16));
                        boolean zY = gp.b.y();
                        SnsInfoFlip snsInfoFlip2 = this.f158385r;
                        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        int i19 = snsInfoFlip2.J1;
                        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        flexibleVideoView.o(pVarO3, false, com.tencent.mm.pluginsdk.ui.k1.CONTAIN, zY, true, true, R.color.a9e, new ty3.k(i19, new rj.v(rg0.j1.b().h()) + "_" + System.currentTimeMillis(), System.currentTimeMillis()));
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, this.f158381n)) {
                            n(i16);
                        }
                        if (flexibleVideoView.getParent() != null) {
                            ((ViewGroup) flexibleVideoView.getParent()).removeAllViews();
                        }
                        ViewGroup frameLayout = new FrameLayout(this.f158377g);
                        frameLayout.addView(flexibleVideoView, new FrameLayout.LayoutParams(-1, -1));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "return online sight view %d parent id %s.", Integer.valueOf(frameLayout.hashCode()), nu2VarL.f406017e);
                        viewGroup2 = frameLayout;
                    }
                    SnsMethodCalculate.markEndTimeMs("fillViewOnlineSight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    view4 = viewGroup2;
                    SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    return view4;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill online sight view, but sns local id is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewOnlineSight", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            }
            view4 = view;
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return view4;
        }
        if (q84Var.X == null) {
            View viewK = k(i16, view, viewGroup, false);
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return viewK;
        }
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("isLocalLivePhoto", "com.tencent.mm.plugin.sns.data.SnsUtil");
        boolean zStartsWith = q84Var.f408099d.startsWith("pre_temp_sns_live_photo");
        SnsMethodCalculate.markEndTimeMs("isLocalLivePhoto", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (zStartsWith) {
            SnsMethodCalculate.markStartTimeMs("fillViewMMLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Boolean.valueOf(view == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "fill fillView LivePhotoView %d convert view is null %b.", objArr);
            if (l(i16) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill livePhoto view, but flip item is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewMMLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            } else {
                q84 q84Var2 = l(i16).f406016d;
                if (q84Var2 != null) {
                    Context context = this.f158377g;
                    String tips = is4.a.r(context, R.string.o9s);
                    kotlin.jvm.internal.o.g(tips, "tips");
                    bz0.d dVar = new bz0.d(true, null, true, false, true, tips, false, null, true, null);
                    long j16 = Long.parseLong(q84Var2.f408099d.substring(23));
                    boolean zK = com.tencent.mm.vfs.w6.k(q84Var2.X.f408102g);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "fillViewMMLivePhotoView >> isParsed: %b, mediaId: %d\uff0cvideoPath: %s", Boolean.valueOf(zK), Long.valueOf(j16), q84Var2.X.f408102g);
                    zy0.c cVarDa = ((br.u) ((vj.w7) bv4.n0.c(vj.w7.class))).da(new bz0.a(dVar, new bz0.c(1, q84Var2.f408104i, Boolean.valueOf(zK).booleanValue(), q84Var2.X.f408102g, Long.valueOf(j16), new ei(this), null)), context);
                    cVarDa.setTagViewCallback(new fi(this));
                    View view6 = (View) cVarDa;
                    view6.setTag(R.id.s6v, Integer.valueOf(i16));
                    ((zy0.b) cVarDa).d();
                    if (view6.getParent() != null) {
                        ((ViewGroup) view6.getParent()).removeAllViews();
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.addView(view6, new FrameLayout.LayoutParams(-1, -1));
                    SnsMethodCalculate.markEndTimeMs("fillViewMMLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    view3 = frameLayout2;
                    SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    return view3;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill livePhotoView sight view, but media is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewMMLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            }
            view3 = view;
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return view3;
        }
        SnsMethodCalculate.markStartTimeMs("fillViewLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(i16);
        objArr2[1] = Boolean.valueOf(view == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "fill fillView LivePhotoView %d convert view is null %b.", objArr2);
        nu2 nu2VarL2 = l(i16);
        if (nu2VarL2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill livePhoto view, but flip item is null.", null);
            SnsMethodCalculate.markEndTimeMs("fillViewLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        } else {
            String str2 = nu2VarL2.f406017e;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill livePhotoView sight view, but sns local id is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            } else {
                q84 q84Var3 = l(i16).f406016d;
                if (q84Var3 != null) {
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    nz3.p pVarO32 = ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).O3(str2);
                    String strF1 = pVarO32 != null ? pVarO32.f1() : "";
                    Context context2 = this.f158377g;
                    boolean zC = SnsInfoFlip.C(this.f158385r);
                    int iHashCode = this.f158377g.hashCode();
                    com.tencent.mm.storage.w6 w6Var = this.f158385r.C;
                    int i26 = l(i16).f406018f;
                    com.tencent.mm.storage.w6 w6Var2 = new com.tencent.mm.storage.w6(w6Var.f183870a);
                    w6Var2.f183871b = i26;
                    boolean zF = SnsInfoFlip.F(this.f158385r);
                    boolean z16 = !SnsInfoFlip.O(this.f158385r);
                    SnsMethodCalculate.markStartTimeMs("getLivePhotoReportScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    SnsInfoFlip snsInfoFlip3 = this.f158385r;
                    int i27 = !SnsInfoFlip.O(snsInfoFlip3) ? 3 : SnsInfoFlip.F(snsInfoFlip3) ? 1 : 2;
                    SnsMethodCalculate.markEndTimeMs("getLivePhotoReportScene", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    final FlexibleLivePhotoView flexibleLivePhotoView = new FlexibleLivePhotoView(context2, q84Var3, i16, zC, iHashCode, w6Var2, zF, pVarO32, z16, i27, new di$$a(this, i16, strF1), new gi(this, i16));
                    flexibleLivePhotoView.setTag(R.id.s6v, Integer.valueOf(i16));
                    flexibleLivePhotoView.p();
                    if (flexibleLivePhotoView.getParent() != null) {
                        ((ViewGroup) flexibleLivePhotoView.getParent()).removeAllViews();
                    }
                    FrameLayout frameLayout3 = new FrameLayout(this.f158377g);
                    frameLayout3.addView(flexibleLivePhotoView, new FrameLayout.LayoutParams(-1, -1));
                    if (SnsInfoFlip.O(this.f158385r)) {
                        SnsMethodCalculate.markStartTimeMs("fillBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                        Context context3 = this.f158377g;
                        SnsTimelineImgBottomBar snsTimelineImgBottomBar = new SnsTimelineImgBottomBar(context3);
                        SnsInfoFlip snsInfoFlip4 = this.f158385r;
                        snsTimelineImgBottomBar.a(q84Var3, snsInfoFlip4.getSnsId());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 8388691;
                        if (SnsInfoFlip.z(snsInfoFlip4).getVisibility() == 0) {
                            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            int i28 = snsInfoFlip4.O1;
                            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            layoutParams.bottomMargin = i28 + is4.a.h(context3, R.dimen.ais);
                        } else {
                            layoutParams.bottomMargin = is4.a.b(context3, 16) + com.tencent.mm.ui.nk.c(snsInfoFlip4.getContext());
                        }
                        frameLayout3.addView(snsTimelineImgBottomBar, layoutParams);
                        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        boolean z17 = snsInfoFlip4.Y1;
                        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        if (z17) {
                            snsTimelineImgBottomBar.setVisibility(0);
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            snsInfoFlip4.Y1 = true;
                            SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                            snsTimelineImgBottomBar.setVisibility(8);
                        }
                        SnsMethodCalculate.markEndTimeMs("fillBottomBarView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                        snsTimelineImgBottomBar.setLivePhotoTagClickCallback(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.di$$b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view7) {
                                SnsMethodCalculate.markStartTimeMs("lambda$fillViewLivePhotoView$1", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                                Object obj = new Object();
                                ArrayList arrayList = new ArrayList();
                                FlexibleLivePhotoView flexibleLivePhotoView2 = flexibleLivePhotoView;
                                arrayList.add(flexibleLivePhotoView2);
                                arrayList.add(view7);
                                Object[] array = arrayList.toArray();
                                arrayList.clear();
                                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsInfoFlip$SnsGalleryAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
                                flexibleLivePhotoView2.n();
                                ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsInfoFlip$SnsGalleryAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                                SnsMethodCalculate.markEndTimeMs("lambda$fillViewLivePhotoView$1", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                            }
                        });
                    }
                    q(i16);
                    SnsMethodCalculate.markEndTimeMs("fillViewLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    view2 = frameLayout3;
                    SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    return view2;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "fill livePhotoView sight view, but media is null.", null);
                SnsMethodCalculate.markEndTimeMs("fillViewLivePhotoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            }
        }
        view2 = view;
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return view2;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("destroyItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        View view = (View) obj;
        viewGroup.removeView(view);
        r(view);
        super.destroyItem(viewGroup, i16, obj);
        SnsMethodCalculate.markEndTimeMs("destroyItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    @Override // tw4.q8
    public WxImageView f(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "position : %d getWxImageViewByPosition view is null.", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        ji jiVar = (ji) viewE.getTag();
        if (jiVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "position : %d getWxImageViewByPosition holder is null.", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        if (z16 && jiVar.f159589e.getVisibility() == 8) {
            SnsMethodCalculate.markEndTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        WxImageView wxImageView = jiVar.f159589e;
        SnsMethodCalculate.markEndTimeMs("getWxImageViewByPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return wxImageView;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        SnsInfoFlip snsInfoFlip = this.f158385r;
        int size = SnsInfoFlip.D(snsInfoFlip) == null ? 0 : SnsInfoFlip.D(snsInfoFlip).size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return size;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        SnsMethodCalculate.markStartTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        if (this.f158384q) {
            SnsMethodCalculate.markEndTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return -2;
        }
        int itemPosition = super.getItemPosition(obj);
        SnsMethodCalculate.markEndTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return itemPosition;
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "adapter clear.", null);
        Map map = this.f158382o;
        Iterator it = ((HashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (view instanceof FlexibleVideoView) {
                ((FlexibleVideoView) view).q(false, false, true);
            }
        }
        ((HashMap) map).clear();
        this.f158383p.e();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    public final void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        q84 q84Var = l(i16).f406016d;
        com.tencent.mm.storage.w6 w6Var = this.f158385r.C;
        int i17 = l(i16).f406018f;
        com.tencent.mm.storage.w6 w6Var2 = new com.tencent.mm.storage.w6(w6Var.f183870a);
        w6Var2.f183871b = i17;
        if (q84Var.f408100e != 2) {
            SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        boolean zE = com.tencent.mm.plugin.sns.storage.r2.e(l(i16).f406017e);
        com.tencent.mm.plugin.sns.model.l4.Na().p0(q84Var, m(q84Var), w6Var2, zE);
        SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05c2  */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View k(final int r35, android.view.View r36, android.view.ViewGroup r37, boolean r38) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.di.k(int, android.view.View, android.view.ViewGroup, boolean):android.view.View");
    }

    public nu2 l(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        SnsInfoFlip snsInfoFlip = this.f158385r;
        if (i16 >= SnsInfoFlip.D(snsInfoFlip).size() || i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return null;
        }
        nu2 nu2Var = (nu2) SnsInfoFlip.D(snsInfoFlip).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return nu2Var;
    }

    public final int m(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        if (TextUtils.isEmpty(q84Var.f408099d) || q84Var.N) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "getMediaDownloadType big1 id:%s", q84Var.f408099d);
            SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return 0;
        }
        HashMap map = this.f158379i;
        if (map.containsKey(q84Var.f408099d)) {
            int iIntValue = ((Integer) map.get(q84Var.f408099d)).intValue();
            SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return iIntValue;
        }
        if (TextUtils.isEmpty(q84Var.f408130y0)) {
            map.put(q84Var.f408099d, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "getMediaDownloadType big2 id:%s", q84Var.f408099d);
            SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return 0;
        }
        if (com.tencent.mm.vfs.w6.k(com.tencent.mm.plugin.sns.model.i1.u(q84Var))) {
            map.put(q84Var.f408099d, 2);
            SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return 2;
        }
        int iN = fz3.d.f234378a.n();
        if ((iN == 4 || iN == 1) && TextUtils.isEmpty(q84Var.f408119t1)) {
            map.put(q84Var.f408099d, 0);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "hd url is empty", null);
            SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "getMediaDownloadType type:%d id:%s", Integer.valueOf(iN), q84Var.f408099d);
        map.put(q84Var.f408099d, Integer.valueOf(iN));
        SnsMethodCalculate.markEndTimeMs("getMediaDownloadType", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return iN;
    }

    public final void n(int i16) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("notifyOnlineSightPlay", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        nu2 nu2VarL = l(i16);
        if (nu2VarL == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "notify online sight play, but flip item is null.", null);
            SnsMethodCalculate.markEndTimeMs("notifyOnlineSightPlay", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        String str = nu2VarL.f406017e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "notify online sight play, but sns local id is null.", null);
            SnsMethodCalculate.markEndTimeMs("notifyOnlineSightPlay", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "notify online sight play pos %s sns local id %s.", Integer.valueOf(i16), str);
        WeakReference weakReference = (WeakReference) ((HashMap) this.f158382o).get(str);
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "notify online sight play, but view cache is null.", null);
            this.f158381n = str;
            SnsMethodCalculate.markEndTimeMs("notifyOnlineSightPlay", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        View view = (View) weakReference.get();
        if (view instanceof OnlineVideoView) {
            OnlineVideoView onlineVideoView = (OnlineVideoView) view;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "%d notify online sight play video %s.", Integer.valueOf(onlineVideoView.hashCode()), str);
            this.f158381n = null;
            SnsMethodCalculate.markStartTimeMs("regSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.hashCode();
            onlineVideoView.Q1.alive();
            SnsMethodCalculate.markEndTimeMs("regSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.M(nu2VarL.f406016d, nu2VarL.f406017e, nu2VarL.f406018f);
            SnsFlipUIEvent snsFlipUIEvent = new SnsFlipUIEvent();
            dl.qv qvVar = snsFlipUIEvent.f52150g;
            qvVar.f213955b = 1;
            qvVar.f213956c = str;
            snsFlipUIEvent.e();
        } else if (view instanceof FlexibleVideoView) {
            FlexibleVideoView flexibleVideoView = (FlexibleVideoView) view;
            flexibleVideoView.l(false, false, true);
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            nz3.p pVarO3 = ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).O3(str);
            if (pVarO3 != null) {
                this.f158383p.d(this.f158377g, flexibleVideoView, pVarO3);
            }
        } else if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "online sight view is null, do nothing. snsLocalId %s.", str);
            this.f158381n = str;
        }
        SnsMethodCalculate.markEndTimeMs("notifyOnlineSightPlay", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    @Override // androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        this.f158384q = true;
        super.notifyDataSetChanged();
        this.f158384q = false;
        SnsInfoFlip snsInfoFlip = this.f158385r;
        if (SnsInfoFlip.D(snsInfoFlip).size() <= 0) {
            SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            Runnable runnable = snsInfoFlip.B1;
            SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (runnable != null) {
                SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                Runnable runnable2 = snsInfoFlip.B1;
                SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                runnable2.run();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("notifyOnlineSightStop", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "notify online sight stop %s", new com.tencent.mm.sdk.platformtools.c4());
        SnsFlipUIEvent snsFlipUIEvent = new SnsFlipUIEvent();
        dl.qv qvVar = snsFlipUIEvent.f52150g;
        qvVar.f213954a = this.f158377g;
        qvVar.f213956c = this.f158381n;
        qvVar.f213955b = 2;
        snsFlipUIEvent.e();
        this.f158381n = null;
        int i16 = SnsInfoFlip.f157421c2;
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int i17 = this.f158385r.F1;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        p(i17);
        SnsMethodCalculate.markEndTimeMs("notifyOnlineSightStop", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(int i16) {
        SnsMethodCalculate.markStartTimeMs("pauseLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        if (fz3.e.f234392a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "pauseOtherVideoView curPos: %d", Integer.valueOf(i16));
            SparseArray sparseArray = SnsInfoFlip.J(this.f158385r).f367770f;
            for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                Object objValueAt = sparseArray.valueAt(i17);
                if (objValueAt instanceof View) {
                    View childAt = ((ViewGroup) objValueAt).getChildAt(0);
                    if (childAt instanceof FlexibleLivePhotoView) {
                        if (((Integer) childAt.getTag(R.id.s6v)).intValue() != i16) {
                            FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) childAt;
                            SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                            boolean zL = flexibleLivePhotoView.l();
                            flexibleLivePhotoView.B = false;
                            flexibleLivePhotoView.m("pausePlay isPlaying: " + zL);
                            if (zL) {
                                FlexibleVideoView flexibleVideoView = flexibleLivePhotoView.f159282g;
                                flexibleVideoView.k(false);
                                RelativeLayout videoContainer = flexibleVideoView.getVideoContainer();
                                SnsMethodCalculate.markStartTimeMs("aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                                flexibleVideoView.post(new tz3.i(videoContainer, flexibleLivePhotoView));
                                SnsMethodCalculate.markEndTimeMs("aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                            }
                            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                        }
                    } else if ((childAt instanceof zy0.c) && ((Integer) childAt.getTag(R.id.s6v)).intValue() != i16) {
                        ((zy0.b) ((zy0.c) childAt)).b();
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("pauseLivePhotoVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    public final void q(int i16) {
        SnsMethodCalculate.markStartTimeMs("preImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        if (!this.f158378h) {
            SnsMethodCalculate.markEndTimeMs("preImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        SnsInfoFlip snsInfoFlip = this.f158385r;
        if (SnsInfoFlip.J(snsInfoFlip) == null) {
            SnsMethodCalculate.markEndTimeMs("preImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        if (!com.tencent.mm.network.v2.a(this.f158377g)) {
            SnsMethodCalculate.markEndTimeMs("preImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return;
        }
        int i17 = i16 - 1;
        if (i17 >= 0) {
            j(i17);
        }
        int i18 = i16 + 1;
        if (i18 < SnsInfoFlip.J(snsInfoFlip).getCount()) {
            j(i18);
        }
        SnsMethodCalculate.markEndTimeMs("preImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    public final void r(View view) {
        SnsMethodCalculate.markStartTimeMs("releaseVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        if (view instanceof ViewGroup) {
            KeyEvent.Callback childAt = ((ViewGroup) view).getChildAt(0);
            if (childAt instanceof FlexibleLivePhotoView) {
                FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) childAt;
                flexibleLivePhotoView.getClass();
                SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                flexibleLivePhotoView.m("release " + flexibleLivePhotoView.f159296x);
                if (!flexibleLivePhotoView.f159296x) {
                    flexibleLivePhotoView.f159296x = true;
                    flexibleLivePhotoView.f159282g.q(false, false, true);
                    a14.b bVar = flexibleLivePhotoView.f159294v;
                    if (bVar == null) {
                        kotlin.jvm.internal.o.o("shareHelper");
                        throw null;
                    }
                    SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLivePhotoShareHelper", "release", null);
                    bVar.f575i.dead();
                    bVar.f568b.e();
                    kotlinx.coroutines.q2 q2Var = bVar.f572f;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    kotlinx.coroutines.y0.e(bVar.f570d, null, 1, null);
                    SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                }
                SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            } else if (childAt instanceof zy0.c) {
                ((zy0.b) ((zy0.c) childAt)).e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("releaseVideoView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
    }

    public boolean s(int i16, int i17, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        View viewE = e(i16);
        SnsInfoFlip snsInfoFlip = this.f158385r;
        if (SnsInfoFlip.C(snsInfoFlip) && (!SnsInfoFlip.H(snsInfoFlip).containsKey(str) || !((Boolean) SnsInfoFlip.H(snsInfoFlip).get(str)).booleanValue())) {
            k(i16, viewE, null, false);
            SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return true;
        }
        if (viewE != null && c(i16, true) == null && f(i16, true) == null) {
            k(i16, viewE, null, false);
            SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return true;
        }
        if (!this.f158380m.contains(str) || i17 != 10 || !z16) {
            SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "image spec 0 to uhd id:%s", str);
        if (viewE != null) {
            k(i16, viewE, null, true);
            SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "view has been released", null);
        this.f158379i.remove(str);
        SnsMethodCalculate.markEndTimeMs("updateBigImage", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        return false;
    }

    public final void t(final ji jiVar, final int i16, final q84 q84Var, final boolean z16, boolean z17, final boolean z18) throws Resources.NotFoundException, NumberFormatException {
        int i17;
        int i18;
        String str;
        String str2;
        int i19;
        SnsMethodCalculate.markStartTimeMs("useMultiTouchImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        com.tencent.mm.storage.w6 w6Var = this.f158385r.C;
        int i26 = l(i16).f406018f;
        final com.tencent.mm.storage.w6 w6Var2 = new com.tencent.mm.storage.w6(w6Var.f183870a);
        w6Var2.f183871b = i26;
        Object tag = jiVar.f159588d.getTag(R.id.qx1);
        if (tag == null || !((String) tag).equals(q84Var.f408099d)) {
            jiVar.f159588d.setVisibility(8);
            jiVar.f159588d.f186067y = false;
        }
        jiVar.f159588d.setTag(R.id.qx1, q84Var.f408099d);
        jiVar.f159589e.setVisibility(8);
        if (SnsInfoFlip.I(this.f158385r) != null && i16 == SnsInfoFlip.I(this.f158385r).getCurrentItem()) {
            SnsInfoFlip.B(this.f158385r, jiVar.f159588d);
            SnsInfoFlip.A(this.f158385r).e(SnsInfoFlip.C(this.f158385r));
            SnsInfoFlip snsInfoFlip = this.f158385r;
            tw4.f0 f0VarA = SnsInfoFlip.A(snsInfoFlip);
            SnsInfoFlip snsInfoFlip2 = this.f158385r;
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            int i27 = snsInfoFlip2.F1;
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (snsInfoFlip.g0(f0VarA, i27)) {
                jiVar.f159588d.setVisibility(0);
            }
        }
        if (z17) {
            String strL = com.tencent.mm.plugin.sns.model.i1.l(q84Var);
            final String str3 = l(i16).f406021i;
            if (com.tencent.mm.vfs.w6.k(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "useMultiTouchImageView isTranslate result is success, go to show trans img path: %s, position: %d", strL, Integer.valueOf(i16));
                ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.di$$e
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        final di diVar = this.f158394d;
                        String str4 = str3;
                        final int i28 = i16;
                        final ji jiVar2 = jiVar;
                        diVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$useMultiTouchImageView$5", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                        final Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str4, null);
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.di$$g
                            @Override // java.lang.Runnable
                            public final void run() {
                                di diVar2 = diVar;
                                diVar2.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$useMultiTouchImageView$4", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                                Bitmap bitmap = bitmapF;
                                int i29 = i28;
                                if (bitmap != null) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "set translate photo success %d", Integer.valueOf(i29));
                                    ji jiVar3 = jiVar2;
                                    jiVar3.f159588d.setVisibility(0);
                                    MultiTouchImageView multiTouchImageView = jiVar3.f159588d;
                                    int i36 = SnsInfoFlip.f157421c2;
                                    SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                                    boolean z19 = diVar2.f158385r.f157432v1;
                                    SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                                    multiTouchImageView.setEnableHorLongBmpMode(z19);
                                    MultiTouchImageView multiTouchImageView2 = jiVar3.f159588d;
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    multiTouchImageView2.f186055o = width;
                                    multiTouchImageView2.f186056p = height;
                                    jiVar3.f159588d.setImageBitmap(bitmap);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "set translate photo error %d", Integer.valueOf(i29));
                                }
                                SnsMethodCalculate.markEndTimeMs("lambda$useMultiTouchImageView$4", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                            }
                        });
                        SnsMethodCalculate.markEndTimeMs("lambda$useMultiTouchImageView$5", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("useMultiTouchImageView", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "useMultiTouchImageView isTranslate but result is error, go to show origin img position: %d", Integer.valueOf(i16));
        }
        int iM = m(q84Var);
        int i28 = z18 ? 2 : iM == 3 ? 0 : iM == 4 ? 1 : iM;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "real load type:%d", Integer.valueOf(i28));
        SnsMethodCalculate.markStartTimeMs("loadImageType2DownLoadType", "com.tencent.mm.plugin.sns.data.DownLoadType");
        if (i28 == 0) {
            SnsMethodCalculate.markEndTimeMs("loadImageType2DownLoadType", "com.tencent.mm.plugin.sns.data.DownLoadType");
            i17 = 2;
        } else {
            if (i28 == 1) {
                SnsMethodCalculate.markEndTimeMs("loadImageType2DownLoadType", "com.tencent.mm.plugin.sns.data.DownLoadType");
                i18 = 11;
            } else if (i28 == 2) {
                SnsMethodCalculate.markEndTimeMs("loadImageType2DownLoadType", "com.tencent.mm.plugin.sns.data.DownLoadType");
                i18 = 10;
            } else {
                SnsMethodCalculate.markEndTimeMs("loadImageType2DownLoadType", "com.tencent.mm.plugin.sns.data.DownLoadType");
                i17 = 0;
            }
            i17 = i18;
        }
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        MultiTouchImageView multiTouchImageView = jiVar.f159588d;
        int iHashCode = this.f158377g.hashCode();
        boolean z19 = !z16;
        boolean zE = com.tencent.mm.plugin.sns.storage.r2.e(l(i16).f406017e);
        String strT0 = pw3.x0.t0(this.f158385r.getSnsId());
        int i29 = i28;
        final int i36 = i17;
        com.tencent.mm.plugin.sns.model.c2 c2Var = new com.tencent.mm.plugin.sns.model.c2() { // from class: com.tencent.mm.plugin.sns.ui.di$$f
            @Override // com.tencent.mm.plugin.sns.model.c2
            public final void a(Bitmap bitmap) {
                SnsInfoFlip snsInfoFlip3;
                String str4;
                int i37;
                String str5;
                String str6;
                q84 q84Var2;
                String str7;
                q84 q84Var3 = q84Var;
                int i38 = i36;
                com.tencent.mm.storage.w6 w6Var3 = w6Var2;
                di diVar = this.f158398a;
                diVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$useMultiTouchImageView$6", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
                boolean zF = pw3.x0.f(bitmap);
                int i39 = i16;
                SnsInfoFlip snsInfoFlip4 = diVar.f158385r;
                if (zF || !SnsInfoFlip.F(snsInfoFlip4) || snsInfoFlip4.getSelectItem() == null) {
                    snsInfoFlip3 = snsInfoFlip4;
                    str4 = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
                    i37 = 0;
                } else {
                    SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(diVar.l(i39).f406017e);
                    String strT02 = snsInfoJ1 != null ? pw3.x0.t0(snsInfoJ1.field_snsId) : "";
                    int i46 = snsInfoFlip4.getSelectItem().f406019g == i39 ? 0 : 1;
                    int i47 = snsInfoFlip4.getSelectItem().f406019g;
                    SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                    str4 = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
                    i37 = 0;
                    snsInfoFlip3 = snsInfoFlip4;
                    snsInfoFlip4.c0(strT02, q84Var3, i47, i38, 1, i46);
                    SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                }
                boolean zF2 = pw3.x0.f(bitmap);
                ji jiVar2 = jiVar;
                if (zF2 || (str7 = (q84Var2 = q84Var).f408099d) == null || str7.startsWith("pre_temp_extend_pic") || q84Var2.f408099d.startsWith("sns_cmt_local_")) {
                    str5 = "lambda$useMultiTouchImageView$6";
                    SnsInfoFlip snsInfoFlip5 = snsInfoFlip3;
                    str6 = str4;
                    if (pw3.x0.f(bitmap)) {
                        SnsInfoFlip.H(snsInfoFlip5).put(q84Var3.f408099d, Boolean.TRUE);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "pennqin, use multiTouchImageView, %s.", jiVar2.f159588d);
                        MultiTouchImageView multiTouchImageView2 = jiVar2.f159588d;
                        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        boolean z26 = snsInfoFlip5.f157432v1;
                        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                        multiTouchImageView2.setEnableHorLongBmpMode(z26);
                        MultiTouchImageView multiTouchImageView3 = jiVar2.f159588d;
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        multiTouchImageView3.f186055o = width;
                        multiTouchImageView3.f186056p = height;
                        if (z18) {
                            jiVar2.f159588d.setUhdImageBitmap(bitmap);
                        } else {
                            jiVar2.f159588d.setImageBitmap(bitmap);
                        }
                        jiVar2.f159588d.setVisibility(i37);
                        jiVar2.f159588d.post(new ii(diVar, jiVar2));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "big image not ready, set loading img. position: %d, media id: %s.", Integer.valueOf(i39), q84Var2.f408099d);
                    jiVar2.f159586b.setVisibility(i37);
                    jiVar2.f159587c.setVisibility(i37);
                    jiVar2.f159587c.setAlpha(0.1f);
                    jiVar2.f159587c.animate().alpha(1.0f).setDuration(2000L).setListener(null);
                    jiVar2.f159589e.setVisibility(8);
                    if (SnsInfoFlip.C(snsInfoFlip3)) {
                        str5 = "lambda$useMultiTouchImageView$6";
                        str6 = str4;
                        snsInfoFlip3.g0(jiVar2.f159588d, i39);
                    } else {
                        jiVar2.f159588d.setVisibility(8);
                        com.tencent.mm.plugin.sns.model.l4.Na().Q(jiVar2.f159586b);
                        str6 = str4;
                        str5 = "lambda$useMultiTouchImageView$6";
                        com.tencent.mm.plugin.sns.model.l4.Na().n0(q84Var2, jiVar2.f159586b, R.drawable.bgn, diVar.f158377g.hashCode(), w6Var3);
                    }
                    if (z16) {
                        jiVar2.f159587c.setVisibility(8);
                    }
                }
                SnsMethodCalculate.markEndTimeMs(str5, str6);
            }
        };
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String str4 = q84Var.f408099d;
        if (str4 == null || str4.equals("")) {
            str = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
            str2 = "useMultiTouchImageView";
            SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else {
            String strR = com.tencent.mm.plugin.sns.model.i1.r(q84Var);
            if (i29 == 2) {
                strR = com.tencent.mm.plugin.sns.model.i1.u(q84Var);
                i19 = 8;
            } else if ((i29 == 1 || i29 == 4) && !TextUtils.isEmpty(q84Var.f408119t1)) {
                strR = com.tencent.mm.plugin.sns.model.i1.q(q84Var);
                i19 = 9;
            } else {
                i19 = 3;
            }
            String strY = pw3.x0.y(i19, q84Var.f408099d);
            if (com.tencent.mm.plugin.sns.model.l4.Zb().l(q84Var.f408099d)) {
                i1VarNa.v0(multiTouchImageView, strY, false, -1, iHashCode, -1, -1);
                c2Var.a(null);
                SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                str = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
                str2 = "useMultiTouchImageView";
            } else {
                Bitmap bitmapM = i1VarNa.m(i1VarNa.f154486d, strY);
                if (pw3.x0.f(bitmapM)) {
                    i1VarNa.v0(multiTouchImageView, strY, false, -1, iHashCode, bitmapM.getWidth(), bitmapM.getHeight());
                    c2Var.a(bitmapM);
                    str = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
                    str2 = "useMultiTouchImageView";
                } else {
                    str = "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter";
                    String str5 = strR;
                    str2 = "useMultiTouchImageView";
                    com.tencent.mm.plugin.sns.model.l4.Ia().execute(new com.tencent.mm.plugin.sns.model.o1(i1VarNa, str5, multiTouchImageView, strY, iHashCode, z19, i29, q84Var, w6Var2, strT0, zE, c2Var));
                }
                SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            }
        }
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }
}
