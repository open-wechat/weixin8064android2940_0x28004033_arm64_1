package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;
import com.tencent.mm.ui.base.MMOverScrollView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class SnsUIAction extends r90.x4 implements com.tencent.mm.plugin.sns.model.h0, com.tencent.mm.plugin.sns.model.e8 {
    public String H;
    public String I;
    public AbsListView.OnScrollListener L;
    public String R;
    public String S;
    public String T;
    public String U;
    public boolean V;
    public nz.v X;
    private View actionbarView;

    /* renamed from: d */
    public ListView f157757d;

    /* renamed from: e */
    public MMOverScrollView f157758e;

    /* renamed from: f */
    public com.tencent.mm.plugin.sns.ui.widget.z2 f157759f;

    /* renamed from: h */
    public String f157761h;

    /* renamed from: i */
    public View f157762i;

    /* renamed from: m */
    public View f157763m;

    /* renamed from: n */
    public String f157764n;

    /* renamed from: o */
    public LoadingMoreView f157765o;

    /* renamed from: p */
    public SnsHeader f157766p;

    /* renamed from: w */
    public final Activity f157773w;

    /* renamed from: x */
    public xt f157774x;

    /* renamed from: y */
    public int f157775y;

    /* renamed from: z */
    public int f157776z;

    /* renamed from: g */
    public final com.tencent.mm.plugin.sns.ui.widget.w2 f157760g = new com.tencent.mm.plugin.sns.ui.widget.w2();

    /* renamed from: q */
    public int f157767q = 0;

    /* renamed from: r */
    public boolean f157768r = false;

    /* renamed from: s */
    public boolean f157769s = false;

    /* renamed from: t */
    public boolean f157770t = false;

    /* renamed from: u */
    public boolean f157771u = false;

    /* renamed from: v */
    public int f157772v = 0;
    public int A = 0;
    public float B = 1.0f;
    public float C = 1.0f;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public boolean G = true;

    /* renamed from: J */
    public boolean f157756J = false;
    public boolean K = false;
    public boolean M = false;
    public final ArrayList N = new ArrayList();
    public final de5.b P = new tt(this);
    public ArrayList Q = null;
    public tv0.w W = null;
    public final rx1.e Y = new nt(this);

    public SnsUIAction(Activity activity) {
        this.f157773w = activity;
    }

    public static /* synthetic */ Activity a(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Activity activity = snsUIAction.f157773w;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return activity;
    }

    public static /* synthetic */ boolean b(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        boolean z16 = snsUIAction.f157756J;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return z16;
    }

    public static void c(SnsUIAction snsUIAction, View view, BaseAdapter baseAdapter, int i16, int i17) throws Resources.NotFoundException {
        int i18;
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("doReportOnScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        boolean zJ = snsUIAction.f157766p.j(snsUIAction.actionbarView);
        boolean z16 = (!zJ || i16 < 1) ? zJ : false;
        pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
        if (z16) {
            ux1.m mVar = ux1.m.f376750d;
            i18 = 0;
        } else {
            ux1.m mVar2 = ux1.m.f376750d;
            i18 = 1;
        }
        ((dz0.a8) i9Var).Ba(view, baseAdapter, i18, i16, i17, 1L, String.valueOf(61), 1, z16);
        SnsMethodCalculate.markEndTimeMs("doReportOnScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public static /* synthetic */ xt d(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        xt xtVar = snsUIAction.f157774x;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return xtVar;
    }

    public static /* synthetic */ String e(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        String str = snsUIAction.S;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return str;
    }

    public static void f(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("toastHeart", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Activity activity = snsUIAction.f157773w;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.csx, (ViewGroup) activity.findViewById(R.id.n_v));
        tw4.u7 u7Var = new tw4.u7(activity);
        u7Var.setGravity(48, 0, com.tencent.mm.sdk.platformtools.j.d(activity, 200.0f));
        u7Var.f367816c = 1000;
        u7Var.setView(viewInflate);
        u7Var.cancel();
        com.tencent.mm.sdk.platformtools.e4 e4Var = u7Var.f367820g;
        e4Var.d();
        u7Var.f367815b = ((int) (u7Var.f367816c / 70)) + 1;
        e4Var.c(70L, 70L);
        SnsMethodCalculate.markEndTimeMs("toastHeart", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public static /* synthetic */ AbsListView.OnScrollListener g(SnsUIAction snsUIAction) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        AbsListView.OnScrollListener onScrollListener = snsUIAction.L;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return onScrollListener;
    }

    public void A() throws Resources.NotFoundException {
        SnsCoverContainerLayout snsCoverContainerLayout;
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        com.tencent.mm.plugin.sns.model.l4.Zb().A(2, false);
        mq4.f0.f306261a = 7;
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        pauseAutoGetBigImgEvent.f51955g.f212506a = true;
        pauseAutoGetBigImgEvent.b(Looper.getMainLooper());
        SnsHeader snsHeader = this.f157766p;
        if (snsHeader != null) {
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            gh ghVar = snsHeader.f157400d;
            if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !snsHeader.f157416w) {
                SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStoryHeaderView", "resume: ", null);
                snsStoryHeaderView.f160795h = false;
                ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                b24.o oVar = b24.o.f11344d;
                ah0.v.K("ContactSyncFetcher_checkContactState", true, b24.b.f11331d);
                snsStoryHeaderView.post(new o04.b(snsStoryHeaderView));
                SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            }
            gh ghVar2 = snsHeader.f157400d;
            if (ghVar2 != null && (snsCoverContainerLayout = ghVar2.f158637k) != null) {
                SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverContainerLayout", "[" + snsCoverContainerLayout.hashCode() + "] onResume", null);
                AbsSnsBackPreview absSnsBackPreview = snsCoverContainerLayout.f154191e;
                if (absSnsBackPreview != null) {
                    absSnsBackPreview.onResume();
                }
                SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            }
            if (snsHeader.f157406m == 1) {
                gh ghVar3 = snsHeader.f157400d;
            }
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            SnsMethodCalculate.markStartTimeMs("reportOnResume", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            BaseAdapter baseAdapterM = m();
            if (baseAdapterM == null) {
                SnsMethodCalculate.markEndTimeMs("reportOnResume", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            } else {
                boolean zJ = this.f157766p.j(this.actionbarView);
                if (!zJ) {
                    zJ = ux1.o.f376768k;
                }
                boolean z16 = zJ;
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                ListView listView = this.f157757d;
                ux1.m mVar = ux1.m.f376750d;
                ((dz0.a8) i9Var).Ba(listView, baseAdapterM, 2, -1, -1, 1L, String.valueOf(61), 2, z16);
                SnsMethodCalculate.markEndTimeMs("reportOnResume", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void B() {
        SnsMethodCalculate.markStartTimeMs("preloadVideo", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.P.b();
        this.N.clear();
        int lastVisiblePosition = this.f157757d.getLastVisiblePosition();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "currentPosition :%d count:%d", Integer.valueOf(lastVisiblePosition), Integer.valueOf(this.f157757d.getCount()));
        int count = this.f157757d.getCount();
        if (count - lastVisiblePosition > 15) {
            count = lastVisiblePosition + 15;
        }
        while (lastVisiblePosition < count) {
            Object itemAtPosition = this.f157757d.getItemAtPosition(lastVisiblePosition);
            if (itemAtPosition instanceof SnsInfo) {
                SnsInfo snsInfo = (SnsInfo) itemAtPosition;
                if (snsInfo.getTypeFlag() == 15 && (!snsInfo.isAd() || qu3.l0.a(snsInfo))) {
                    this.N.add(snsInfo);
                }
            }
            lastVisiblePosition++;
        }
        ((rd5.t0) rd5.t0.f344539d).g(this.P);
        SnsMethodCalculate.markEndTimeMs("preloadVideo", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public boolean C(final int i16, final int i17) {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        rg0.j1.i();
        boolean zL = rg0.j1.u().l();
        Activity activity = this.f157773w;
        if (!zL) {
            tw4.u7.k(activity, null);
            SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return false;
        }
        if (i16 == 2) {
            Intent intent = new Intent();
            intent.putExtra(gl.d4.COL_USERNAME, this.R);
            intent.setClass(activity, SettingSnsBackgroundUI.class);
            Activity activity2 = this.f157773w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(7);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUIAction", "selectPhoto", "(II)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return true;
        }
        if (i16 == 1) {
            if (i(new yt() { // from class: com.tencent.mm.plugin.sns.ui.SnsUIAction$$a
                @Override // com.tencent.mm.plugin.sns.ui.yt
                public final void a() {
                    SnsUIAction snsUIAction = this.f157777a;
                    snsUIAction.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$selectPhoto$0", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                    snsUIAction.C(i16, i17);
                    SnsMethodCalculate.markEndTimeMs("lambda$selectPhoto$0", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                }
            })) {
                SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                return true;
            }
            if (activity.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getString("gallery", "1").equalsIgnoreCase("0")) {
                com.tencent.mm.pluginsdk.ui.tools.g7.g(activity, 2, null);
            } else {
                int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsCanPickVideoFromAlbum", 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "takeVideo %d", Integer.valueOf(iB));
                boolean z16 = yy0.o1.f440449a;
                int i18 = (iB != 1 && iB == 0) ? 1 : 3;
                Intent intent2 = new Intent();
                boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false);
                ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
                boolean zH = ps0.o.f330478a.h();
                boolean zA = fz3.e.f234392a.a();
                intent2.putExtra("Gallery_LivePhoto_Need_Query", zA);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "enableSnsTemplate:%b, canPostLivePhoto:%b", Boolean.valueOf(zH), Boolean.valueOf(zA));
                if (zH) {
                    iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
                } else {
                    iSa = 9;
                }
                int i19 = iSa;
                intent2.putExtra("key_can_select_video_and_pic", !(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || zNa || zH));
                intent2.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
                intent2.putExtra("key_sns_publish_template", zH);
                intent2.putExtra("key_filter_hdr_video", zH);
                if (activity instanceof SnsUserUI) {
                    intent2.putExtra("gallery_report_tag", 17);
                } else {
                    intent2.putExtra("gallery_report_tag", 4);
                }
                intent2.putExtra("key_check_third_party_video", true);
                intent2.putExtra("KSnsFrom", i17);
                intent2.putExtra("record_video_is_sight_capture", true);
                com.tencent.mm.pluginsdk.ui.tools.g7.c(this.f157773w, 14, i19, 4, i18, SnsTimeLineUI.x7(), intent2);
                if (SnsTimeLineUI.x7()) {
                    activity.overridePendingTransition(R.anim.df, R.anim.p);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return true;
    }

    public void D(View view) {
        SnsMethodCalculate.markStartTimeMs("setActionbarView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.actionbarView = view;
        SnsMethodCalculate.markEndTimeMs("setActionbarView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void E(boolean z16) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        SnsMethodCalculate.markStartTimeMs("switchPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "switchPullDownMode %b", Boolean.valueOf(z16));
        this.f157756J = z16;
        if (z16) {
            MMOverScrollView mMOverScrollView = this.f157758e;
            if (mMOverScrollView != null) {
                mMOverScrollView.setEnableGesture(false);
            }
            SnsHeader snsHeader = this.f157766p;
            snsHeader.getClass();
            SnsMethodCalculate.markStartTimeMs("switchPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            gh ghVar = snsHeader.f157400d;
            if (ghVar != null && (linearLayout2 = ghVar.f158634h) != null && ghVar.f158633g != null) {
                linearLayout2.setVisibility(0);
                snsHeader.f157400d.f158633g.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("switchPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        } else {
            MMOverScrollView mMOverScrollView2 = this.f157758e;
            if (mMOverScrollView2 != null) {
                mMOverScrollView2.setEnableGesture(true);
            }
            SnsHeader snsHeader2 = this.f157766p;
            snsHeader2.getClass();
            SnsMethodCalculate.markStartTimeMs("switchHeaderMode", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            gh ghVar2 = snsHeader2.f157400d;
            if (ghVar2 != null && (linearLayout = ghVar2.f158634h) != null && ghVar2.f158633g != null) {
                linearLayout.setVisibility(4);
                snsHeader2.f157400d.f158633g.setVisibility(0);
            }
            SnsMethodCalculate.markEndTimeMs("switchHeaderMode", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        }
        SnsMethodCalculate.markEndTimeMs("switchPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public ListView getSnsListView() {
        SnsMethodCalculate.markStartTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ListView listViewI = this.f157774x.i();
        SnsMethodCalculate.markEndTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return listViewI;
    }

    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("bottomLoadData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsActivity", "bottomLoad  isAll: %s, isLoading:%s", Boolean.valueOf(this.f157769s), Boolean.valueOf(this.f157770t));
        if (!this.f157769s && this.f157770t) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "bottomLoadData: stack=%s", new com.tencent.mm.sdk.platformtools.c4());
            this.K = true;
        }
        if (!this.f157769s && !this.f157770t) {
            this.f157770t = true;
            this.K = false;
            SnsMethodCalculate.markStartTimeMs("loadingMore", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "loadingMore: ", null);
            this.f157774x.g();
            SnsMethodCalculate.markEndTimeMs("loadingMore", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        }
        SnsMethodCalculate.markEndTimeMs("bottomLoadData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return true;
    }

    public boolean i(yt ytVar) {
        SnsMethodCalculate.markStartTimeMs("checkShowWelcomeTipsBeforeSelectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        rg0.j1.i();
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(68385, null), 0);
        rg0.j1.i();
        int iJ12 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(68386, null), 0);
        if (this.f157768r || iJ1 >= 3 || iJ12 != 0) {
            SnsMethodCalculate.markEndTimeMs("checkShowWelcomeTipsBeforeSelectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return false;
        }
        this.f157768r = true;
        xv.a(this.f157773w, new ht(this, ytVar));
        SnsMethodCalculate.markEndTimeMs("checkShowWelcomeTipsBeforeSelectPhoto", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return true;
    }

    public void j(ListView listView) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("checkSphereImageCompActiveItem", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        try {
            System.currentTimeMillis();
            ArrayList arrayList = this.Q;
            if (arrayList != null) {
                arrayList.clear();
            }
            int height = listView.getHeight();
            Rect rect = new Rect();
            View view = this.actionbarView;
            if (view != null) {
                view.getGlobalVisibleRect(rect);
                i16 = rect.bottom;
            } else {
                i16 = 0;
            }
            int childCount = listView.getChildCount();
            int size = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < childCount; i18++) {
                Object tag = listView.getChildAt(i18).getTag();
                if (tag instanceof com.tencent.mm.plugin.sns.ui.item.r0) {
                    com.tencent.mm.plugin.sns.ui.item.r0 r0Var = (com.tencent.mm.plugin.sns.ui.item.r0) tag;
                    if (r0Var.f159379m0 instanceof com.tencent.mm.plugin.sns.ui.item.s0) {
                        if (this.Q == null) {
                            this.Q = new ArrayList();
                        }
                        this.Q.add(r0Var);
                        r0Var.K0.getGlobalVisibleRect(rect);
                        if (rect.top < i16) {
                            rect.top = i16;
                        }
                        if (rect.top > height) {
                            rect.top = height;
                        }
                        if (rect.bottom < i16) {
                            rect.bottom = i16;
                        }
                        if (rect.bottom > height) {
                            rect.bottom = height;
                        }
                        int iAbs = Math.abs(rect.bottom - rect.top);
                        if (iAbs >= i17) {
                            size = this.Q.size() - 1;
                            i17 = iAbs;
                        }
                    }
                }
            }
            ArrayList arrayList2 = this.Q;
            if (arrayList2 != null && arrayList2.size() > 0 && size >= 0) {
                for (int i19 = 0; i19 < this.Q.size(); i19++) {
                    com.tencent.mm.plugin.sns.ui.item.r0 r0Var2 = (com.tencent.mm.plugin.sns.ui.item.r0) this.Q.get(i19);
                    com.tencent.mm.plugin.sns.ui.item.s0 s0Var = (com.tencent.mm.plugin.sns.ui.item.s0) r0Var2.f159379m0;
                    if (i19 == size) {
                        s0Var.G(r0Var2.K0, false);
                    } else {
                        s0Var.G(r0Var2.K0, true);
                    }
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = this.Q;
                if (arrayList3 != null) {
                    arrayList3.size();
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsActivitySphereImageView", "checkSphereImageCompItem exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("checkSphereImageCompActiveItem", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public final void k(Intent intent) throws IOException {
        SnsMethodCalculate.markStartTimeMs("doSightCapture", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
        if (sightCaptureResult == null) {
            SnsMethodCalculate.markEndTimeMs("doSightCapture", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return;
        }
        if (sightCaptureResult.f140004e) {
            String str = sightCaptureResult.f140012p;
            this.f157764n = str;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f157771u = true;
                q(intent);
            }
        } else {
            Activity activity = this.f157773w;
            if (activity instanceof SnsTimeLineUI) {
                com.tencent.mm.plugin.sns.statistics.c0.f155083a.f(true);
            }
            String str2 = sightCaptureResult.f140006g;
            String str3 = sightCaptureResult.f140007h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "video path %s thumb path ", str2, str3);
            Intent intent2 = new Intent();
            intent2.putExtra("KSightPath", str2);
            intent2.putExtra("KSightThumbPath", str3);
            intent2.putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
            String str4 = sightCaptureResult.f140009m;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                intent2.putExtra("sight_md5", com.tencent.mm.vfs.w6.q(str2));
            } else {
                intent2.putExtra("sight_md5", str4);
            }
            intent2.putExtra("KSnsPostManu", true);
            intent2.putExtra("KSnsFrom", 17);
            intent2.putExtra("KTouchCameraTime", com.tencent.mm.sdk.platformtools.x8.i1());
            intent2.putExtra("Ksnsupload_type", 14);
            intent2.putExtra("Kis_take_photo", false);
            intent2.putExtra("KSessionID", intent.getStringExtra("KSessionID"));
            com.tencent.mm.plugin.sns.model.g6.f154420a.c(str2, intent.getBundleExtra("key_extra_data"), "key_edit_safe_strategy_emotion_info_list");
            if (this.M) {
                intent2.putExtra("KSnsFromMultiTab", true);
            }
            try {
                byte[] byteArray = sightCaptureResult.f140011o.toByteArray();
                if (byteArray != null) {
                    intent2.putExtra("KMMSightExtInfo", byteArray);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "put sight extinfo to snsuploadui error: %s", e16.getMessage());
            }
            oq4.l.j(activity, "sns", ".ui.SnsUploadUI", intent2, null);
        }
        SnsMethodCalculate.markEndTimeMs("doSightCapture", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void l(int i16) {
        int iSa;
        boolean zX7;
        int i17;
        int i18;
        Bundle extras;
        SnsMethodCalculate.markStartTimeMs("enterV2SnsAlbumRecordPage", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Intent intent = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "enterV2SnsAlbumRecordPage: ", null);
        SnsMethodCalculate.markStartTimeMs("getIntentForSelectPhotoUpload", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        String strE = com.tencent.mm.sdk.platformtools.a3.e();
        Activity activity = this.f157773w;
        if (activity.getSharedPreferences(strE, 0).getString("gallery", "1").equalsIgnoreCase("0")) {
            zX7 = false;
            i18 = 0;
            i17 = 0;
            iSa = 1;
        } else {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsCanPickVideoFromAlbum", 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "takeVideo %d", Integer.valueOf(iB));
            boolean z16 = yy0.o1.f440449a;
            int i19 = (iB != 1 && iB == 0) ? 1 : 3;
            Intent intent2 = new Intent();
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false);
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            boolean zH = ps0.o.f330478a.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "enableSnsTemplate:%b", Boolean.valueOf(zH));
            if (zH) {
                iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
            } else {
                iSa = 9;
            }
            intent2.putExtra("key_can_select_video_and_pic", !(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || zNa || zH));
            intent2.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
            intent2.putExtra("key_sns_publish_template", zH);
            intent2.putExtra("key_filter_hdr_video", zH);
            if (activity instanceof SnsUserUI) {
                intent2.putExtra("gallery_report_tag", 17);
            } else {
                intent2.putExtra("gallery_report_tag", 4);
            }
            intent2.putExtra("key_check_third_party_video", true);
            intent2.putExtra("KSnsFrom", i16);
            intent2.putExtra("record_video_is_sight_capture", true);
            int i26 = i19;
            zX7 = SnsTimeLineUI.x7();
            intent = intent2;
            i17 = 4;
            i18 = i26;
        }
        Intent intent3 = new Intent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            intent3.putExtras(extras);
        }
        intent3.putExtra("max_select_count", iSa);
        intent3.putExtra("query_source_type", i17);
        intent3.putExtra("query_media_type", i18);
        intent3.putExtra("show_header_view", zX7);
        intent3.addFlags(67108864);
        intent3.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.gallery.ui.GalleryEntryUI");
        SnsMethodCalculate.markEndTimeMs("getIntentForSelectPhotoUpload", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new oh5.l(1, intent3));
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.f146467s = Boolean.TRUE;
        Boolean bool = Boolean.FALSE;
        recordConfigProvider.f146468t = bool;
        recordConfigProvider.f146470v = bool;
        recordConfigProvider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.parent.MediaTabCameraKitPluginLayout");
        recordConfigProvider.M.putBoolean("key_forbit_edit_inset_layout", true);
        Intent intent4 = new Intent();
        intent4.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intent4.putExtra("KEY_PARAMS_TO_WHERE", 0);
        intent4.putExtra("intent_bottom_navigationbar_height", com.tencent.mm.ui.nk.c(activity));
        arrayList.add(new oh5.l(2, intent4));
        arrayList.add(new oh5.l(3, new Intent()));
        ((at2.i) ((y10.j0) bv4.n0.c(y10.j0.class))).ga((ComponentActivity) activity, 2, arrayList, 0, new gt(this));
        SnsMethodCalculate.markEndTimeMs("enterV2SnsAlbumRecordPage", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public final BaseAdapter m() {
        SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Activity activity = this.f157773w;
        if (activity == null || this.f157766p == null || this.actionbarView == null) {
            SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return null;
        }
        if (!(activity instanceof SnsTimeLineUI)) {
            SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return null;
        }
        SnsTimeLineUI snsTimeLineUI = (SnsTimeLineUI) activity;
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        fy3.z zVar = snsTimeLineUI.f157718z;
        SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return zVar;
    }

    public boolean n() {
        SnsMethodCalculate.markStartTimeMs("isAtBottom", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ListView listView = this.f157757d;
        View childAt = listView.getChildAt(listView.getChildCount() - 1);
        if (childAt == null || childAt.getBottom() > this.f157757d.getHeight() || this.f157757d.getLastVisiblePosition() != this.f157757d.getAdapter().getCount() - 1) {
            SnsMethodCalculate.markEndTimeMs("isAtBottom", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isAtBottom", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return true;
    }

    public boolean o() {
        SnsMethodCalculate.markStartTimeMs("isAtTop", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        View childAt = this.f157757d.getChildAt(0);
        if (childAt != null && childAt.getTop() == 0 && this.f157757d.getFirstVisiblePosition() == 0) {
            SnsMethodCalculate.markEndTimeMs("isAtTop", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isAtTop", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (this.f157774x.getType() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "[%s][media:%s]SnsUIAction ext notifyDataSetChanged", "[image-flow]", str);
            ListView listView = this.f157757d;
            if (listView != null && listView.getAdapter() != null && (this.f157757d.getAdapter() instanceof fy3.z)) {
                ((fy3.z) this.f157757d.getAdapter()).notifyDataSetChanged();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    @Override // com.tencent.mm.plugin.sns.model.e8
    public void onPostEnd(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157774x.onPostEnd(i16, z16);
        SnsMethodCalculate.markEndTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    @Override // com.tencent.mm.plugin.sns.model.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onThumbFinish(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "onThumbFinish"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUIAction"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            xw3.m r2 = xw3.m.f427995a
            java.lang.String r2 = "setMediaIdToPredictAfterLoadThumb"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.String r4 = "mediaId"
            kotlin.jvm.internal.o.g(r15, r4)
            xw3.o r4 = xw3.o.f428008a
            boolean r5 = r4.a()
            java.lang.String r6 = "MicroMsg.SnsKaraOptionConfig"
            r7 = 0
            if (r5 == 0) goto L81
            int r4 = r4.c()
            r5 = 1
            if (r4 == r5) goto L2b
            goto L81
        L2b:
            java.lang.String r4 = "setMediaIdToPredictAfterLoadThumb "
            java.lang.String r4 = r4.concat(r15)
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r7)
            java.util.HashSet r4 = xw3.m.f427999e
            boolean r8 = r4.contains(r15)
            if (r8 == 0) goto L47
            java.lang.String r15 = "media is predicted"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r15, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L8a
        L47:
            r4.add(r15)
            java.util.concurrent.ConcurrentHashMap r4 = xw3.m.f427998d
            java.lang.Object r4 = r4.get(r15)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L5c
            int r8 = r4.length()
            if (r8 != 0) goto L5b
            goto L5c
        L5b:
            r5 = 0
        L5c:
            if (r5 == 0) goto L6c
            java.lang.String r4 = "mediaIdToSnsId no have sns "
            java.lang.String r15 = r4.concat(r15)
            com.tencent.mm.sdk.platformtools.m2.e(r6, r15, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L8a
        L6c:
            kotlinx.coroutines.x0 r8 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293216c
            r10 = 0
            xw3.k r11 = new xw3.k
            r11.<init>(r4, r7)
            r12 = 2
            r13 = 0
            kotlinx.coroutines.l.d(r8, r9, r10, r11, r12, r13)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L8a
        L81:
            java.lang.String r15 = "setMediaIdToPredictAfterLoadThumb >> is no to predict"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r15, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        L8a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUIAction.onThumbFinish(java.lang.String):void");
    }

    public boolean p() {
        SnsMethodCalculate.markStartTimeMs("isPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        boolean z16 = this.f157756J;
        SnsMethodCalculate.markEndTimeMs("isPullDownMode", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return z16;
    }

    public final void q(Intent intent) throws IOException {
        SnsMethodCalculate.markStartTimeMs("jumpToUploadUI", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new ft(this));
        String str = this.f157764n;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("jumpToUploadUI", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return;
        }
        kk3.c0 c0Var = kk3.c0.f290904a;
        c0Var.w(str);
        StringBuilder sb6 = new StringBuilder("pre_temp_sns_pic");
        sb6.append(rj.k.g((this.f157764n + System.currentTimeMillis()).getBytes()));
        String string = sb6.toString();
        com.tencent.mm.plugin.sns.storage.h2.R0(com.tencent.mm.plugin.sns.model.l4.ma(), this.f157764n, string);
        c0Var.k(this.f157764n);
        this.f157764n = com.tencent.mm.plugin.sns.model.l4.ma() + string;
        int intExtra = intent != null ? intent.getIntExtra("CropImage_filterId", 0) : 0;
        Intent intent2 = new Intent(this.f157773w, (Class<?>) SnsUploadUI.class);
        intent2.putExtra("KSnsPostManu", true);
        intent2.putExtra("KTouchCameraTime", com.tencent.mm.sdk.platformtools.x8.i1());
        tv0.w wVar = this.W;
        if (wVar != null) {
            wVar.g(intent2);
            this.W = null;
        }
        intent2.putExtra("sns_kemdia_path", this.f157764n);
        intent2.putExtra("KFilterId", intExtra);
        if (this.f157771u) {
            intent2.putExtra("Kis_take_photo", true);
            intent2.putExtra("KSnsFrom", 17);
        }
        if (this.V) {
            intent2.putExtra("Ksnsupload_source", 11);
        }
        if (this.M) {
            intent2.putExtra("KSnsFromMultiTab", true);
        }
        intent2.putExtra("KSessionID", intent.getStringExtra("KSessionID"));
        intent2.putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
        Activity activity = this.f157773w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(6);
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUIAction", "jumpToUploadUI", "(Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        this.f157771u = false;
        this.M = false;
        SnsMethodCalculate.markEndTimeMs("jumpToUploadUI", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void r() {
        SnsMethodCalculate.markStartTimeMs("loadSnsUserDateInfo", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        xt xtVar = this.f157774x;
        if (xtVar != null && xtVar.getType() == 2) {
            com.tencent.mm.plugin.sns.model.l4.xd().post(new kt(this));
        }
        SnsMethodCalculate.markEndTimeMs("loadSnsUserDateInfo", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    /* JADX WARN: Removed duplicated region for block: B:327:0x041f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(int r29, int r30, android.content.Intent r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUIAction.s(int, int, android.content.Intent):void");
    }

    public boolean t() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsHeader snsHeader = this.f157766p;
        boolean z16 = false;
        if (snsHeader == null) {
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            return false;
        }
        snsHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        SnsCoverContainerLayout snsCoverContainerLayout = snsHeader.f157400d.f158637k;
        if (snsCoverContainerLayout == null || snsCoverContainerLayout.getStatus().f274829a) {
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        } else {
            snsHeader.f157417x.h();
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        return z16;
    }

    public void u(boolean z16) throws Resources.NotFoundException {
        gh ghVar;
        SnsStoryHeaderView snsStoryHeaderView;
        TextView textView;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Activity activity = this.f157773w;
        this.f157772v = activity.getWindowManager().getDefaultDisplay().getHeight();
        com.tencent.mm.plugin.sns.model.l4.Na().o0();
        View view = this.actionbarView;
        if (view != null) {
        }
        nz.t tVar = (nz.t) bv4.n0.c(nz.t.class);
        rx1.e eVar = this.Y;
        nz.u uVar = nz.u.f315526e;
        ((mz.q) tVar).getClass();
        this.X = new rx1.d(eVar, "SnsTimelineUI", uVar);
        ListView listViewI = this.f157774x.i();
        this.f157757d = listViewI;
        listViewI.post(new ot(this));
        StringBuilder sb6 = new StringBuilder("list is null ? ");
        sb6.append(this.f157757d != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", sb6.toString(), null);
        this.f157757d.setScrollingCacheEnabled(false);
        lh lhVar = new lh(activity);
        this.f157766p = lhVar;
        lhVar.setSessionId(this.H);
        this.f157766p.setEnterObjectId(this.I);
        this.f157766p.setIsCoverPreview(!z16);
        this.f157766p.setBackClickListener(new pt(this));
        this.f157762i = this.f157774x.k();
        this.f157763m = this.f157774x.getMaskView();
        this.f157765o = new LoadingMoreView(activity);
        this.f157757d.addHeaderView(this.f157766p);
        this.f157757d.addFooterView(this.f157765o);
        this.f157757d.setOnScrollListener(new qt(this));
        MMOverScrollView mMOverScrollViewJ = this.f157774x.j();
        this.f157758e = mMOverScrollViewJ;
        com.tencent.mm.plugin.sns.ui.widget.z2 z2Var = new com.tencent.mm.plugin.sns.ui.widget.z2(mMOverScrollViewJ.getViewProvider());
        this.f157759f = z2Var;
        boolean z17 = this.G && jw3.a.f284448a.b();
        SnsMethodCalculate.markStartTimeMs("setPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        z2Var.f161457d = z17;
        SnsMethodCalculate.markEndTimeMs("setPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        com.tencent.mm.plugin.sns.ui.widget.z2 z2Var2 = this.f157759f;
        z2Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("setOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        com.tencent.mm.plugin.sns.ui.widget.w2 w2Var = this.f157760g;
        z2Var2.f161459f = w2Var;
        SnsMethodCalculate.markEndTimeMs("setOnScrollCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        this.f157758e.setScrollConsumer(this.f157759f);
        StringBuilder sb7 = new StringBuilder("pullDownView is null ? ");
        sb7.append(this.f157758e != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", sb7.toString(), null);
        this.f157758e.setAtBottomCallBack(new rt(this));
        this.f157758e.setAtTopCallBack(new st(this));
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157761h = activity.getIntent().getStringExtra("sns_title");
        this.f157766p.m(com.tencent.mm.sdk.platformtools.x8.K0(this.S) ? this.R : this.S, this.R, this.T, this.U);
        SnsHeader snsHeader = this.f157766p;
        int type = this.f157774x.getType();
        snsHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("setType", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        snsHeader.f157417x = this.f157759f;
        snsHeader.f157418y = this.f157757d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((ViewGroup) this.f157758e.getParent()).getLayoutParams();
        if (marginLayoutParams != null) {
            snsHeader.f157400d.f158637k.setExternalMargin(marginLayoutParams.topMargin);
        }
        w2Var.f(new xg(snsHeader));
        SnsCoverContainerLayout snsCoverContainerLayout = snsHeader.f157400d.f158637k;
        com.tencent.mm.plugin.sns.ui.widget.z2 z2Var3 = snsHeader.f157417x;
        z2Var3.getClass();
        SnsMethodCalculate.markStartTimeMs("getPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        boolean z18 = z2Var3.f161457d;
        SnsMethodCalculate.markEndTimeMs("getPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
        boolean z19 = !z18;
        snsCoverContainerLayout.getClass();
        SnsMethodCalculate.markStartTimeMs("showTopMask", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        if (!z19) {
            snsCoverContainerLayout.removeView(snsCoverContainerLayout.f154193g);
        }
        SnsMethodCalculate.markEndTimeMs("showTopMask", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
        snsHeader.f157406m = type;
        if (type == 1 && (textView = snsHeader.f157400d.f158628b) != null) {
            textView.setVisibility(8);
        }
        gh ghVar2 = snsHeader.f157400d;
        if (ghVar2 != null && (snsStoryHeaderView = ghVar2.f158632f) != null && !snsHeader.f157416w) {
            snsStoryHeaderView.setSnsType(type);
        }
        if (type != 1) {
            snsHeader.f157400d.getClass();
            SnsStoryHeaderView snsStoryHeaderView2 = snsHeader.f157400d.f158632f;
            if (snsStoryHeaderView2 != null && snsStoryHeaderView2.getParent() != null && (snsHeader.f157400d.f158632f.getParent() instanceof ViewGroup)) {
                ((ViewGroup) snsHeader.f157400d.f158632f.getParent()).removeView(snsHeader.f157400d.f158632f);
            }
        }
        if (type == 1) {
            snsHeader.f157400d.f158634h.setPadding(0, (com.tencent.mm.ui.nk.a(snsHeader.f157405i) + com.tencent.mm.ui.nk.c(snsHeader.f157405i)) - snsHeader.getResources().getDimensionPixelSize(R.dimen.aax), 0, com.tencent.mm.ui.lk.a(snsHeader.f157405i, 10));
        } else if (type == 2) {
            snsHeader.f157400d.f158634h.setPadding(0, com.tencent.mm.ui.nk.a(snsHeader.f157405i) + com.tencent.mm.ui.nk.c(snsHeader.f157405i) + com.tencent.mm.ui.lk.a(snsHeader.getContext(), 90) + com.tencent.mm.ui.lk.a(snsHeader.getContext(), 48), 0, 0);
        }
        if (type == 1 && (ghVar = snsHeader.f157400d) != null && ghVar.f158636j != null) {
            SnsMethodCalculate.markStartTimeMs("checkLiveListEnable", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            SnsMethodCalculate.markEndTimeMs("checkLiveListEnable", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            snsHeader.f157400d.f158636j.setPadding(0, (int) snsHeader.f157405i.getResources().getDimension(R.dimen.d7), 0, 0);
            SnsStoryHeaderView snsStoryHeaderView3 = snsHeader.f157400d.f158632f;
            if (snsStoryHeaderView3 != null) {
                snsStoryHeaderView3.setTopLineVisibility(0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsHeader", "disable finderSnsHeader", null);
        }
        SnsMethodCalculate.markEndTimeMs("setType", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157766p.setActionBarView(this.f157774x.getActionBar());
        updateBackView(com.tencent.mm.plugin.sns.model.l4.Rb().S0(com.tencent.mm.sdk.platformtools.x8.K0(this.S) ? this.R : this.S));
        r();
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markStartTimeMs("initDragDropEvent", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        new mt(this).run();
        SnsMethodCalculate.markEndTimeMs("initDragDropEvent", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        com.tencent.mm.plugin.sns.model.l4.Vc().b(this);
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    @Override // com.tencent.mm.plugin.sns.model.e8
    public void updateBackView(com.tencent.mm.plugin.sns.storage.s1 s1Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("updateBackView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsHeader snsHeader = this.f157766p;
        if (snsHeader != null) {
            SnsMethodCalculate.markStartTimeMs("updateBackView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsHeader", "loadCover:%s", s1Var.toString());
            snsHeader.f157417x.h();
            snsHeader.f157403g = s1Var;
            snsHeader.f157404h = s1Var.field_snsBgId;
            SnsMethodCalculate.markStartTimeMs("isCoverInvalid", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            com.tencent.mm.plugin.sns.storage.s1 s1Var2 = snsHeader.f157403g;
            if (s1Var2 == null) {
                SnsMethodCalculate.markEndTimeMs("isCoverInvalid", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            } else if (snsHeader.f157409p) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(s1Var2.R) && !com.tencent.mm.sdk.platformtools.x8.D0(snsHeader.f157403g.R, "0")) {
                    z = false;
                }
                SnsMethodCalculate.markEndTimeMs("isCoverInvalid", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            } else {
                z = s1Var2.field_snsBgId == 0;
                SnsMethodCalculate.markEndTimeMs("isCoverInvalid", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            }
            snsHeader.f157410q = z;
            if (z) {
                com.tencent.mm.plugin.sns.ui.widget.z2 z2Var = snsHeader.f157417x;
                z2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("setPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
                z2Var.f161457d = false;
                SnsMethodCalculate.markEndTimeMs("setPullDownOpen", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
            }
            snsHeader.n();
            snsHeader.f157400d.f158637k.a();
            snsHeader.f157400d.f158637k.d(s1Var);
            SnsMethodCalculate.markEndTimeMs("updateBackView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        }
        SnsMethodCalculate.markEndTimeMs("updateBackView", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void v() {
        SnsCoverContainerLayout snsCoverContainerLayout;
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markStartTimeMs("reportOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Activity activity = this.f157773w;
        if (activity == null || !(activity instanceof SnsTimeLineUI)) {
            SnsMethodCalculate.markEndTimeMs("reportOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        } else {
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            ux1.m mVar = ux1.m.f376750d;
            ((dz0.a8) i9Var).Ba(null, null, 4, -1, -1, 1L, String.valueOf(61), 8, ux1.o.f376768k);
            SnsMethodCalculate.markEndTimeMs("reportOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        }
        SnsHeader snsHeader = this.f157766p;
        if (snsHeader != null) {
            SnsMethodCalculate.markStartTimeMs("onRelease", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            gh ghVar = snsHeader.f157400d;
            if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !snsHeader.f157416w) {
                SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStoryHeaderView", "destroy: ", null);
                snsStoryHeaderView.f160806v = true;
                ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                b24.o.f11351n.remove(snsStoryHeaderView);
                SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            }
            gh ghVar2 = snsHeader.f157400d;
            if (ghVar2 != null && (snsCoverContainerLayout = ghVar2.f158637k) != null) {
                SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverContainerLayout", "[" + snsCoverContainerLayout.hashCode() + "] onDestroy", null);
                AbsSnsBackPreview absSnsBackPreview = snsCoverContainerLayout.f154191e;
                if (absSnsBackPreview != null) {
                    absSnsBackPreview.onDestroy();
                }
                com.tencent.mm.plugin.sns.storage.v1 v1VarRb = com.tencent.mm.plugin.sns.model.l4.Rb();
                v1VarRb.getClass();
                SnsMethodCalculate.markStartTimeMs("getViewModel", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                SnsMethodCalculate.markEndTimeMs("getViewModel", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                ay3.m mVar2 = v1VarRb.f156417f;
                mVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
                androidx.lifecycle.j0 j0Var = mVar2.f10356e;
                SnsMethodCalculate.markEndTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
                j0Var.removeObserver(snsCoverContainerLayout);
                com.tencent.mm.plugin.sns.storage.s1 s1Var = snsCoverContainerLayout.f154202s;
                Boolean boolValueOf = s1Var != null ? Boolean.valueOf(s1Var.field_isLike) : null;
                ow3.a aVar = snsCoverContainerLayout.coverReporter;
                aVar.h(boolValueOf);
                aVar.j(!snsCoverContainerLayout.f154194h.f274830b);
                SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            }
            SnsMethodCalculate.markEndTimeMs("onRelease", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        }
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            com.tencent.mm.plugin.sns.model.l4.Na().O(activity);
            com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        }
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            com.tencent.mm.plugin.sns.model.l4.Vc().n(this);
        }
        this.f157765o.setVisibility(8);
        p5.a();
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            com.tencent.mm.plugin.sns.model.l4.Na().o0();
        }
        this.f157757d.setAdapter((ListAdapter) null);
        pw3.x0.B0("");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void w(String str) {
        SnsMethodCalculate.markStartTimeMs("onIsDownAll", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157765o.b(0, str);
        SnsMethodCalculate.markEndTimeMs("onIsDownAll", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void x(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onIsRecent", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157765o.b(i16, str);
        SnsMethodCalculate.markEndTimeMs("onIsRecent", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("onLoadingEnd", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157770t = false;
        SnsMethodCalculate.markEndTimeMs("onLoadingEnd", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }

    public void z() {
        SnsCoverContainerLayout snsCoverContainerLayout;
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        pauseAutoGetBigImgEvent.f51955g.f212506a = false;
        pauseAutoGetBigImgEvent.b(Looper.getMainLooper());
        SnsHeader snsHeader = this.f157766p;
        if (snsHeader != null) {
            snsHeader.getClass();
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            gh ghVar = snsHeader.f157400d;
            if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !snsHeader.f157416w) {
                SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                snsStoryHeaderView.f160796i = false;
                snsStoryHeaderView.f160795h = true;
                SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            }
            gh ghVar2 = snsHeader.f157400d;
            if (ghVar2 != null && (snsCoverContainerLayout = ghVar2.f158637k) != null) {
                SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverContainerLayout", "[" + snsCoverContainerLayout.hashCode() + "] onPause", null);
                AbsSnsBackPreview absSnsBackPreview = snsCoverContainerLayout.f154191e;
                if (absSnsBackPreview != null) {
                    absSnsBackPreview.onPause();
                }
                SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            SnsMethodCalculate.markStartTimeMs("reportOnPause", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            BaseAdapter baseAdapterM = m();
            if (baseAdapterM == null) {
                SnsMethodCalculate.markEndTimeMs("reportOnPause", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            } else {
                ux1.o.f376768k = this.f157766p.j(this.actionbarView);
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                ListView listView = this.f157757d;
                ux1.m mVar = ux1.m.f376750d;
                ((dz0.a8) i9Var).Ba(listView, baseAdapterM, 3, -1, -1, 1L, String.valueOf(61), 3, ux1.o.f376768k);
                SnsMethodCalculate.markEndTimeMs("reportOnPause", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
    }
}
