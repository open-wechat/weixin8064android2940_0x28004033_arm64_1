package com.tencent.mm.ui;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.Mars;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.app.Context;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.cdn.CdnManager;
import com.tencent.mars.mm.AppManagerCallback;
import com.tencent.mars.mm.MMStnManager;
import com.tencent.mars.mm.MMStnManagerCallback;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mars.stn.StnManager;
import com.tencent.mars.stn.StnManagerCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CommandProcessorEvent;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.autogen.events.StoryVideoViewDetachEvent;
import com.tencent.mm.autogen.events.UpgradeConfigEvent;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryProfileTabExposeStruct;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppListUI;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.report.service.SmcManagerCallback;
import com.tencent.mm.plugin.story.api.AbsStoryGallery;
import com.tencent.mm.plugin.story.api.AbsStoryMuteView;
import com.tencent.mm.plugin.story.ui.view.StoryMuteView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.pluginsdk.ui.preference.AccountInfoPreference;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.NormalIconTipPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.mmec.NewCardPackageTipPreference;
import com.tencent.mm.ui.pref.MoreTabFinderPreference;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import dl.h00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.wh4;

/* loaded from: classes9.dex */
public class MoreTabUI extends AbstractTabChildPreference implements ht4.x0, q14.h, s44.l0, s44.s0 {

    /* renamed from: s1 */
    public static final /* synthetic */ int f185370s1 = 0;
    public View H;
    public com.tencent.mm.plugin.setting.ui.setting.b U;
    public final IListener Z;

    /* renamed from: l1 */
    public boolean f185372l1;
    public PullDownListView.IPullDownCallback mPullDownCallback;

    /* renamed from: p0 */
    public final IListener f185373p0;

    /* renamed from: p1 */
    public boolean f185374p1;

    /* renamed from: q1 */
    public boolean f185375q1;

    /* renamed from: r1 */
    public final StoryCgiWatch f185376r1;

    /* renamed from: s */
    public com.tencent.mm.ui.base.preference.r f185377s;

    /* renamed from: t */
    public View f185378t;

    /* renamed from: u */
    public PullDownListView f185379u;

    /* renamed from: x0 */
    public NewTipsXmlListener f185383x0;

    /* renamed from: y0 */
    public final View.OnLayoutChangeListener f185385y0;

    /* renamed from: v */
    public AbsStoryMuteView f185380v = null;

    /* renamed from: w */
    public RelativeLayout f185381w = null;

    /* renamed from: x */
    public View f185382x = null;

    /* renamed from: y */
    public FrostedContentView f185384y = null;
    private AbsStoryGallery storyGallery = null;

    /* renamed from: z */
    public View f185386z = null;
    public final StoryStatusMachine A = new StoryStatusMachine(null);
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public AccountInfoPreference G = null;
    public int I = 0;

    /* renamed from: J */
    public int f185371J = 0;
    public int K = 0;
    public boolean L = false;
    public boolean M = false;
    public boolean N = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public int S = 0;
    public final x20.j T = new x20.j() { // from class: com.tencent.mm.ui.MoreTabUI.1
        public AnonymousClass1() {
        }

        @Override // x20.j
        public void a(com.tencent.mm.storage.y2 y2Var, int i16, String str) throws NumberFormatException {
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_REDDOT_WORDING_STRING_SYNC;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (y2Var == y2Var2 || y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_ICON_STRING_SYNC) {
                int i17 = MoreTabUI.f185370s1;
                moreTabUI.y0();
            } else if (y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_WALLET_MORE_TAB_STRING_SYNC || y2Var == com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC) {
                int i18 = MoreTabUI.f185370s1;
                moreTabUI.G0();
            } else if (y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC) {
                int i19 = MoreTabUI.f185370s1;
                moreTabUI.D0();
            }
            ((com.tencent.mm.ui.base.preference.h0) moreTabUI.f185377s).notifyDataSetChanged();
        }

        @Override // x20.j
        public void b(int i16, int i17, String str) throws NumberFormatException {
            AccountInfoPreference accountInfoPreference;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (i16 == 262145 || i16 == 266260 || i16 == 262157 || i16 == 266267 || i16 == 262158 || i16 == 262164) {
                int i18 = MoreTabUI.f185370s1;
                moreTabUI.D0();
                moreTabUI.C0();
            } else if (i16 == 262147) {
                int i19 = MoreTabUI.f185370s1;
                moreTabUI.z0();
            } else if (i16 == 262156) {
                int i26 = MoreTabUI.f185370s1;
                moreTabUI.G0();
            } else if (i16 == 262152) {
                int i27 = MoreTabUI.f185370s1;
                moreTabUI.y0();
            } else if (i16 == 352279) {
                int i28 = MoreTabUI.f185370s1;
                moreTabUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "updateBubbleTip %s", str);
                if (!moreTabUI.F && (accountInfoPreference = moreTabUI.G) != null && moreTabUI.f185379u != null) {
                    accountInfoPreference.T();
                }
            } else if (i16 == 352280 && moreTabUI.P) {
                ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                if (ke0.a.g().l(352280)) {
                    ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(352280, false);
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) moreTabUI.f185377s).notifyDataSetChanged();
        }
    };
    public final d50.i V = new d50.i() { // from class: com.tencent.mm.ui.MoreTabUI.3
        public AnonymousClass3() {
        }

        @Override // d50.i
        public void a() {
            int i16 = MoreTabUI.f185370s1;
            MoreTabUI.this.p0();
        }
    };
    public final ox.c2 W = new MoreTabUI$$a(this);
    public androidx.lifecycle.k0 X = null;
    public androidx.lifecycle.k0 Y = null;

    /* renamed from: com.tencent.mm.ui.MoreTabUI$1 */
    public class AnonymousClass1 implements x20.j {
        public AnonymousClass1() {
        }

        @Override // x20.j
        public void a(com.tencent.mm.storage.y2 y2Var, int i16, String str) throws NumberFormatException {
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_REDDOT_WORDING_STRING_SYNC;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (y2Var == y2Var2 || y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_ICON_STRING_SYNC) {
                int i17 = MoreTabUI.f185370s1;
                moreTabUI.y0();
            } else if (y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_WALLET_MORE_TAB_STRING_SYNC || y2Var == com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC) {
                int i18 = MoreTabUI.f185370s1;
                moreTabUI.G0();
            } else if (y2Var == com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC) {
                int i19 = MoreTabUI.f185370s1;
                moreTabUI.D0();
            }
            ((com.tencent.mm.ui.base.preference.h0) moreTabUI.f185377s).notifyDataSetChanged();
        }

        @Override // x20.j
        public void b(int i16, int i17, String str) throws NumberFormatException {
            AccountInfoPreference accountInfoPreference;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (i16 == 262145 || i16 == 266260 || i16 == 262157 || i16 == 266267 || i16 == 262158 || i16 == 262164) {
                int i18 = MoreTabUI.f185370s1;
                moreTabUI.D0();
                moreTabUI.C0();
            } else if (i16 == 262147) {
                int i19 = MoreTabUI.f185370s1;
                moreTabUI.z0();
            } else if (i16 == 262156) {
                int i26 = MoreTabUI.f185370s1;
                moreTabUI.G0();
            } else if (i16 == 262152) {
                int i27 = MoreTabUI.f185370s1;
                moreTabUI.y0();
            } else if (i16 == 352279) {
                int i28 = MoreTabUI.f185370s1;
                moreTabUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "updateBubbleTip %s", str);
                if (!moreTabUI.F && (accountInfoPreference = moreTabUI.G) != null && moreTabUI.f185379u != null) {
                    accountInfoPreference.T();
                }
            } else if (i16 == 352280 && moreTabUI.P) {
                ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                if (ke0.a.g().l(352280)) {
                    ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(352280, false);
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) moreTabUI.f185377s).notifyDataSetChanged();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$10 */
    /* loaded from: classes14.dex */
    class AnonymousClass10 implements CdnLogic.AppCallback {
        public AnonymousClass10(MoreTabUI moreTabUI) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public String[] combineResolveHost(String str, int i16, int i17, int[] iArr) {
            return new String[0];
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public boolean isUsingWangKaService(int i16) {
            return false;
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void onBadNetworkProbed() {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void onTaskTearDown(String str, CdnLogic.DownloadTaskProfile downloadTaskProfile, String str2) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportFlow(int i16, int i17, int i18, int i19) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportFlowWithTag(String str, int i16, long j16, long j17, long j18, long j19) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportGroupIDKey(int[] iArr, int[] iArr2, int[] iArr3, int i16, boolean z16) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportIDKey(long j16, long j17, long j18, boolean z16) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportKV(long j16, String str, boolean z16, boolean z17, long j17) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void reportKVNoFreqLimit(long j16, String str) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MoreTabUI", "!no impl!", null);
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void requestGetCDN(int i16) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public void requestSnsGetCdnDistance(int i16, int i17, int i18) {
        }

        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
        public String[] resolveHost(String str, boolean z16, int[] iArr) {
            return new String[0];
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$11 */
    class AnonymousClass11 implements androidx.lifecycle.k0 {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.ui.base.preference.r f185391d;

        public AnonymousClass11(com.tencent.mm.ui.base.preference.r rVar) {
            rVar = rVar;
        }

        @Override // androidx.lifecycle.k0
        public void onChanged(Object obj) {
            com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
            NormalIconTipPreference normalIconTipPreference = (NormalIconTipPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_my_finder_album");
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (aVar == null) {
                normalIconTipPreference.k0(false);
                int i16 = MoreTabUI.f185370s1;
                moreTabUI.B0();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "[onChanged] result=%s", aVar);
            if (!aVar.f99557a) {
                normalIconTipPreference.k0(false);
                int i17 = MoreTabUI.f185370s1;
                moreTabUI.B0();
                return;
            }
            kr2 kr2Var = aVar.f99558b;
            if (kr2Var == null || !TextUtils.isEmpty(kr2Var.f403374f)) {
                normalIconTipPreference.j0(kr2Var.f403374f, -1, -7566196);
                normalIconTipPreference.h0(0);
            } else {
                normalIconTipPreference.h0(8);
            }
            normalIconTipPreference.k0(true);
            normalIconTipPreference.R1 = "";
            normalIconTipPreference.m0();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$12 */
    class AnonymousClass12 implements Runnable {
        public AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16 = MoreTabUI.f185370s1;
            MoreTabUI.this.y0();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$13 */
    class AnonymousClass13 implements View.OnClickListener {
        public AnonymousClass13() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PullDownListView pullDownListView;
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (moreTabUI.storyGallery != null && moreTabUI.B && (pullDownListView = moreTabUI.f185379u) != null && pullDownListView.f198739J) {
                moreTabUI.storyGallery.p();
            }
            if (moreTabUI.M) {
                tw4.u7.makeText(moreTabUI.getContext(), moreTabUI.getResources().getString(R.string.jn0), 0).show();
            } else {
                PullDownListView pullDownListView2 = moreTabUI.f185379u;
                if (pullDownListView2 != null && moreTabUI.D) {
                    pullDownListView2.o();
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$15 */
    class AnonymousClass15 implements xu0.h {

        /* renamed from: a */
        public final /* synthetic */ IconPreference f185395a;

        /* renamed from: com.tencent.mm.ui.MoreTabUI$15$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Bitmap f185396d;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                iconPreference.Y(bitmap);
                iconPreference.a0(0);
            }
        }

        /* renamed from: com.tencent.mm.ui.MoreTabUI$15$2 */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                iconPreference.a0(8);
            }
        }

        public AnonymousClass15(MoreTabUI moreTabUI, IconPreference iconPreference) {
            iconPreference = iconPreference;
        }

        @Override // xu0.h
        public void a(String str, View view, yu0.b bVar) {
            Bitmap bitmap;
            if (bVar.f439712a != 0 || (bitmap = bVar.f439715d) == null) {
                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.15.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        iconPreference.a0(8);
                    }
                });
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.15.1

                    /* renamed from: d */
                    public final /* synthetic */ Bitmap f185396d;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                        iconPreference.Y(bitmap);
                        iconPreference.a0(0);
                    }
                });
            }
        }

        @Override // xu0.h
        public Bitmap b(String str, View view, yu0.b bVar) {
            return null;
        }

        @Override // xu0.h
        public void c(String str, View view) {
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$16 */
    public class AnonymousClass16 implements View.OnLayoutChangeListener {
        public AnonymousClass16() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
            int i36 = MoreTabUI.f185370s1;
            MoreTabUI moreTabUI = MoreTabUI.this;
            moreTabUI.e0(i19 - i17);
            int iB = s44.e.b(moreTabUI.getContext(), view);
            Activity context = moreTabUI.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            boolean zL3 = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).L3();
            if (moreTabUI.S == iB || !zL3 || moreTabUI.f185379u == null || moreTabUI.f185386z == null) {
                return;
            }
            moreTabUI.S = s44.e.b(moreTabUI.getContext(), view);
            Activity context2 = moreTabUI.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).K3(moreTabUI.S);
            int i37 = moreTabUI.S;
            PullDownListView pullDownListView = moreTabUI.f185379u;
            int i38 = s44.e.a(moreTabUI.getActivity())[1];
            pullDownListView.f198742f = true;
            pullDownListView.A = i37;
            pullDownListView.f198743g = false;
            pullDownListView.B = i38;
            moreTabUI.f185379u.setTranslationListener(new n55.n() { // from class: com.tencent.mm.ui.MoreTabUI.17

                /* renamed from: a */
                public final /* synthetic */ int f185400a;

                public AnonymousClass17(int i372) {
                    i = i372;
                }

                @Override // n55.n
                public void a(float f16) {
                    MoreTabUI moreTabUI2 = MoreTabUI.this;
                    if (moreTabUI2.D) {
                        int i39 = i;
                        float f17 = f16 / i39;
                        if (f16 < 0.0f) {
                            f17 = 0.0f;
                        }
                        if (f16 > i39) {
                            f17 = 1.0f;
                        }
                        moreTabUI2.f185386z.setTranslationY(f16);
                        Activity context3 = moreTabUI2.getContext();
                        kotlin.jvm.internal.o.g(context3, "context");
                        d05.z zVar2 = d05.z.f207384a;
                        if (!(context3 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((j64.e) zVar2.a((AppCompatActivity) context3).a(j64.e.class)).M3(f17, f16, i39);
                        AccountInfoPreference accountInfoPreference = moreTabUI2.G;
                        if (accountInfoPreference != null) {
                            View view2 = accountInfoPreference.Q;
                            if (view2 != null) {
                                float f18 = 1.0f * (1.0f - f17);
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(Float.valueOf(f18));
                                Collections.reverse(arrayList);
                                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                                ie0.a.f(view2, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                View view3 = moreTabUI2.G.S;
                                if (view3 != null) {
                                    if (f18 <= 0.0f) {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(0);
                                        Collections.reverse(arrayList2);
                                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                        ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(8);
                                        Collections.reverse(arrayList3);
                                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                        ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    }
                                }
                            }
                            s44.i0 i0VarN0 = moreTabUI2.n0();
                            if (i0VarN0 != null) {
                                i0VarN0.i(f17, f16, i39);
                            }
                            moreTabUI2.f185379u.getTranslationY();
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$17 */
    class AnonymousClass17 implements n55.n {

        /* renamed from: a */
        public final /* synthetic */ int f185400a;

        public AnonymousClass17(int i372) {
            i = i372;
        }

        @Override // n55.n
        public void a(float f16) {
            MoreTabUI moreTabUI2 = MoreTabUI.this;
            if (moreTabUI2.D) {
                int i39 = i;
                float f17 = f16 / i39;
                if (f16 < 0.0f) {
                    f17 = 0.0f;
                }
                if (f16 > i39) {
                    f17 = 1.0f;
                }
                moreTabUI2.f185386z.setTranslationY(f16);
                Activity context3 = moreTabUI2.getContext();
                kotlin.jvm.internal.o.g(context3, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar2.a((AppCompatActivity) context3).a(j64.e.class)).M3(f17, f16, i39);
                AccountInfoPreference accountInfoPreference = moreTabUI2.G;
                if (accountInfoPreference != null) {
                    View view2 = accountInfoPreference.Q;
                    if (view2 != null) {
                        float f18 = 1.0f * (1.0f - f17);
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Float.valueOf(f18));
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        View view3 = moreTabUI2.G.S;
                        if (view3 != null) {
                            if (f18 <= 0.0f) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(0);
                                Collections.reverse(arrayList2);
                                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(8);
                                Collections.reverse(arrayList3);
                                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }
                    s44.i0 i0VarN0 = moreTabUI2.n0();
                    if (i0VarN0 != null) {
                        i0VarN0.i(f17, f16, i39);
                    }
                    moreTabUI2.f185379u.getTranslationY();
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$18 */
    public class AnonymousClass18 implements PullDownListView.IPullDownCallback {

        /* renamed from: com.tencent.mm.ui.MoreTabUI$18$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                MoreTabUI moreTabUI = MoreTabUI.this;
                int i16 = MoreTabUI.f185370s1;
                moreTabUI.v0();
                MoreTabUI.this.r0(0);
                MoreTabUI moreTabUI2 = MoreTabUI.this;
                moreTabUI2.t0(moreTabUI2.B);
                View view = MoreTabUI.this.f185382x;
                if (view != null) {
                    view.setTranslationY(0.0f);
                }
            }
        }

        public AnonymousClass18() {
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void a(int i16) {
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D || moreTabUI.storyGallery == null) {
                return;
            }
            moreTabUI.storyGallery.d(i16);
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void c() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onMuteIn", null);
            MoreTabUI.this.f185380v.a();
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void e(int i16) {
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D || moreTabUI.storyGallery == null) {
                return;
            }
            moreTabUI.storyGallery.f(i16);
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void g() {
            MoreTabUI.this.f185380v.b();
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void h(int i16) {
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D || moreTabUI.storyGallery == null) {
                return;
            }
            moreTabUI.storyGallery.g(i16);
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void onPostClose() {
            s44.i0 i0VarN0;
            ie0.a.a("com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostClose", "()V", this);
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPostClose, hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                    i0VarN0.C(false);
                    i0VarN0.onPostClose();
                }
                Object bounceView = moreTabUI.getBounceView();
                if (bounceView != null) {
                    ((NestedBounceView) bounceView).mPullDownEnableFlag |= 2;
                }
                Activity context = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).O3(true);
                Activity context2 = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).D3();
            } else {
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(moreTabUI.storyGallery == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onPostClose, storyGallery is null?:%s", objArr);
                if (moreTabUI.storyGallery != null) {
                    moreTabUI.storyGallery.n(true);
                    moreTabUI.storyGallery.post(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.18.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                            MoreTabUI moreTabUI2 = MoreTabUI.this;
                            int i16 = MoreTabUI.f185370s1;
                            moreTabUI2.v0();
                            MoreTabUI.this.r0(0);
                            MoreTabUI moreTabUI22 = MoreTabUI.this;
                            moreTabUI22.t0(moreTabUI22.B);
                            View view = MoreTabUI.this.f185382x;
                            if (view != null) {
                                view.setTranslationY(0.0f);
                            }
                        }
                    });
                }
                moreTabUI.F = false;
                moreTabUI.A.c();
                if (moreTabUI.P && !moreTabUI.B) {
                    d24.d.f207640n.f58021i = System.currentTimeMillis();
                }
            }
            AccountInfoPreference accountInfoPreference = moreTabUI.G;
            if (accountInfoPreference != null && moreTabUI.f185379u != null) {
                accountInfoPreference.T();
            }
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostClose", "()V");
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void onPostOpen(boolean z16) {
            s44.i0 i0VarN0;
            ArrayList arrayList = new ArrayList();
            arrayList.add(Boolean.valueOf(z16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostOpen", "(Z)V", this, array);
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onPostOpen: hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                    i0VarN0.onPostOpen(z16);
                }
                moreTabUI.r0(8);
                Object bounceView = moreTabUI.getBounceView();
                if (bounceView != null) {
                    ((NestedBounceView) bounceView).mPullDownEnableFlag &= -3;
                }
                Activity context = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).O3(false);
                Activity context2 = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).E3();
            } else {
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(moreTabUI.storyGallery == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onPostOpen, storyGallery is null?:%s", objArr);
                if (moreTabUI.storyGallery != null) {
                    StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
                    storyPreviewReportStruct.f57998e = 1L;
                    storyPreviewReportStruct.f58014u = 1L;
                    moreTabUI.storyGallery.o(z16, true);
                    moreTabUI.r0(8);
                    if (moreTabUI.getContext() instanceof LauncherUI) {
                        ((LauncherUI) moreTabUI.getContext()).getHomeUI().getClass();
                    }
                    if (eo.h.c(19)) {
                        moreTabUI.getWindow().setFlags(201327616, 201327616);
                    } else {
                        moreTabUI.getWindow().setFlags(1024, 1024);
                    }
                }
                moreTabUI.F = true;
                if (!moreTabUI.B && !moreTabUI.N) {
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_STORY_PULL_DOWN_COUNT_INT;
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
                    moreTabUI.h0();
                }
            }
            AccountInfoPreference accountInfoPreference = moreTabUI.G;
            if (accountInfoPreference != null) {
                accountInfoPreference.V();
            }
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostOpen", "(Z)V");
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void onPreClose() {
            PullDownListView pullDownListView;
            s44.i0 i0VarN0;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPreClose, hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                    i0VarN0.onPreClose();
                }
                Activity context = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).F3();
            } else if (moreTabUI.storyGallery != null) {
                moreTabUI.storyGallery.i();
            }
            AccountInfoPreference accountInfoPreference = moreTabUI.G;
            if (accountInfoPreference == null || (pullDownListView = moreTabUI.f185379u) == null) {
                return;
            }
            accountInfoPreference.f180618l1 = pullDownListView.f198739J;
        }

        @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
        public void onPreOpen() {
            PullDownListView pullDownListView;
            s44.i0 i0VarN0;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPreOpen, HasStatus=%s", Boolean.valueOf(moreTabUI.C));
                if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                    i0VarN0.C(true);
                    i0VarN0.onPreOpen();
                }
                Activity context = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                com.tencent.mm.plugin.textstatus.ui.c2 c2VarI3 = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).I3();
                if (c2VarI3 != null) {
                    c2VarI3.onPreOpen();
                }
            } else {
                if (moreTabUI.storyGallery != null) {
                    moreTabUI.storyGallery.j();
                }
                if (moreTabUI.P && !moreTabUI.B) {
                    d24.d dVar = d24.d.f207627a;
                    d24.d.f207640n.f58018f = System.currentTimeMillis();
                    dVar.d();
                }
            }
            AccountInfoPreference accountInfoPreference = moreTabUI.G;
            if (accountInfoPreference == null || (pullDownListView = moreTabUI.f185379u) == null) {
                return;
            }
            accountInfoPreference.f180618l1 = pullDownListView.f198739J;
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$19 */
    /* loaded from: classes3.dex */
    class AnonymousClass19 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f185404d;

        public AnonymousClass19(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            View view = view;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MoreTabUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.startAnimation(AnimationUtils.loadAnimation(MoreTabUI.this.getContext(), R.anim.bd));
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$20 */
    class AnonymousClass20 implements Runnable {
        public AnonymousClass20() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoreTabUI.this.f185379u.n();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$21 */
    class AnonymousClass21 implements View.OnClickListener {
        public AnonymousClass21() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MoreTabUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onClick: mActionBarRoot", null);
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.M) {
                tw4.u7.makeText(moreTabUI.getContext(), moreTabUI.getResources().getString(R.string.jn0), 0).show();
            } else {
                PullDownListView pullDownListView = moreTabUI.f185379u;
                if (pullDownListView != null && pullDownListView.f198739J && moreTabUI.D) {
                    pullDownListView.o();
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$22 */
    class AnonymousClass22 implements Runnable {
        public AnonymousClass22() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoreTabUI.this.f185379u.n();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$3 */
    /* loaded from: classes8.dex */
    public class AnonymousClass3 implements d50.i {
        public AnonymousClass3() {
        }

        @Override // d50.i
        public void a() {
            int i16 = MoreTabUI.f185370s1;
            MoreTabUI.this.p0();
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$4 */
    public class AnonymousClass4 extends IListener<ConfigUpdatedEvent> {
        public AnonymousClass4(MoreTabUI moreTabUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 320120113;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException {
            dl.m3 m3Var;
            int iOptInt;
            ConfigUpdatedEvent configUpdatedEvent = (ConfigUpdatedEvent) iEvent;
            if (configUpdatedEvent != null && (m3Var = configUpdatedEvent.f51420g) != null) {
                if (!tq4.lf.f366628i && !yy0.t1.b(m3Var.f213570a)) {
                    String str = m3Var.f213570a;
                    iw1.d0 d0Var = iw1.d0.clicfg_full_pkg_update_default_params;
                    if (str.equals("clicfg_full_pkg_update_default_params")) {
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Fa();
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
                        try {
                            iOptInt = new JSONObject(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(d0Var, "", true)).optInt("reddotType", 0);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Updater.PluginUpdater", "getXFullCheckOnlyShowNewRedDot: %d", Integer.valueOf(iOptInt));
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Updater.PluginUpdater", e16, "", new Object[0]);
                            iOptInt = 0;
                        }
                        String strYa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ya(iOptInt);
                        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                        ke0.a.g().r(262145, false);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 33L, 1L, false);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener clicfg_full_pkg_update_default_params, canShowReddot = %s.", Boolean.valueOf(!TextUtils.isEmpty(strYa)));
                        HashMap mapBa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ba();
                        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("update_has_new_package", (mapBa == null || mapBa.isEmpty()) ? false : true);
                    }
                }
                if (!yy0.t1.b(m3Var.f213570a) && (m3Var.f213570a.startsWith("clicfg_mmdiff_patch_pkg_update_params") || m3Var.f213570a.startsWith("clicfg_tinker_patch_pkg_update_params"))) {
                    ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ma(true, false, false);
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$5 */
    public class AnonymousClass5 extends IListener<UpgradeConfigEvent> {
        public AnonymousClass5(MoreTabUI moreTabUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -423338260;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            h00 h00Var;
            UpgradeConfigEvent upgradeConfigEvent = (UpgradeConfigEvent) iEvent;
            if (upgradeConfigEvent != null && (h00Var = upgradeConfigEvent.f52270g) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener upgradeConfigEventIListener\uff0c event.data.configName = %s\uff0c event.data.updateClientVersionCode = %s", h00Var.f212975a, Integer.valueOf(h00Var.f212976b));
                ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
                if ("mmdiff_apk_has_update_notify".equals(h00Var.f212975a)) {
                    ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ob(h00Var.f212976b);
                    eu.l0 l0Var = (eu.l0) bv4.n0.c(eu.l0.class);
                    int i16 = h00Var.f212977c;
                    int i17 = i16 != 3 ? 101 : 201;
                    ((du.e0) l0Var).getClass();
                    fy2.f.h(i17, i16);
                } else if ("mmdiff_clear_update_redot".equals(h00Var.f212975a)) {
                    ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Fa();
                } else if ("mmdiff_apk_has_ready".equals(h00Var.f212975a)) {
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener upgradeConfigEventIListener\uff0cshowNotification apk install.", null);
                        Intent intent = new Intent();
                        intent.putExtra("notify_type_extra", "mmdiff_apk_has_ready");
                        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.plugin.hp.mmdiff.MMDiffInstallApkService");
                        ((bb0.q) ((cb0.o) bv4.n0.c(cb0.o.class))).aa(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l88), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k3y), PendingIntent.getService(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, intent, eo.g0.a(268435456)));
                    } catch (Throwable th6) {
                        ShareTinkerLog.e("MicroMsg.MoreTabUI", "run result service fail, exception:" + th6, new Object[0]);
                    }
                    eu.l0 l0Var2 = (eu.l0) bv4.n0.c(eu.l0.class);
                    int i18 = h00Var.f212977c;
                    int i19 = i18 != 3 ? 102 : 202;
                    ((du.e0) l0Var2).getClass();
                    fy2.f.h(i19, i18);
                } else if ("mmdiff_goto_apk_install".equals(h00Var.f212975a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "upgradeConfigEventIListener, checkMMDiffBoostInstall.", null);
                    ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ga();
                    ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
                    fy2.f.h(104, 4);
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$6 */
    class AnonymousClass6 implements n55.m {

        /* renamed from: a */
        public int f185410a = 0;

        public AnonymousClass6() {
        }

        @Override // n55.m
        public void a(float f16) {
            int i16 = this.f185410a;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (i16 == 0) {
                this.f185410a = moreTabUI.f185382x.getHeight();
            }
            int i17 = this.f185410a - ((int) (f16 + 0.5f));
            if (i17 > 0) {
                moreTabUI.f185384y.a(true, i17);
            } else {
                moreTabUI.f185384y.a(false, 0);
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$7 */
    /* loaded from: classes3.dex */
    class AnonymousClass7 implements AbsListView.OnScrollListener {
        public AnonymousClass7(MoreTabUI moreTabUI) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(absListView);
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i18));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(absListView);
            arrayList.add(Integer.valueOf(i16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$8 */
    class AnonymousClass8 implements tw4.o4 {
        public AnonymousClass8(MoreTabUI moreTabUI) {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(tw4.g4 g4Var) {
            g4Var.f(0, WxaLiteAppInfo.KEY_LITE_APP_LIST);
            g4Var.f(3, "weui");
            g4Var.f(4, "KindaUI");
            g4Var.f(5, "reset mars");
            g4Var.f(6, "test log");
            g4Var.f(7, "test code");
        }
    }

    /* renamed from: com.tencent.mm.ui.MoreTabUI$9 */
    /* loaded from: classes11.dex */
    class AnonymousClass9 implements tw4.t4 {
        public AnonymousClass9() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
            int itemId = menuItem.getItemId();
            int i17 = 0;
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (itemId == 0) {
                int i18 = MoreTabUI.f185370s1;
                moreTabUI.getClass();
                i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                Activity context = moreTabUI.getContext();
                ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                com.tencent.mm.plugin.lite.w.initLib();
                Intent intent = new Intent(context, (Class<?>) WxaLiteAppListUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/lite/LiteAppFeatureService", "startLiteAppListUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/feature/lite/LiteAppFeatureService", "startLiteAppListUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            switch (itemId) {
                case 2:
                    int i19 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    return;
                case 3:
                    int i26 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    s.e.a(bv4.n0.c(ka4.a.class));
                    moreTabUI.getContext();
                    new Intent();
                    throw null;
                case 4:
                    int i27 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startUiTest("");
                    return;
                case 5:
                    int i28 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    while (i17 < 100) {
                        rg0.j1.d().t();
                        i17++;
                    }
                    return;
                case 6:
                    int i29 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "cpan xxx end", null);
                    while (i17 < 10) {
                        CommandProcessorEvent commandProcessorEvent = new CommandProcessorEvent();
                        dl.k3 k3Var = commandProcessorEvent.f51418g;
                        k3Var.f213380a = "//tinker down";
                        k3Var.f213381b = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        commandProcessorEvent.e();
                        hu0.c3.Ia().ma(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        i17++;
                    }
                    return;
                case 7:
                    int i36 = MoreTabUI.f185370s1;
                    moreTabUI.getClass();
                    Mars.loadDependentLibrariesAll();
                    Context context2 = new Context("test");
                    AppManager appManager = new AppManager(context2);
                    context2.addManager(AppManager.class, appManager);
                    AppManagerCallback appManagerCallback = new AppManagerCallback(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    appManager.setCallback(appManagerCallback);
                    StnManager stnManager = new StnManager(context2);
                    context2.addManager(StnManager.class, stnManager);
                    stnManager.setCallback(new StnManagerCallback());
                    MMStnManager mMStnManager = new MMStnManager(context2);
                    context2.addManager(MMStnManager.class, mMStnManager);
                    mMStnManager.setCallback(new MMStnManagerCallback());
                    CdnManager cdnManager = new CdnManager(context2);
                    context2.addManager(CdnManager.class, cdnManager);
                    cdnManager.setAppCallback(new CdnLogic.AppCallback(moreTabUI) { // from class: com.tencent.mm.ui.MoreTabUI.10
                        public AnonymousClass10(MoreTabUI moreTabUI2) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public String[] combineResolveHost(String str, int i162, int i172, int[] iArr) {
                            return new String[0];
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public boolean isUsingWangKaService(int i162) {
                            return false;
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void onBadNetworkProbed() {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void onTaskTearDown(String str, CdnLogic.DownloadTaskProfile downloadTaskProfile, String str2) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportFlow(int i162, int i172, int i182, int i192) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportFlowWithTag(String str, int i162, long j16, long j17, long j18, long j19) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportGroupIDKey(int[] iArr, int[] iArr2, int[] iArr3, int i162, boolean z16) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportIDKey(long j16, long j17, long j18, boolean z16) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportKV(long j16, String str, boolean z16, boolean z17, long j17) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void reportKVNoFreqLimit(long j16, String str) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MoreTabUI", "!no impl!", null);
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void requestGetCDN(int i162) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public void requestSnsGetCdnDistance(int i162, int i172, int i182) {
                        }

                        @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
                        public String[] resolveHost(String str, boolean z16, int[] iArr) {
                            return new String[0];
                        }
                    });
                    SmcManager smcManager = new SmcManager(context2);
                    context2.addManager(SmcManager.class, smcManager);
                    smcManager.setCallback(new SmcManagerCallback(com.tencent.mm.sdk.platformtools.a3.f181960a));
                    appManagerCallback.getAccountInfo();
                    appManagerCallback.getAppFilePath();
                    appManagerCallback.getClientVersion();
                    appManagerCallback.getDeviceType();
                    smcManager.flushAllReportData();
                    smcManager.getStrategyVersions();
                    smcManager.isInitiated();
                    smcManager.SetMaxLogItemSize(111000L);
                    smcManager.writeImportKvData(0L, "0", false, false);
                    appManager.onDestroy();
                    stnManager.onDestroy();
                    mMStnManager.onDestroy();
                    smcManager.onDestroy();
                    cdnManager.onDestroy();
                    context2.onDestroy();
                    return;
                default:
                    return;
            }
        }
    }

    public static class NewTipsXmlListener implements com.tencent.mm.plugin.newtips.model.n {

        /* renamed from: a */
        public IconPreference f185413a;

        public NewTipsXmlListener(IconPreference iconPreference) {
            this.f185413a = iconPreference;
        }

        @Override // com.tencent.mm.plugin.newtips.model.n
        public void a(com.tencent.mm.plugin.newtips.model.d dVar) {
            if (dVar != null && dVar.field_tipId == 1 && jc3.i.da().e(1)) {
                this.f185413a.i0(0);
                this.f185413a.g0(8);
                IconPreference iconPreference = this.f185413a;
                iconPreference.U = "";
                iconPreference.V = -1;
            }
        }
    }

    public class StoryCgiWatch implements com.tencent.mm.modelbase.u0 {
        public StoryCgiWatch(MoreTabUI moreTabUI) {
        }

        @Override // com.tencent.mm.modelbase.u0
        public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        }
    }

    public class StoryStatusMachine {

        /* renamed from: a */
        public int f185414a = 2;

        public StoryStatusMachine(AnonymousClass1 anonymousClass1) {
        }

        public void a() {
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.D) {
                if (moreTabUI.M) {
                    moreTabUI.C = false;
                    this.f185414a = 2;
                } else {
                    if (((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ba(tf1.a.a())) {
                        moreTabUI.C = true;
                        this.f185414a = 3;
                    } else {
                        moreTabUI.C = false;
                        this.f185414a = 2;
                    }
                }
                moreTabUI.B = false;
            } else {
                moreTabUI.B = false;
                this.f185414a = 2;
                moreTabUI.C = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "checkStoryStatus status=%s", Integer.valueOf(this.f185414a));
            c();
        }

        public void b(int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "forceToStatus %s", Integer.valueOf(i16));
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (i16 == 0) {
                moreTabUI.B = true;
            } else {
                moreTabUI.B = false;
            }
            if (i16 == 3) {
                moreTabUI.C = true;
            } else {
                moreTabUI.C = false;
            }
            this.f185414a = i16;
            c();
        }

        public void c() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "updateUIByStory status:%s", Integer.valueOf(this.f185414a));
            MoreTabUI moreTabUI = MoreTabUI.this;
            if (moreTabUI.getActivity() == null) {
                return;
            }
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Fa(moreTabUI.getActivity(), moreTabUI.f185379u);
            if (this.f185414a == 3) {
                moreTabUI.f185379u.setSelector(R.color.a);
                if (moreTabUI.getBounceView() != null) {
                    ((NestedBounceView) moreTabUI.getBounceView()).h(false);
                }
            } else {
                moreTabUI.f185379u.setSelector(R.color.a9e);
                if (moreTabUI.getBounceView() != null) {
                    ((NestedBounceView) moreTabUI.getBounceView()).h(true);
                }
            }
            int i16 = this.f185414a;
            if (i16 == 0) {
                moreTabUI.f185379u.setBackground(lk.d(moreTabUI.getContext(), R.attr.hf));
                moreTabUI.f185379u.setSupportOverscroll(moreTabUI.B);
                moreTabUI.N = false;
                moreTabUI.f185371J = is4.a.f(moreTabUI.getContext(), R.dimen.a8f);
                if (moreTabUI.storyGallery != null) {
                    ((RelativeLayout.LayoutParams) moreTabUI.storyGallery.getLayoutParams()).topMargin = moreTabUI.K;
                    PullDownListView pullDownListView = moreTabUI.f185379u;
                    AbsStoryGallery absStoryGallery = moreTabUI.storyGallery;
                    int i17 = moreTabUI.f185371J;
                    int i18 = moreTabUI.K;
                    pullDownListView.G = absStoryGallery;
                    pullDownListView.Q = i17;
                    pullDownListView.P = i18;
                    pullDownListView.f198748n = 0;
                    pullDownListView.f198747m = 0;
                }
                moreTabUI.f185379u.setMuteView(moreTabUI.f185380v);
                MoreTabUI.c0(moreTabUI, moreTabUI.B);
                moreTabUI.r0(0);
                moreTabUI.t0(moreTabUI.B);
                PullDownListView pullDownListView2 = moreTabUI.f185379u;
                pullDownListView2.f198742f = false;
                pullDownListView2.f198743g = true;
                AccountInfoPreference accountInfoPreference = moreTabUI.G;
                if (accountInfoPreference != null) {
                    accountInfoPreference.W(moreTabUI.B, moreTabUI.N, moreTabUI.C);
                    return;
                }
                return;
            }
            if (i16 == 1) {
                moreTabUI.f185379u.setSupportOverscroll(true);
                moreTabUI.h0();
                if (moreTabUI.N) {
                    moreTabUI.f185379u.setBackground(lk.d(moreTabUI.getContext(), R.attr.hg));
                } else {
                    moreTabUI.f185379u.setBackground(lk.d(moreTabUI.getContext(), R.attr.hf));
                }
                if (moreTabUI.storyGallery != null) {
                    ((RelativeLayout.LayoutParams) moreTabUI.storyGallery.getLayoutParams()).topMargin = moreTabUI.I;
                    PullDownListView pullDownListView3 = moreTabUI.f185379u;
                    AbsStoryGallery absStoryGallery2 = moreTabUI.storyGallery;
                    int i19 = moreTabUI.f185371J;
                    int i26 = moreTabUI.I;
                    pullDownListView3.G = absStoryGallery2;
                    pullDownListView3.Q = i19;
                    pullDownListView3.P = i26;
                    pullDownListView3.f198748n = 0;
                    pullDownListView3.f198747m = 0;
                }
                moreTabUI.f185379u.setMuteView(null);
                MoreTabUI.c0(moreTabUI, moreTabUI.B);
                moreTabUI.r0(0);
                moreTabUI.t0(moreTabUI.B);
                AccountInfoPreference accountInfoPreference2 = moreTabUI.G;
                if (accountInfoPreference2 != null) {
                    accountInfoPreference2.W(moreTabUI.B, moreTabUI.N, moreTabUI.C);
                }
                PullDownListView pullDownListView4 = moreTabUI.f185379u;
                pullDownListView4.f198742f = false;
                pullDownListView4.f198743g = true;
                return;
            }
            if (i16 == 2) {
                moreTabUI.f185379u.setBackground(lk.d(moreTabUI.getContext(), R.attr.hg));
                moreTabUI.f185379u.setSupportOverscroll(moreTabUI.B);
                PullDownListView pullDownListView5 = moreTabUI.f185379u;
                pullDownListView5.f198742f = false;
                pullDownListView5.f198743g = true;
                MoreTabUI.c0(moreTabUI, moreTabUI.B);
                if (moreTabUI.getContext() instanceof LauncherUI) {
                    ((LauncherUI) moreTabUI.getContext()).getHomeUI().getClass();
                }
                AccountInfoPreference accountInfoPreference3 = moreTabUI.G;
                if (accountInfoPreference3 != null) {
                    accountInfoPreference3.W(moreTabUI.B, moreTabUI.N, moreTabUI.C);
                    return;
                }
                return;
            }
            if (i16 != 3) {
                return;
            }
            Activity context = moreTabUI.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            moreTabUI.f185379u.setSupportOverscroll(((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).L3());
            moreTabUI.f185379u.setBackground(null);
            moreTabUI.f185379u.setMuteView(null);
            MoreTabUI.c0(moreTabUI, moreTabUI.C);
            AccountInfoPreference accountInfoPreference4 = moreTabUI.G;
            if (accountInfoPreference4 != null) {
                accountInfoPreference4.W(moreTabUI.B, moreTabUI.N, moreTabUI.C);
            }
        }
    }

    public MoreTabUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.Z = new IListener<ConfigUpdatedEvent>(this, b0Var) { // from class: com.tencent.mm.ui.MoreTabUI.4
            public AnonymousClass4(MoreTabUI this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 320120113;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException {
                dl.m3 m3Var;
                int iOptInt;
                ConfigUpdatedEvent configUpdatedEvent = (ConfigUpdatedEvent) iEvent;
                if (configUpdatedEvent != null && (m3Var = configUpdatedEvent.f51420g) != null) {
                    if (!tq4.lf.f366628i && !yy0.t1.b(m3Var.f213570a)) {
                        String str = m3Var.f213570a;
                        iw1.d0 d0Var = iw1.d0.clicfg_full_pkg_update_default_params;
                        if (str.equals("clicfg_full_pkg_update_default_params")) {
                            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Fa();
                            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
                            try {
                                iOptInt = new JSONObject(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(d0Var, "", true)).optInt("reddotType", 0);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Updater.PluginUpdater", "getXFullCheckOnlyShowNewRedDot: %d", Integer.valueOf(iOptInt));
                            } catch (JSONException e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Updater.PluginUpdater", e16, "", new Object[0]);
                                iOptInt = 0;
                            }
                            String strYa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ya(iOptInt);
                            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                            ke0.a.g().r(262145, false);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 33L, 1L, false);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener clicfg_full_pkg_update_default_params, canShowReddot = %s.", Boolean.valueOf(!TextUtils.isEmpty(strYa)));
                            HashMap mapBa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ba();
                            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("update_has_new_package", (mapBa == null || mapBa.isEmpty()) ? false : true);
                        }
                    }
                    if (!yy0.t1.b(m3Var.f213570a) && (m3Var.f213570a.startsWith("clicfg_mmdiff_patch_pkg_update_params") || m3Var.f213570a.startsWith("clicfg_tinker_patch_pkg_update_params"))) {
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ma(true, false, false);
                    }
                }
                return false;
            }
        };
        this.f185373p0 = new IListener<UpgradeConfigEvent>(this, b0Var2) { // from class: com.tencent.mm.ui.MoreTabUI.5
            public AnonymousClass5(MoreTabUI this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -423338260;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                h00 h00Var;
                UpgradeConfigEvent upgradeConfigEvent = (UpgradeConfigEvent) iEvent;
                if (upgradeConfigEvent != null && (h00Var = upgradeConfigEvent.f52270g) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener upgradeConfigEventIListener\uff0c event.data.configName = %s\uff0c event.data.updateClientVersionCode = %s", h00Var.f212975a, Integer.valueOf(h00Var.f212976b));
                    ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
                    if ("mmdiff_apk_has_update_notify".equals(h00Var.f212975a)) {
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ob(h00Var.f212976b);
                        eu.l0 l0Var = (eu.l0) bv4.n0.c(eu.l0.class);
                        int i16 = h00Var.f212977c;
                        int i17 = i16 != 3 ? 101 : 201;
                        ((du.e0) l0Var).getClass();
                        fy2.f.h(i17, i16);
                    } else if ("mmdiff_clear_update_redot".equals(h00Var.f212975a)) {
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Fa();
                    } else if ("mmdiff_apk_has_ready".equals(h00Var.f212975a)) {
                        try {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "listener upgradeConfigEventIListener\uff0cshowNotification apk install.", null);
                            Intent intent = new Intent();
                            intent.putExtra("notify_type_extra", "mmdiff_apk_has_ready");
                            intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.plugin.hp.mmdiff.MMDiffInstallApkService");
                            ((bb0.q) ((cb0.o) bv4.n0.c(cb0.o.class))).aa(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l88), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k3y), PendingIntent.getService(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, intent, eo.g0.a(268435456)));
                        } catch (Throwable th6) {
                            ShareTinkerLog.e("MicroMsg.MoreTabUI", "run result service fail, exception:" + th6, new Object[0]);
                        }
                        eu.l0 l0Var2 = (eu.l0) bv4.n0.c(eu.l0.class);
                        int i18 = h00Var.f212977c;
                        int i19 = i18 != 3 ? 102 : 202;
                        ((du.e0) l0Var2).getClass();
                        fy2.f.h(i19, i18);
                    } else if ("mmdiff_goto_apk_install".equals(h00Var.f212975a)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "upgradeConfigEventIListener, checkMMDiffBoostInstall.", null);
                        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ga();
                        ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
                        fy2.f.h(104, 4);
                    }
                }
                return false;
            }
        };
        this.f185385y0 = new View.OnLayoutChangeListener() { // from class: com.tencent.mm.ui.MoreTabUI.16
            public AnonymousClass16() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
                int i36 = MoreTabUI.f185370s1;
                MoreTabUI moreTabUI = MoreTabUI.this;
                moreTabUI.e0(i19 - i17);
                int iB = s44.e.b(moreTabUI.getContext(), view);
                Activity context = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                boolean zL3 = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).L3();
                if (moreTabUI.S == iB || !zL3 || moreTabUI.f185379u == null || moreTabUI.f185386z == null) {
                    return;
                }
                moreTabUI.S = s44.e.b(moreTabUI.getContext(), view);
                Activity context2 = moreTabUI.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).K3(moreTabUI.S);
                int i372 = moreTabUI.S;
                PullDownListView pullDownListView = moreTabUI.f185379u;
                int i38 = s44.e.a(moreTabUI.getActivity())[1];
                pullDownListView.f198742f = true;
                pullDownListView.A = i372;
                pullDownListView.f198743g = false;
                pullDownListView.B = i38;
                moreTabUI.f185379u.setTranslationListener(new n55.n() { // from class: com.tencent.mm.ui.MoreTabUI.17

                    /* renamed from: a */
                    public final /* synthetic */ int f185400a;

                    public AnonymousClass17(int i3722) {
                        i = i3722;
                    }

                    @Override // n55.n
                    public void a(float f16) {
                        MoreTabUI moreTabUI2 = MoreTabUI.this;
                        if (moreTabUI2.D) {
                            int i39 = i;
                            float f17 = f16 / i39;
                            if (f16 < 0.0f) {
                                f17 = 0.0f;
                            }
                            if (f16 > i39) {
                                f17 = 1.0f;
                            }
                            moreTabUI2.f185386z.setTranslationY(f16);
                            Activity context3 = moreTabUI2.getContext();
                            kotlin.jvm.internal.o.g(context3, "context");
                            d05.z zVar2 = d05.z.f207384a;
                            if (!(context3 instanceof AppCompatActivity)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            ((j64.e) zVar2.a((AppCompatActivity) context3).a(j64.e.class)).M3(f17, f16, i39);
                            AccountInfoPreference accountInfoPreference = moreTabUI2.G;
                            if (accountInfoPreference != null) {
                                View view2 = accountInfoPreference.Q;
                                if (view2 != null) {
                                    float f18 = 1.0f * (1.0f - f17);
                                    ArrayList arrayList = new ArrayList();
                                    ThreadLocal threadLocal = je0.c.f279565a;
                                    arrayList.add(Float.valueOf(f18));
                                    Collections.reverse(arrayList);
                                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                    view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                                    ie0.a.f(view2, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                    View view3 = moreTabUI2.G.S;
                                    if (view3 != null) {
                                        if (f18 <= 0.0f) {
                                            ArrayList arrayList2 = new ArrayList();
                                            arrayList2.add(0);
                                            Collections.reverse(arrayList2);
                                            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                            ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.add(8);
                                            Collections.reverse(arrayList3);
                                            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                            ie0.a.f(view3, "com/tencent/mm/ui/MoreTabUI$17", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        }
                                    }
                                }
                                s44.i0 i0VarN0 = moreTabUI2.n0();
                                if (i0VarN0 != null) {
                                    i0VarN0.i(f17, f16, i39);
                                }
                                moreTabUI2.f185379u.getTranslationY();
                            }
                        }
                    }
                });
            }
        };
        is4.a.b(getContext(), 48);
        is4.a.b(getContext(), 120);
        this.mPullDownCallback = new PullDownListView.IPullDownCallback() { // from class: com.tencent.mm.ui.MoreTabUI.18

            /* renamed from: com.tencent.mm.ui.MoreTabUI$18$1 */
            class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                    MoreTabUI moreTabUI2 = MoreTabUI.this;
                    int i16 = MoreTabUI.f185370s1;
                    moreTabUI2.v0();
                    MoreTabUI.this.r0(0);
                    MoreTabUI moreTabUI22 = MoreTabUI.this;
                    moreTabUI22.t0(moreTabUI22.B);
                    View view = MoreTabUI.this.f185382x;
                    if (view != null) {
                        view.setTranslationY(0.0f);
                    }
                }
            }

            public AnonymousClass18() {
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void a(int i16) {
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D || moreTabUI.storyGallery == null) {
                    return;
                }
                moreTabUI.storyGallery.d(i16);
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void c() {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onMuteIn", null);
                MoreTabUI.this.f185380v.a();
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void e(int i16) {
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D || moreTabUI.storyGallery == null) {
                    return;
                }
                moreTabUI.storyGallery.f(i16);
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void g() {
                MoreTabUI.this.f185380v.b();
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void h(int i16) {
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D || moreTabUI.storyGallery == null) {
                    return;
                }
                moreTabUI.storyGallery.g(i16);
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void onPostClose() {
                s44.i0 i0VarN0;
                ie0.a.a("com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostClose", "()V", this);
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPostClose, hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                    if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                        i0VarN0.C(false);
                        i0VarN0.onPostClose();
                    }
                    Object bounceView = moreTabUI.getBounceView();
                    if (bounceView != null) {
                        ((NestedBounceView) bounceView).mPullDownEnableFlag |= 2;
                    }
                    Activity context = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).O3(true);
                    Activity context2 = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context2, "context");
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).D3();
                } else {
                    Object[] objArr = new Object[1];
                    objArr[0] = Boolean.valueOf(moreTabUI.storyGallery == null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onPostClose, storyGallery is null?:%s", objArr);
                    if (moreTabUI.storyGallery != null) {
                        moreTabUI.storyGallery.n(true);
                        moreTabUI.storyGallery.post(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.18.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                                MoreTabUI moreTabUI2 = MoreTabUI.this;
                                int i16 = MoreTabUI.f185370s1;
                                moreTabUI2.v0();
                                MoreTabUI.this.r0(0);
                                MoreTabUI moreTabUI22 = MoreTabUI.this;
                                moreTabUI22.t0(moreTabUI22.B);
                                View view = MoreTabUI.this.f185382x;
                                if (view != null) {
                                    view.setTranslationY(0.0f);
                                }
                            }
                        });
                    }
                    moreTabUI.F = false;
                    moreTabUI.A.c();
                    if (moreTabUI.P && !moreTabUI.B) {
                        d24.d.f207640n.f58021i = System.currentTimeMillis();
                    }
                }
                AccountInfoPreference accountInfoPreference = moreTabUI.G;
                if (accountInfoPreference != null && moreTabUI.f185379u != null) {
                    accountInfoPreference.T();
                }
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostClose", "()V");
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void onPostOpen(boolean z16) {
                s44.i0 i0VarN0;
                ArrayList arrayList = new ArrayList();
                arrayList.add(Boolean.valueOf(z16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostOpen", "(Z)V", this, array);
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onPostOpen: hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                    if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                        i0VarN0.onPostOpen(z16);
                    }
                    moreTabUI.r0(8);
                    Object bounceView = moreTabUI.getBounceView();
                    if (bounceView != null) {
                        ((NestedBounceView) bounceView).mPullDownEnableFlag &= -3;
                    }
                    Activity context = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).O3(false);
                    Activity context2 = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context2, "context");
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).E3();
                } else {
                    Object[] objArr = new Object[1];
                    objArr[0] = Boolean.valueOf(moreTabUI.storyGallery == null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat onPostOpen, storyGallery is null?:%s", objArr);
                    if (moreTabUI.storyGallery != null) {
                        StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
                        storyPreviewReportStruct.f57998e = 1L;
                        storyPreviewReportStruct.f58014u = 1L;
                        moreTabUI.storyGallery.o(z16, true);
                        moreTabUI.r0(8);
                        if (moreTabUI.getContext() instanceof LauncherUI) {
                            ((LauncherUI) moreTabUI.getContext()).getHomeUI().getClass();
                        }
                        if (eo.h.c(19)) {
                            moreTabUI.getWindow().setFlags(201327616, 201327616);
                        } else {
                            moreTabUI.getWindow().setFlags(1024, 1024);
                        }
                    }
                    moreTabUI.F = true;
                    if (!moreTabUI.B && !moreTabUI.N) {
                        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_STORY_PULL_DOWN_COUNT_INT;
                        rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
                        moreTabUI.h0();
                    }
                }
                AccountInfoPreference accountInfoPreference = moreTabUI.G;
                if (accountInfoPreference != null) {
                    accountInfoPreference.V();
                }
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$18", "com/tencent/mm/ui/MoreTabUI$com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", "onPostOpen", "(Z)V");
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void onPreClose() {
                PullDownListView pullDownListView;
                s44.i0 i0VarN0;
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPreClose, hasStatus=%s", Boolean.valueOf(moreTabUI.C));
                    if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                        i0VarN0.onPreClose();
                    }
                    Activity context = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).F3();
                } else if (moreTabUI.storyGallery != null) {
                    moreTabUI.storyGallery.i();
                }
                AccountInfoPreference accountInfoPreference = moreTabUI.G;
                if (accountInfoPreference == null || (pullDownListView = moreTabUI.f185379u) == null) {
                    return;
                }
                accountInfoPreference.f180618l1 = pullDownListView.f198739J;
            }

            @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
            public void onPreOpen() {
                PullDownListView pullDownListView;
                s44.i0 i0VarN0;
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status_cat onPreOpen, HasStatus=%s", Boolean.valueOf(moreTabUI.C));
                    if (moreTabUI.G != null && (i0VarN0 = moreTabUI.n0()) != null) {
                        i0VarN0.C(true);
                        i0VarN0.onPreOpen();
                    }
                    Activity context = moreTabUI.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    com.tencent.mm.plugin.textstatus.ui.c2 c2VarI3 = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).I3();
                    if (c2VarI3 != null) {
                        c2VarI3.onPreOpen();
                    }
                } else {
                    if (moreTabUI.storyGallery != null) {
                        moreTabUI.storyGallery.j();
                    }
                    if (moreTabUI.P && !moreTabUI.B) {
                        d24.d dVar = d24.d.f207627a;
                        d24.d.f207640n.f58018f = System.currentTimeMillis();
                        dVar.d();
                    }
                }
                AccountInfoPreference accountInfoPreference = moreTabUI.G;
                if (accountInfoPreference == null || (pullDownListView = moreTabUI.f185379u) == null) {
                    return;
                }
                accountInfoPreference.f180618l1 = pullDownListView.f198739J;
            }
        };
        this.f185372l1 = false;
        this.f185374p1 = false;
        this.f185375q1 = false;
        this.f185376r1 = new StoryCgiWatch(this);
    }

    public static void c0(MoreTabUI moreTabUI, boolean z16) {
        Window window;
        View decorView;
        moreTabUI.getClass();
        Boolean boolValueOf = Boolean.valueOf(z16);
        int i16 = yy0.t1.f440489a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "updateStatusBarCell %s stack: %s", boolValueOf, new yy0.s1().toString());
        FragmentActivity activity = moreTabUI.getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility((z16 || oj.C()) ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
    }

    public final void A0() {
        MoreTabFinderPreference moreTabFinderPreference;
        com.tencent.mm.ui.base.preference.r rVar = this.f185377s;
        if (rVar == null || (moreTabFinderPreference = (MoreTabFinderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_my_finder_and_biz")) == null || moreTabFinderPreference.U1) {
            return;
        }
        moreTabFinderPreference.r0();
    }

    public final void B0() {
        MoreTabFinderPreference moreTabFinderPreference;
        com.tencent.mm.ui.base.preference.r rVar = this.f185377s;
        if (rVar == null || (moreTabFinderPreference = (MoreTabFinderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_my_finder_album")) == null || moreTabFinderPreference.J1) {
            return;
        }
        moreTabFinderPreference.r0();
    }

    public final void C0() {
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_my_album", false);
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_my_album");
        boolean z16 = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_STORY_NEED_DISPLAY_ALBUM_GUIDE_BOOLEAN_SYNC, true) && this.Q;
        normalIconNewTipPreference.r0(this.f185377s);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(normalIconNewTipPreference);
        normalIconNewTipPreference.m0();
        if (normalIconNewTipPreference.j(z16)) {
            return;
        }
        if (z16) {
            normalIconNewTipPreference.i0(0);
        } else {
            this.Q = false;
            normalIconNewTipPreference.i0(8);
        }
    }

    public final void D0() {
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("more_setting", false);
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("more_setting");
        if (normalIconNewTipPreference != null) {
            normalIconNewTipPreference.S(getString(R.string.izw));
            normalIconNewTipPreference.d0(8);
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(normalIconNewTipPreference);
            normalIconNewTipPreference.r0(this.f185377s);
            normalIconNewTipPreference.m0();
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zE = ke0.a.g().e(262145, 266242);
            boolean z16 = ((el4.q) ((fl4.x) bv4.n0.c(fl4.x.class))).aa() || ((el4.q) ((fl4.x) bv4.n0.c(fl4.x.class))).da() || ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_SETTING_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue() > ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_SETTING_RED_DOT_DID_SHOW_ID_INT, 0)).intValue();
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zB = ke0.a.g().b(262157, 266261);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zB2 = ke0.a.g().b(262164, 266268);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zB3 = ke0.a.g().b(262158, 266264);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zC = ke0.a.g().c(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, 266242);
            boolean z17 = (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) == 1 ? ((Boolean) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_MORE_TAB_DOT_SHOW_BOOLEAN, Boolean.FALSE)).booleanValue() : false) && ((nt0.n8.b().q().q(40, 0) & 131072) == 0);
            com.tencent.mm.plugin.newtips.model.d dVarX0 = jc3.i.aa().x0(1);
            boolean z18 = dVarX0 != null && dVarX0.field_isExit && jc3.i.da().e(1);
            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
            boolean z19 = sharedPreferences.getInt("RedDotSettingTab", 0) == 1;
            boolean z26 = zE || z16 || zB || zB2 || zB3 || zC || z17;
            if (!z26 && dVarX0 != null && !dVarX0.field_isExit) {
                this.f185383x0 = new NewTipsXmlListener(normalIconNewTipPreference);
                jc3.i.ga().f143553e = this.f185383x0;
            }
            if (normalIconNewTipPreference.j(z26 || z18 || z19)) {
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (zE) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.g0(8);
            normalIconNewTipPreference.U = "";
            normalIconNewTipPreference.V = -1;
            if (z19) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (z16) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (zB) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (zB2) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (zB3) {
                s0(normalIconNewTipPreference);
                return;
            }
            if (zC) {
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "show voiceprint dot", null);
                s0(normalIconNewTipPreference);
                return;
            }
            normalIconNewTipPreference.i0(8);
            if (z18) {
                s0(normalIconNewTipPreference);
                return;
            }
            com.tencent.mm.plugin.setting.ui.setting.g gVar = com.tencent.mm.plugin.setting.ui.setting.g.f151584a;
            if (this.U == null) {
                this.U = new com.tencent.mm.plugin.setting.ui.setting.e(this.f185377s, "more_setting");
            }
            if (gVar.c(this.U)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "Show roam task error status.", null);
            }
        }
    }

    @Override // s44.l0
    public void E5(boolean z16) {
        if (this.f185386z == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "changeStatusBgVisibility: failed, %s", Boolean.valueOf(z16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "changeStatusBgVisibility: %s", Boolean.valueOf(z16));
        if (!z16 || this.M) {
            View view = this.f185386z;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MoreTabUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f185386z;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/MoreTabUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/MoreTabUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.p7
    public void F() {
    }

    public final void F0() {
        if (this.G != null) {
            if (this.C) {
                if (!((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ba(tf1.a.a())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "handleTabSwitchInForStatus wiht no status", null);
                    k0(s44.r1.f());
                    if (this.f185379u != null) {
                        this.A.a();
                    }
                }
            }
            s44.i0 i0VarN0 = n0();
            if (i0VarN0 != null) {
                i0VarN0.o2(tf1.a.a());
            }
        }
    }

    public final void G0() throws NumberFormatException {
        String str;
        NormalIconNewTipPreference normalIconNewTipPreference;
        int i16;
        boolean z16;
        boolean z17;
        boolean z18;
        NormalIconNewTipPreference normalIconNewTipPreference2;
        boolean z19;
        MoreTabUI moreTabUI;
        Integer num = (Integer) nt0.n8.b().q().l(204820, null);
        int i17 = yy0.t1.f440489a;
        int iIntValue = num == null ? 0 : num.intValue();
        Integer num2 = (Integer) nt0.n8.b().q().l(204817, null);
        int iIntValue2 = iIntValue + (num2 == null ? 0 : num2.intValue());
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zE = ke0.a.g().e(262156, 266248);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB = ke0.a.g().b(262156, 266248);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zD = ke0.a.g().d(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_WALLET_MORE_TAB_STRING_SYNC, com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC);
        String str2 = (String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_MORE_TAB_REDDOT_WORDING_STRING_SYNC, "");
        NormalIconNewTipPreference normalIconNewTipPreference3 = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_mm_wallet");
        if (normalIconNewTipPreference3 == null) {
            return;
        }
        rg0.j1.i();
        int iIntValue3 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        rg0.j1.i();
        int iIntValue4 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "currentWalletRegion: %s", Integer.valueOf(iIntValue3));
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (!yy0.t1.b(strDa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "get wechat user wallet entry : %s", strDa);
            normalIconNewTipPreference3.S(strDa);
        } else if (iIntValue3 == 0 || iIntValue3 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", " cn wallet open new name \uff1a%s", Boolean.TRUE);
            normalIconNewTipPreference3.S(getString(R.string.isw));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", " oversea wallet open new name \uff1a%s", Boolean.TRUE);
            normalIconNewTipPreference3.S(getString(R.string.isw));
        }
        if (iIntValue3 != 0 && iIntValue3 != 1) {
            rg0.j1.i();
            int iIntValue5 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (iIntValue3 != iIntValue4) {
                zE = false;
                zB = false;
            } else if (iIntValue5 == 1) {
                zE = true;
                zB = false;
            } else {
                if (iIntValue5 == 2) {
                    zB = true;
                    zE = false;
                }
                zE = false;
                zB = false;
            }
        }
        normalIconNewTipPreference3.r0(this.f185377s);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(normalIconNewTipPreference3);
        normalIconNewTipPreference3.m0();
        String str3 = (String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_LQT_WALLET_RED_DOT_WORDING_STRING, "");
        int iIntValue6 = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_LQT_WALLET_RED_DOT_INT, -1)).intValue();
        if (zE || zB) {
            long j16 = -1;
            long jLongValue = ((Long) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_PUSH_DATE_LONG_SYNC, -1L)).longValue();
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("PayWalletRedDotExpire");
            if (strD != null) {
                try {
                    j16 = Long.parseLong(strD);
                } catch (NumberFormatException unused) {
                }
            }
            boolean z26 = zE;
            long j17 = j16;
            str = str2;
            normalIconNewTipPreference = normalIconNewTipPreference3;
            long jCurrentTimeMillis = System.currentTimeMillis();
            i16 = iIntValue2;
            z16 = zB;
            z17 = zD;
            double d16 = (jCurrentTimeMillis - jLongValue) / 8.64E7d;
            z18 = z26;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "pushTick: %s, expireTime: %s, expireTick: %s, currentTick: %s, passDay: %s", Long.valueOf(jLongValue), Long.valueOf(j17), Long.valueOf(86400000 * j17), Long.valueOf(jCurrentTimeMillis), Double.valueOf(d16));
            if (jLongValue > 0 && j17 > 0 && d16 >= j17) {
                ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                ke0.a.g().r(262156, false);
                z16 = false;
                z18 = false;
            }
        } else {
            i16 = iIntValue2;
            z18 = zE;
            z16 = zB;
            z17 = zD;
            str = str2;
            normalIconNewTipPreference = normalIconNewTipPreference3;
        }
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_MY_ENTRY_REDDOT_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue();
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WALLET_MY_ENTRY_REDDOT_EXPIRETIME_LONG_SYNC;
        long jLongValue2 = ((Long) r2VarD2.m(y2Var2, 0L)).longValue();
        if (zBooleanValue && jLongValue2 > 0 && System.currentTimeMillis() > jLongValue2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "walletMyEntryRedDot expire, ignore redDot", null);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var, bool);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var2, 0L);
            zBooleanValue = false;
        }
        boolean z27 = z16 | zBooleanValue;
        rg0.j1.i();
        String str4 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_WORDING_STRING_SYNC, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "after check, isShowNew: %s, isShowDot: %s, walletEntryWording: %s", Boolean.valueOf(z18), Boolean.valueOf(z27), str4);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var4 = com.tencent.mm.storage.y2.USERINFO_NEW_BANDAGE_WATCHER_PAY_ENTRANCE_STRING_SYNC;
        boolean zD2 = aVarG.d(y2Var3, y2Var4);
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var5 = com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_REDDOT_EXPIRETIME_LONG_SYNC;
        long jLongValue3 = ((Long) r2VarD3.m(y2Var5, 0L)).longValue();
        if (zD2 && jLongValue3 > 0 && System.currentTimeMillis() > jLongValue3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "walletMyEntryRedDot expire, ignore redDot", null);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(y2Var3, y2Var4);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var5, 0L);
            zD2 = false;
        }
        boolean z28 = (z27 ? 1 : 0) | zD2;
        rg0.j1.i();
        String str5 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_WORDING_STRING_SYNC, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "after check, isShowNew: %s, isShowDot: %s, walletEntryWording: %s", Boolean.valueOf(z18), Boolean.valueOf(z28), str5);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14872, 6, Integer.valueOf(z28 ? 1 : 0), "", "", 1);
        if (z17 || z18 || i16 > 0 || z28 || iIntValue6 == 1) {
            normalIconNewTipPreference2 = normalIconNewTipPreference;
            z19 = true;
        } else {
            normalIconNewTipPreference2 = normalIconNewTipPreference;
            z19 = false;
        }
        if (normalIconNewTipPreference2.j(z19)) {
            return;
        }
        if (zD2) {
            moreTabUI = this;
            if (!moreTabUI.L) {
                g0Var.c(25075, 1, 0);
                moreTabUI.L = true;
            }
        } else {
            moreTabUI = this;
        }
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE;
        com.tencent.mm.plugin.newtips.model.q qVar2 = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
        if (z17) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                normalIconNewTipPreference2.j0("", -1, normalIconNewTipPreference2.f186156p1);
                normalIconNewTipPreference2.h0(8);
                normalIconNewTipPreference2.i0(0);
                normalIconNewTipPreference2.p(qVar2, true);
            } else {
                normalIconNewTipPreference2.h0(0);
                normalIconNewTipPreference2.j0(str, -1, -7566196);
                normalIconNewTipPreference2.k0(true);
                normalIconNewTipPreference2.i0(8);
                normalIconNewTipPreference2.p(qVar, true);
            }
        } else if (z18) {
            normalIconNewTipPreference2.g0(0);
            normalIconNewTipPreference2.U = moreTabUI.getString(R.string.wv);
            normalIconNewTipPreference2.V = R.drawable.asx;
            normalIconNewTipPreference2.i0(8);
            normalIconNewTipPreference2.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NEW, true);
        } else {
            com.tencent.mm.plugin.newtips.model.q qVar3 = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_COUNTER;
            int i18 = i16;
            if (i18 > 99) {
                normalIconNewTipPreference2.g0(0);
                String string = moreTabUI.getString(R.string.jo3);
                int iB = com.tencent.mm.ui.tools.tb.b(getContext(), i18);
                normalIconNewTipPreference2.U = string;
                normalIconNewTipPreference2.V = iB;
                normalIconNewTipPreference2.i0(8);
                normalIconNewTipPreference2.p(qVar3, true);
            } else if (i18 > 0) {
                normalIconNewTipPreference2.g0(0);
                int iB2 = com.tencent.mm.ui.tools.tb.b(getContext(), i18);
                normalIconNewTipPreference2.U = i18 + "";
                normalIconNewTipPreference2.V = iB2;
                normalIconNewTipPreference2.i0(8);
                normalIconNewTipPreference2.p(qVar3, true);
            } else if (z28) {
                normalIconNewTipPreference2.U = "";
                normalIconNewTipPreference2.V = -1;
                normalIconNewTipPreference2.g0(8);
                normalIconNewTipPreference2.i0(0);
                normalIconNewTipPreference2.p(qVar2, true);
            } else if (iIntValue6 == 1) {
                normalIconNewTipPreference2.U = "";
                normalIconNewTipPreference2.V = -1;
                normalIconNewTipPreference2.g0(8);
                normalIconNewTipPreference2.h0(0);
                normalIconNewTipPreference2.k0(true);
                if (!yy0.t1.b(str3)) {
                    normalIconNewTipPreference2.j0(str3, -1, Color.parseColor("#888888"));
                }
                normalIconNewTipPreference2.d0(8);
                normalIconNewTipPreference2.p(qVar, true);
            } else {
                normalIconNewTipPreference2.U = "";
                normalIconNewTipPreference2.V = -1;
                normalIconNewTipPreference2.g0(8);
                normalIconNewTipPreference2.i0(8);
                normalIconNewTipPreference2.h0(8);
                normalIconNewTipPreference2.j0("", -1, normalIconNewTipPreference2.f186156p1);
                normalIconNewTipPreference2.m0();
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            str4 = str5;
        }
        if (yy0.t1.b(str4) || !z28) {
            normalIconNewTipPreference2.P("");
        } else {
            normalIconNewTipPreference2.P(str4);
        }
    }

    @Override // s44.l0
    public void G2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "statusUIHasStatus", null);
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null && pullDownListView.f198739J && this.P) {
            boolean z16 = this.M;
            StoryStatusMachine storyStatusMachine = this.A;
            if (z16) {
                storyStatusMachine.b(2);
            } else {
                storyStatusMachine.b(3);
            }
        }
    }

    @Override // com.tencent.mm.ui.p7
    public void H() {
    }

    public final void H0() {
        boolean z16 = nt0.w1.H() && com.tencent.mm.plugin.wallet_core.utils.y0.f170970a.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "wallet status: is open" + z16, null);
        if (!z16) {
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_open_pay_entry_default_logic, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "clicfg_android_open_pay_entry_default_logic is false", null);
            } else if (nt0.b2.X()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "wechat user, ignore", null);
            } else {
                int iIntValue = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
                if (iIntValue > 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "walletRegion is " + iIntValue + ", not chain mainland wallet, ignore", null);
                } else {
                    ql3.f.INSTANCE.kvStat(34167, "3");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "chain mainland wallet weixin user, need open wallet entry", null);
                    z16 = true;
                }
            }
            z16 = false;
        }
        boolean zQ = ((com.tencent.mm.ui.base.preference.h0) this.f185377s).q("settings_mm_wallet");
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_wallet", !z16);
        if (!zQ && z16) {
            ((hc0.i) ((jc0.i) bv4.n0.c(jc0.i.class))).aa(new um4.a(true, true, 300L, null, 0, "settings_mm_wallet", (MMFragmentActivity) thisActivity(), false, 0, R.id.l2w));
        }
        this.f186174d.notifyDataSetChanged();
        int i16 = sf1.i.f355232e;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == -1) {
            return;
        }
        boolean z18 = (i16 & 32768) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "wallet status entrance idkey[isOpen:%s, isOpenCurScene:%s]", Boolean.valueOf(z16), Boolean.valueOf(z18));
        if (z16 != z18) {
            if (z16) {
                ql3.f.INSTANCE.idkeyStat(1056L, 1L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(1056L, 0L, 1L, false);
            }
        }
    }

    @Override // com.tencent.mm.ui.p7
    public void K() {
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public int P() {
        return R.xml.b5;
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0796  */
    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean S(com.tencent.mm.ui.base.preference.r r29, com.tencent.mm.ui.base.preference.Preference r30, com.tencent.mm.ui.base.preference.n0 r31) throws org.json.JSONException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MoreTabUI.S(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference, com.tencent.mm.ui.base.preference.n0):boolean");
    }

    @Override // s44.l0
    public void S5() {
        if (!isAdded()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MoreTabUI", "addStatusBackPreview fail,not added", null);
            this.f185375q1 = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "addStatusBackPreview: hoverOffset=%s", Integer.valueOf(this.S));
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).N3();
        PullDownListView pullDownListView = this.f185379u;
        int i16 = this.S;
        int i17 = s44.e.a(getActivity())[1];
        pullDownListView.f198742f = true;
        pullDownListView.A = i16;
        pullDownListView.f198743g = false;
        pullDownListView.B = i17;
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).B3(getChildFragmentManager(), this.f185381w, tf1.a.a(), "SCENE_MORE_TAB", false);
        this.f185379u.setSupportOverscroll(true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment
    public boolean T(com.tencent.mm.ui.base.preference.r rVar, Preference preference, View view) {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MoreTabUI", "account has not already!", null);
            return true;
        }
        try {
            if (com.tencent.mm.sdk.platformtools.v9.f182560b || com.tencent.mm.sdk.platformtools.v9.f182561c || vs4.c.a()) {
                String str = preference.f186190q;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (str.equals("settings_emoji_store")) {
                    u0(true);
                    return true;
                }
                String str3 = preference.f186190q;
                if (str3 != null) {
                    str2 = str3;
                }
                if (str2.equals("more_setting")) {
                    u0(false);
                    return true;
                }
            } else {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        } catch (ActivityNotFoundException unused) {
        }
        return false;
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void U(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onTabCreate:  %s", Integer.valueOf(hashCode()));
        Configuration configuration = getResources().getConfiguration();
        this.M = !s44.e.c(getContext());
        int i16 = configuration.screenLayout;
        this.R = ((i16 & 3) == 0 || (i16 & 16) == 0) ? false : true;
        this.f185377s = this.f186174d;
        this.f185378t = getContentView();
        eo.a.c(getContext());
        this.f185376r1.getClass();
        ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
        fy0.f fVar = v14.j0.f377860a;
        Activity context = getContext();
        this.f185380v = context != null ? new StoryMuteView(context) : null;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(is4.a.f(getContext(), R.dimen.a8e), is4.a.f(getContext(), R.dimen.a8e));
        layoutParams.gravity = 83;
        ((ViewGroup) getContext().findViewById(R.id.kod).getParent()).addView(this.f185380v, 0, layoutParams);
        this.f185379u.f198765z = this.mPullDownCallback;
        if (t3.f196665a.a(thisActivity())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("bottom_empty_place_holder", false);
            PullDownListView pullDownListView = this.f185379u;
            pullDownListView.setPadding(pullDownListView.getPaddingLeft(), this.f185379u.getPaddingTop(), this.f185379u.getPaddingRight(), 0);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("bottom_empty_place_holder", true);
            PullDownListView pullDownListView2 = this.f185379u;
            pullDownListView2.setPadding(pullDownListView2.getPaddingLeft(), this.f185379u.getPaddingTop(), this.f185379u.getPaddingRight(), this.f185382x.getHeight());
        }
        if (this.f185381w != null) {
            d0();
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void V() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onTabDestroy:  %s", Integer.valueOf(hashCode()));
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            absStoryGallery.e();
        }
        AccountInfoPreference accountInfoPreference = this.G;
        if (accountInfoPreference != null && accountInfoPreference.f180620p1) {
            ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
            fy0.f fVar = v14.j0.f377860a;
            ImageView anchor = accountInfoPreference.Z;
            kotlin.jvm.internal.o.g(anchor, "anchor");
            HashMap map = v14.j0.f377861b;
            if (map.containsKey(anchor)) {
                map.remove(anchor);
            }
        }
        this.f185376r1.getClass();
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void W() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).C3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onTabPause: skip %s", Integer.valueOf(hashCode()));
            return;
        }
        hashCode();
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a.g().m(this.T);
        nt0.n8.b().q().e(this);
        com.tencent.mm.plugin.setting.ui.setting.g gVar = com.tencent.mm.plugin.setting.ui.setting.g.f151584a;
        if (this.U == null) {
            this.U = new com.tencent.mm.plugin.setting.ui.setting.e(this.f185377s, "more_setting");
        }
        gVar.d(this.U);
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            absStoryGallery.h();
        }
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null) {
            boolean z16 = pullDownListView.f198739J;
            if (!z16 && !this.B) {
                pullDownListView.postDelayed(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.20
                    public AnonymousClass20() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MoreTabUI.this.f185379u.n();
                    }
                }, 200L);
            } else if (z16 && pullDownListView.getTranslationY() != 0.0f) {
                this.f185379u.setTranslationY(0.0f);
            }
        }
        AccountInfoPreference accountInfoPreference = this.G;
        if (accountInfoPreference != null) {
            accountInfoPreference.V();
        }
        f0(false);
        NewTipsXmlListener newTipsXmlListener = this.f185383x0;
        if (newTipsXmlListener != null) {
            newTipsXmlListener.f185413a = null;
            this.f185383x0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01aa  */
    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X() throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MoreTabUI.X():void");
    }

    @Override // q14.h
    public void X1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat storyUINoStory", null);
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            pullDownListView.n();
        }
        this.A.b(2);
        AccountInfoPreference accountInfoPreference = this.G;
        if (accountInfoPreference != null) {
            accountInfoPreference.V();
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void Y() {
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            absStoryGallery.l();
        }
    }

    @Override // q14.h
    public void Y0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat storyUIBackPressed", null);
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            pullDownListView.n();
        }
        r0(0);
        t0(this.B);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference
    public void Z() {
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            absStoryGallery.m();
        }
    }

    public final void d0() {
        if (this.E) {
            return;
        }
        this.E = true;
        if (this.D) {
            View view = new View(getContext());
            this.f185386z = view;
            view.setId(R.id.s1d);
            this.f185381w.addView(this.f185386z, 0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f185386z.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.topMargin = nk.b(getContext()).x;
            this.f185386z.setBackgroundColor(getResources().getColor(R.color.a));
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).f277670r = this;
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class);
            String strA = tf1.a.a();
            eVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j(eVar.f277659d, "addDBNotifyListener: " + strA, null);
            if (strA != null) {
                new t54.s(strA, eVar);
            }
        } else {
            ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
            fy0.f fVar = v14.j0.f377860a;
            Activity context3 = getContext();
            q14.k kVar = q14.k.SelfTabGallery;
            kotlin.jvm.internal.o.g(context3, "context");
            StoryGalleryView storyGalleryView = new StoryGalleryView(context3, kVar, 0, false, null, 28, null);
            this.storyGallery = storyGalleryView;
            storyGalleryView.w();
            this.K = -(nk.b(getContext()).y / 10);
            this.f185371J = this.N ? is4.a.f(getContext(), R.dimen.a8g) : is4.a.f(getContext(), R.dimen.a8f);
            this.I = -is4.a.b(getContext(), 330);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, nk.b(getContext()).y);
            layoutParams2.topMargin = this.K;
            layoutParams2.bottomMargin = -nk.c(getContext());
            this.f185381w.addView(this.storyGallery, 0, layoutParams2);
            PullDownListView pullDownListView = this.f185379u;
            AbsStoryGallery absStoryGallery = this.storyGallery;
            int i16 = this.f185371J;
            int i17 = this.K;
            pullDownListView.G = absStoryGallery;
            pullDownListView.Q = i16;
            pullDownListView.P = i17;
            pullDownListView.f198748n = 0;
            pullDownListView.f198747m = 0;
            pullDownListView.setNavigationBarHeight(nk.c(getActivity()));
            this.f185379u.setTranslationListener(null);
            this.storyGallery.setDataSeed(nt0.w1.s());
            this.storyGallery.a(this.f185379u);
            this.storyGallery.setStoryBrowseUIListener(this);
        }
        this.A.a();
        if (this.D) {
            if (!this.C) {
                o1();
            } else {
                S5();
                G2();
            }
        }
    }

    public final void e0(int i16) {
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f185386z.getLayoutParams();
            int i17 = layoutParams.topMargin;
            this.f185386z.getWidth();
            this.f185386z.getHeight();
            if (layoutParams.topMargin != i16) {
                layoutParams.topMargin = i16;
                this.f185386z.setLayoutParams(layoutParams);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MoreTabUI", th6, "adjustStatusBgPosition", new Object[0]);
        }
    }

    public final void f0(boolean z16) {
        if (getActivity() != null) {
            if (this.H == null) {
                View viewFindViewById = findViewById(R.id.ei);
                if (viewFindViewById != null) {
                    this.H = viewFindViewById.findViewById(R.id.ef);
                }
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(this.H != null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "checkActionBarClick: findActionBar %s", objArr);
            }
            View view = this.H;
            if (view != null) {
                if (!z16 || this.D) {
                    view.setOnClickListener(null);
                } else {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.MoreTabUI.21
                        public AnonymousClass21() {
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(view2);
                            Object[] array = arrayList.toArray();
                            arrayList.clear();
                            ie0.a.b("com/tencent/mm/ui/MoreTabUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onClick: mActionBarRoot", null);
                            MoreTabUI moreTabUI = MoreTabUI.this;
                            if (moreTabUI.M) {
                                tw4.u7.makeText(moreTabUI.getContext(), moreTabUI.getResources().getString(R.string.jn0), 0).show();
                            } else {
                                PullDownListView pullDownListView = moreTabUI.f185379u;
                                if (pullDownListView != null && pullDownListView.f198739J && moreTabUI.D) {
                                    pullDownListView.o();
                                }
                            }
                            ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    });
                }
            }
        }
    }

    @Override // s44.s0
    public void f3(String str) {
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) throws NumberFormatException {
        int i17 = yy0.t1.f440489a;
        int iIntValue = 0;
        if (obj != null) {
            if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            } else if (obj instanceof Long) {
                iIntValue = ((Long) obj).intValue();
            }
        }
        if (y0Var != nt0.n8.b().q() || iIntValue <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MoreTabUI", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iIntValue), y0Var);
            return;
        }
        if (204817 == iIntValue || 204820 == iIntValue) {
            G0();
        } else if (40 == iIntValue) {
            H0();
        } else if ("208899".equals(Integer.valueOf(i16))) {
            z0();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreferenceFragment, com.tencent.mm.ui.MMFragment
    public View getLayoutView() {
        return kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(getContext()), R.layout.dvi, null, false);
    }

    public final void h0() {
        if (this.N || !rg0.j1.a()) {
            return;
        }
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_STORY_PULL_DOWN_COUNT_INT, 0);
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_STORY_CAPTURE_FIRST_BOOLEAN_SYNC, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "checkSmallHead: %s", Integer.valueOf(iR));
        boolean z16 = this.B;
        if (z16) {
            return;
        }
        if (zO || iR >= 1) {
            this.N = true;
            AccountInfoPreference accountInfoPreference = this.G;
            if (accountInfoPreference != null) {
                accountInfoPreference.W(z16, true, this.C);
            }
            this.f185371J = this.N ? is4.a.f(getContext(), R.dimen.a8g) : is4.a.f(getContext(), R.dimen.a8f);
        }
    }

    public final void j0() {
        if (getActivity() == null) {
            return;
        }
        boolean zF = s44.r1.f();
        if (!zF && getBounceView() != null) {
            getBounceView().setBounceEnabled(false);
        }
        if (zF == this.D) {
            return;
        }
        k0(zF);
    }

    public final void k0(boolean z16) {
        this.D = z16;
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            this.f185381w.removeView(absStoryGallery);
            this.storyGallery.e();
            PullDownListView pullDownListView = this.f185379u;
            pullDownListView.G = null;
            pullDownListView.Q = 0;
            pullDownListView.P = 0;
            pullDownListView.f198748n = 0;
            pullDownListView.f198747m = 0;
            this.storyGallery = null;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).f277670r = null;
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.e) zVar.a((AppCompatActivity) context2).a(j64.e.class)).N3();
        View view = this.f185386z;
        if (view != null) {
            this.f185381w.removeView(view);
        }
        this.E = false;
        d0();
        h0();
        if (this.G != null) {
            w0();
        }
    }

    public final AccountInfoPreference l0() {
        if (this.G == null) {
            this.G = (AccountInfoPreference) this.f186174d.h("more_tab_setting_personal_info");
        }
        return this.G;
    }

    @Override // com.tencent.mm.ui.p7
    public void m() {
        this.P = true;
        j0();
        if (getContext() != null) {
            Configuration configuration = getResources().getConfiguration();
            this.M = !s44.e.c(getContext());
            int i16 = configuration.screenLayout;
            this.R = ((i16 & 3) == 0 || (i16 & 16) == 0) ? false : true;
        }
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null) {
            pullDownListView.getClass();
            kk.c("MicroMsg.PullDownListView", "onResume", new Object[0]);
            pullDownListView.f198756s = true;
            PullDownListView pullDownListView2 = this.f185379u;
            if (!pullDownListView2.f198739J || pullDownListView2.getTranslationY() == 0.0f) {
                PullDownListView pullDownListView3 = this.f185379u;
                if (!pullDownListView3.f198739J) {
                    pullDownListView3.n();
                }
            } else {
                this.f185379u.setTranslationY(0.0f);
            }
        }
        AbsStoryGallery absStoryGallery = this.storyGallery;
        if (absStoryGallery != null) {
            absStoryGallery.b();
        }
        if (this.f185374p1) {
            try {
                e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 9, e64.p0.class);
                if (p0Var != null) {
                    p0Var.f219286d = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).sa();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MoreTabUI", th6, "[handleTabSwitchOutForStatus]err", new Object[0]);
            }
            F0();
        }
        this.f185374p1 = false;
        ((b10.c0) bv4.n0.c(b10.c0.class)).getClass();
        f0(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d24.d dVar = d24.d.f207627a;
        StoryProfileTabExposeStruct storyProfileTabExposeStruct = d24.d.f207640n;
        storyProfileTabExposeStruct.f58021i = jCurrentTimeMillis;
        storyProfileTabExposeStruct.f58016d = System.currentTimeMillis();
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().setSoftInputMode(34);
        }
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Updater.PluginUpdater", "clickBottomTabRedDot", null);
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("RedDotBottomTab", 0).apply();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("MyTab");
        B0();
        A0();
    }

    public s44.i0 n0() {
        return l0().T;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    public final void o0() {
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Ba("", "moreTabClear");
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_type", 13);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.u(getContext(), intent, 13, 2);
    }

    @Override // s44.l0
    public void o1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "status statusUINoStatus", null);
        this.f185379u.setSupportOverscroll(false);
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            pullDownListView.n();
        }
        this.A.b(2);
        AccountInfoPreference accountInfoPreference = this.G;
        if (accountInfoPreference != null) {
            accountInfoPreference.V();
        }
    }

    @Override // s44.s0
    public void o2(String str) {
        if (this.C || !str.equals(tf1.a.a())) {
            return;
        }
        if (((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ba(tf1.a.a()) && this.D) {
            this.S = -1;
            S5();
            this.A.b(3);
            if (this.G != null) {
                w0();
            }
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.base.preference.MMPreferenceFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onActivityCreated", null);
        super.onActivityCreated(bundle);
        com.tencent.mm.ui.base.preference.h0 h0Var = this.f186174d;
        this.f185377s = h0Var;
        h0Var.m("more_setting", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_emoji_store", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_wallet", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_cardpackage", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_favorite", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_my_album", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_my_finder_album", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_my_finder_and_biz", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_order_center_album", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_my_address", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("more_tab_setting_personal_info", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("more_uishow", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_privacy_agreements", true);
        this.f185382x = getView().getRootView().findViewById(R.id.huj);
        this.f185381w = (RelativeLayout) findViewById(R.id.l2w);
        this.f185384y = (FrostedContentView) findViewById(R.id.jlt);
        PullDownListView pullDownListView = (PullDownListView) this.f186175e;
        this.f185379u = pullDownListView;
        pullDownListView.setTabView(this.f185382x);
        if (t3.f196665a.a(thisActivity())) {
            this.f185379u.setOnTabViewTranslationListener(new n55.m() { // from class: com.tencent.mm.ui.MoreTabUI.6

                /* renamed from: a */
                public int f185410a = 0;

                public AnonymousClass6() {
                }

                @Override // n55.m
                public void a(float f16) {
                    int i16 = this.f185410a;
                    MoreTabUI moreTabUI = MoreTabUI.this;
                    if (i16 == 0) {
                        this.f185410a = moreTabUI.f185382x.getHeight();
                    }
                    int i17 = this.f185410a - ((int) (f16 + 0.5f));
                    if (i17 > 0) {
                        moreTabUI.f185384y.a(true, i17);
                    } else {
                        moreTabUI.f185384y.a(false, 0);
                    }
                }
            });
        }
        this.f185379u.setBackground(lk.d(getContext(), R.attr.hf));
        this.f185379u.setOnScrollListener(new AbsListView.OnScrollListener(this) { // from class: com.tencent.mm.ui.MoreTabUI.7
            public AnonymousClass7(MoreTabUI this) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(absListView);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(i18));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i16) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(absListView);
                arrayList.add(Integer.valueOf(i16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = configuration.orientation;
        s44.e.c(getContext());
        boolean z16 = this.D;
        StoryStatusMachine storyStatusMachine = this.A;
        if (z16) {
            boolean z17 = !s44.e.c(getContext());
            this.M = z17;
            if (z17) {
                PullDownListView pullDownListView = this.f185379u;
                if (pullDownListView != null) {
                    if (!pullDownListView.f198739J) {
                        pullDownListView.getClass();
                        kk.c("MicroMsg.PullDownListView", "switchNormalStatusImme", new Object[0]);
                        if (!pullDownListView.f198739J) {
                            if (pullDownListView.f198742f) {
                                pullDownListView.l((int) (pullDownListView.A * (1.0f - pullDownListView.f198745i)), 0, false);
                            } else {
                                pullDownListView.l(pullDownListView.c() - 1, 0, false);
                            }
                        }
                        k0(s44.r1.f());
                    }
                    storyStatusMachine.b(2);
                }
            } else {
                k0(s44.r1.f());
                if (this.f185379u != null) {
                    storyStatusMachine.a();
                }
            }
            View view = this.f185386z;
            if (view != null) {
                if (this.M) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/MoreTabUI", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/MoreTabUI", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/MoreTabUI", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            F0();
            return;
        }
        int i17 = configuration.orientation;
        if (i17 == 1) {
            this.M = false;
            if (this.f185379u != null) {
                storyStatusMachine.a();
            }
        } else if (i17 == 2) {
            this.M = true;
            PullDownListView pullDownListView2 = this.f185379u;
            if (pullDownListView2 != null) {
                if (!pullDownListView2.f198739J) {
                    pullDownListView2.n();
                }
                storyStatusMachine.b(2);
            }
        }
        int i18 = configuration.screenLayout;
        boolean z18 = ((i18 & 3) == 0 || (i18 & 16) == 0) ? false : true;
        if (z18 != this.R) {
            this.R = z18;
            AbsStoryGallery absStoryGallery = this.storyGallery;
            if (absStoryGallery == null || this.f185381w == null || this.f185379u == null) {
                return;
            }
            absStoryGallery.e();
            this.f185381w.removeView(this.storyGallery);
            d0();
            this.storyGallery.k();
            PullDownListView pullDownListView3 = this.f185379u;
            boolean z19 = pullDownListView3.f198739J;
            if (!z19) {
                pullDownListView3.postDelayed(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.22
                    public AnonymousClass22() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MoreTabUI.this.f185379u.n();
                    }
                }, 200L);
            } else {
                if (!z19 || pullDownListView3.getTranslationY() == 0.0f) {
                    return;
                }
                this.f185379u.setTranslationY(0.0f);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onCreate:  %s", Integer.valueOf(hashCode()));
        if (!rg0.j1.a() || rg0.m.s()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MoreTabUI", "Create MoreTabUI when accready:%b ishold:%b", Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()));
            return;
        }
        this.D = s44.r1.f();
        h0();
        f0(false);
        try {
            Activity context = getContext();
            if (context == null) {
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(getActivity() != null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MoreTabUI", "context is null : getActivity valid =%s", objArr);
            } else {
                ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(context, new qo3.e(e64.p0.class, 9, true));
                e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 9, e64.p0.class);
                if (p0Var != null) {
                    p0Var.f219286d = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).sa();
                }
                Object[] objArr2 = new Object[1];
                objArr2[0] = Boolean.valueOf(p0Var != null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "initStatusReportData : data valid = %s", objArr2);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MoreTabUI", th6, "[initStatusReportData]err", new Object[0]);
        }
        if (getBounceView() != null) {
            getBounceView().setStart2EndBgColor(getResources().getColor(R.color.c));
        }
        this.Z.alive();
        this.f185373p0.alive();
        if (((sx.j) ((ox.d2) bv4.n0.c(ox.d2.class))).aa()) {
            ox.d2 d2Var = (ox.d2) bv4.n0.c(ox.d2.class);
            ox.c2 listener = this.W;
            ((sx.j) d2Var).getClass();
            kotlin.jvm.internal.o.g(listener, "listener");
            ConcurrentHashMap concurrentHashMap = sx.f.f359448e;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(1, new CopyOnWriteArraySet());
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(1);
            }
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.add(listener);
            }
        } else {
            d50.j jVar = (d50.j) bv4.n0.c(d50.j.class);
            d50.i listener2 = this.V;
            g63.q qVar = (g63.q) jVar;
            qVar.getClass();
            kotlin.jvm.internal.o.g(listener2, "listener");
            qVar.f236236m.add(listener2);
        }
        if (yy0.t1.b(rg0.j1.b().k())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MoreTabUI", "onCreate: status listener failed, username null", null);
        } else {
            ((q44.k) bv4.n0.c(q44.k.class)).aa(new di5.a() { // from class: com.tencent.mm.ui.MoreTabUI$$b
                @Override // di5.a
                public final Object invoke() {
                    int i16 = MoreTabUI.f185370s1;
                    MoreTabUI moreTabUI = this.f185388d;
                    moreTabUI.getClass();
                    new t54.a0(rg0.j1.b().k(), moreTabUI, "");
                    return null;
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onDestroy:  %s", Integer.valueOf(hashCode()));
        if (this.X != null) {
            pp2.w8 w8Var = (pp2.w8) bv4.n0.c(pp2.w8.class);
            androidx.lifecycle.k0 observer = this.X;
            ((dz0.x7) w8Var).getClass();
            kotlin.jvm.internal.o.g(observer, "observer");
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99868l.removeObserver(observer);
        }
        this.Z.dead();
        this.f185373p0.dead();
        if (((sx.j) ((ox.d2) bv4.n0.c(ox.d2.class))).aa()) {
            ox.d2 d2Var = (ox.d2) bv4.n0.c(ox.d2.class);
            ox.c2 listener = this.W;
            ((sx.j) d2Var).getClass();
            kotlin.jvm.internal.o.g(listener, "listener");
            ConcurrentHashMap concurrentHashMap = sx.f.f359448e;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(1);
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.remove(listener);
                if (copyOnWriteArraySet.isEmpty()) {
                    concurrentHashMap.remove(1, copyOnWriteArraySet);
                }
            }
        } else {
            d50.j jVar = (d50.j) bv4.n0.c(d50.j.class);
            d50.i listener2 = this.V;
            g63.q qVar = (g63.q) jVar;
            qVar.getClass();
            kotlin.jvm.internal.o.g(listener2, "listener");
            qVar.f236236m.remove(listener2);
        }
        ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).fa();
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.MMFragment
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        AbsStoryGallery absStoryGallery;
        return ((i16 != 4 || keyEvent.getAction() != 0 || (absStoryGallery = this.storyGallery) == null) ? false : absStoryGallery.c()) || super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onPause:  %s", Integer.valueOf(hashCode()));
        if (this.P) {
            d24.d.f207627a.d();
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildPreference, com.tencent.mm.ui.base.preference.MMPreferenceFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "onResume:  %s", Integer.valueOf(hashCode()));
        h0();
        if (this.P) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            d24.d dVar = d24.d.f207627a;
            d24.d.f207640n.f58021i = jCurrentTimeMillis;
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f185375q1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "retry addStatusBackPreview", null);
            this.f185375q1 = false;
            S5();
        }
    }

    public final void p0() {
        View view = this.f185378t;
        if (view != null) {
            view.post(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.12
                public AnonymousClass12() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i16 = MoreTabUI.f185370s1;
                    MoreTabUI.this.y0();
                }
            });
        }
    }

    public final void q0(View view) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, "wx_profile_finder_entrance");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 40, 25496);
        wh4 wh4VarMa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).ma(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(getContext()), 0);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "if_yesterday_play", Integer.valueOf(!((wh4VarMa == null || wh4VarMa.getString(1) == null) ? "" : wh4VarMa.getString(1)).isEmpty() ? 1 : 0));
    }

    public final void r0(int i16) {
        View viewFindViewById;
        if (getActivity() != null) {
            try {
                viewFindViewById = findViewById(R.id.ei);
            } catch (Throwable unused) {
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "setActionbarContainer is null!!", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/MoreTabUI", "setActionbarContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/MoreTabUI", "setActionbarContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "setActionbarContainer type:%s", Integer.valueOf(i16));
    }

    public final void s0(NormalIconNewTipPreference normalIconNewTipPreference) {
        normalIconNewTipPreference.i0(0);
        normalIconNewTipPreference.g0(8);
        normalIconNewTipPreference.U = "";
        normalIconNewTipPreference.V = -1;
        normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, true);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.p7
    public void t() {
        this.P = false;
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null) {
            pullDownListView.getClass();
            kk.c("MicroMsg.PullDownListView", "onPause", new Object[0]);
            pullDownListView.f198756s = false;
            PullDownListView pullDownListView2 = this.f185379u;
            if (!pullDownListView2.f198739J) {
                pullDownListView2.n();
            }
        }
        AbsStoryMuteView absStoryMuteView = this.f185380v;
        if (absStoryMuteView != null) {
            absStoryMuteView.setVisibility(8);
        }
        r0(0);
        new StoryVideoViewDetachEvent().e();
        f0(false);
        d24.d.f207627a.d();
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().setSoftInputMode(50);
        }
        this.f185374p1 = true;
        ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).fa();
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().q("setting");
    }

    public final void t0(boolean z16) {
        PullDownListView pullDownListView;
        if ((getContext() instanceof LauncherUI) && (pullDownListView = this.f185379u) != null && pullDownListView.f198739J) {
            ((LauncherUI) getContext()).getHomeUI().getClass();
        }
    }

    public final boolean u0(boolean z16) {
        com.tencent.mm.plugin.appbrand.profile.j jVar = com.tencent.mm.plugin.appbrand.profile.j.INSTANCE;
        com.tencent.mm.plugin.appbrand.profile.i iVar = com.tencent.mm.plugin.appbrand.profile.i.AppStart;
        ((HashMap) jVar.f82593d).put(iVar, Long.valueOf(SystemClock.elapsedRealtime()));
        com.tencent.mm.plugin.appbrand.profile.i iVar2 = com.tencent.mm.plugin.appbrand.profile.i.StartUp;
        ((HashMap) jVar.f82593d).put(iVar2, Long.valueOf(SystemClock.elapsedRealtime()));
        Intent intent = new Intent();
        intent.putExtra("preceding_scence", 2);
        intent.putExtra("isNativeView", z16);
        oq4.l.j(getContext(), "appbrand", ".functions.emojistore.LFEmojiStoreContainerActivity", intent, null);
        return true;
    }

    public final void v0() {
        if (eo.h.c(19)) {
            getWindow().clearFlags(201327616);
        } else {
            getWindow().clearFlags(1024);
        }
    }

    public final void w0() {
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("more_tab_setting_personal_info", false);
        this.G = (AccountInfoPreference) this.f186174d.h("more_tab_setting_personal_info");
        String strD = nt0.w1.d();
        if (yy0.t1.b(strD)) {
            String strS = nt0.w1.s();
            if (com.tencent.mm.storage.d3.y3(strS)) {
                this.G.M = null;
            } else {
                this.G.M = strS;
            }
        } else {
            this.G.M = strD;
        }
        this.G.L = nt0.w1.s();
        String strM = nt0.w1.m();
        if (yy0.t1.b(strM)) {
            strM = nt0.w1.c();
        }
        AccountInfoPreference accountInfoPreference = this.G;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = getContext();
        ((w90.e) xVar).getClass();
        accountInfoPreference.K = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strM);
        this.G.W(this.B, this.N, this.C);
        this.G.f180622r1 = new View.OnClickListener() { // from class: com.tencent.mm.ui.MoreTabUI.13
            public AnonymousClass13() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PullDownListView pullDownListView;
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                MoreTabUI moreTabUI = MoreTabUI.this;
                if (moreTabUI.D) {
                    ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                if (moreTabUI.storyGallery != null && moreTabUI.B && (pullDownListView = moreTabUI.f185379u) != null && pullDownListView.f198739J) {
                    moreTabUI.storyGallery.p();
                }
                if (moreTabUI.M) {
                    tw4.u7.makeText(moreTabUI.getContext(), moreTabUI.getResources().getString(R.string.jn0), 0).show();
                } else {
                    PullDownListView pullDownListView2 = moreTabUI.f185379u;
                    if (pullDownListView2 != null && moreTabUI.D) {
                        pullDownListView2.o();
                    }
                }
                ie0.a.h(this, "com/tencent/mm/ui/MoreTabUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        ((AccountInfoPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("more_tab_setting_personal_info")).getClass();
        if (this.f185386z == null || l0() == null) {
            return;
        }
        View view = l0().R;
        if (view != null && view.getMeasuredHeight() != 0) {
            this.f185386z.getWidth();
            this.f185386z.getHeight();
            e0(view.getMeasuredHeight());
        }
        AccountInfoPreference accountInfoPreferenceL0 = l0();
        View.OnLayoutChangeListener onLayoutChangeListener = this.f185385y0;
        accountInfoPreferenceL0.f180621q1 = onLayoutChangeListener;
        View view2 = accountInfoPreferenceL0.R;
        if (view2 == null || onLayoutChangeListener == null) {
            return;
        }
        view2.addOnLayoutChangeListener(onLayoutChangeListener);
    }

    public final void y0() {
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_cardpackage", true);
        gy.c cVarDa = ((ty.a) ((ox.g2) bv4.n0.c(ox.g2.class))).da();
        int i16 = cVarDa.f256998a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "[updateCardEntry] HIDE!", null);
            ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_cardpackage_new", true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "[updateCardEntry] SHOW!", null);
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_mm_cardpackage_new", false);
        NewCardPackageTipPreference newCardPackageTipPreference = (NewCardPackageTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_mm_cardpackage_new");
        int i17 = cVarDa.f257001d;
        if (newCardPackageTipPreference != null) {
            if (i16 == 2) {
                if (i17 == 1) {
                    newCardPackageTipPreference.R(R.string.g5);
                } else {
                    newCardPackageTipPreference.R(R.string.isr);
                }
                Drawable drawableI = is4.a.i(getContext(), R.raw.weixin_store_regular);
                gk.f(drawableI, Color.parseColor("#FF6146"));
                if (drawableI != null && !drawableI.equals(newCardPackageTipPreference.T)) {
                    newCardPackageTipPreference.T = drawableI;
                }
            } else {
                newCardPackageTipPreference.R(R.string.mcc);
            }
        }
        if (i16 != 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 1);
        } else if (i17 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 101);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 32);
        }
    }

    public final void z0() {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).De() == 2) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_emoji_store", true);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f185377s).m("settings_emoji_store", false);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zE = ke0.a.g().e(262147, 266244);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zE2 = ke0.a.g().e(262149, 266244);
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_emoji_store");
        if (iconPreference == null) {
            return;
        }
        iconPreference.S(getString(R.string.iqn));
        if (zE) {
            iconPreference.g0(0);
            iconPreference.U = getString(R.string.wv);
            iconPreference.V = R.drawable.asx;
        } else if (zE2) {
            iconPreference.g0(0);
            iconPreference.U = getString(R.string.v8);
            iconPreference.V = R.drawable.asx;
        } else {
            iconPreference.g0(8);
            iconPreference.U = "";
            iconPreference.V = -1;
        }
        if (zE2 || zE) {
            vu0.a.b().m((String) nt0.n8.b().q().l(229633, null), iconPreference.R, new xu0.h(this) { // from class: com.tencent.mm.ui.MoreTabUI.15

                /* renamed from: a */
                public final /* synthetic */ IconPreference f185395a;

                /* renamed from: com.tencent.mm.ui.MoreTabUI$15$1 */
                class AnonymousClass1 implements Runnable {

                    /* renamed from: d */
                    public final /* synthetic */ Bitmap f185396d;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                        iconPreference.Y(bitmap);
                        iconPreference.a0(0);
                    }
                }

                /* renamed from: com.tencent.mm.ui.MoreTabUI$15$2 */
                class AnonymousClass2 implements Runnable {
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        iconPreference.a0(8);
                    }
                }

                public AnonymousClass15(MoreTabUI this, IconPreference iconPreference2) {
                    iconPreference = iconPreference2;
                }

                @Override // xu0.h
                public void a(String str, View view, yu0.b bVar) {
                    Bitmap bitmap2;
                    if (bVar.f439712a != 0 || (bitmap2 = bVar.f439715d) == null) {
                        com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.15.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                iconPreference.a0(8);
                            }
                        });
                    } else {
                        com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.ui.MoreTabUI.15.1

                            /* renamed from: d */
                            public final /* synthetic */ Bitmap f185396d;

                            public AnonymousClass1(Bitmap bitmap22) {
                                bitmap = bitmap22;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                                iconPreference.Y(bitmap);
                                iconPreference.a0(0);
                            }
                        });
                    }
                }

                @Override // xu0.h
                public Bitmap b(String str, View view, yu0.b bVar) {
                    return null;
                }

                @Override // xu0.h
                public void c(String str, View view) {
                }
            });
        } else {
            iconPreference2.a0(8);
        }
        if (com.tencent.mm.storage.l4.f183600d.ya()) {
            NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_emoji_store");
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().i("140001001_1");
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(normalIconNewTipPreference);
        }
    }

    @Override // q14.h
    public void z2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MoreTabUI", "story_cat storyUIHasStory", null);
        PullDownListView pullDownListView = this.f185379u;
        if (pullDownListView != null && pullDownListView.f198739J && this.P) {
            boolean z16 = this.M;
            StoryStatusMachine storyStatusMachine = this.A;
            if (z16) {
                storyStatusMachine.b(2);
            } else {
                storyStatusMachine.b(0);
            }
        }
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185377s).h("settings_my_album");
        if (iconPreference != null) {
            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_STORY_NEED_DISPLAY_ALBUM_GUIDE_BOOLEAN_SYNC, true)) {
                this.Q = true;
                iconPreference.i0(0);
            } else {
                this.Q = false;
                iconPreference.i0(8);
            }
        }
    }
}
