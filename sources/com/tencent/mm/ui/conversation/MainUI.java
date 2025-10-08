package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupResetAccUinEvent;
import com.tencent.mm.autogen.events.MainUISetTopEvent;
import com.tencent.mm.autogen.events.RePullEmojiInfoDescEvent;
import com.tencent.mm.dynamicbackground.view.DynamicBackgroundGLSurfaceView;
import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.plugin.taskbar.ui.TaskBarContainer;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.FLock;
import com.tencent.mm.ui.AbstractTabChildActivity;
import com.tencent.mm.ui.FrostedContentView;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.LauncherUIBottomTabView;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.kd;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import tq4.lf;

/* loaded from: classes9.dex */
public class MainUI extends AbstractTabChildActivity.AbStractTabFragment implements m6 {
    public y34.a C;
    public o15.b D;
    public final at4.a E;
    public final at4.a F;
    public MainUIView G;
    public boolean H;
    public Runnable I;

    /* renamed from: J */
    public SharedPreferences f194431J;
    public j7 K;

    /* renamed from: n */
    public MMFragmentActivity f194432n;

    /* renamed from: o */
    public ConversationListView f194433o;

    /* renamed from: p */
    public com.tencent.mm.plugin.taskbar.ui.u f194434p;

    /* renamed from: q */
    public View f194435q;

    /* renamed from: r */
    public View f194436r;

    /* renamed from: s */
    public View f194437s;

    /* renamed from: t */
    public TextView f194438t;

    /* renamed from: u */
    public LinearLayout f194439u;

    /* renamed from: v */
    public r3 f194440v;

    /* renamed from: w */
    public final q f194441w = new q();

    /* renamed from: x */
    public final o5 f194442x = new o5();

    /* renamed from: y */
    public final q5 f194443y = new q5();

    /* renamed from: z */
    public final gb f194444z = new gb();
    public final na A = new na();
    public final int[] B = new int[2];

    public MainUI() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "create mainUI", null);
        this.D = new x6(this);
        this.E = new y6(this);
        this.F = new b7(this);
        this.G = null;
        this.H = false;
    }

    @Override // com.tencent.mm.ui.p7
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "turn to fg", null);
    }

    @Override // com.tencent.mm.ui.p7
    public void K() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "turn to bg", null);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void O(Bundle bundle) throws Resources.NotFoundException, SecurityException, ClassNotFoundException, IllegalArgumentException {
        zr2.a aVar;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabCreate, %d", Integer.valueOf(hashCode()));
        com.tencent.mm.ui.y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.f199232e0 = 4;
            y9Var.f199236g0 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "mainUIOnCreate", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        setMenuVisibility(true);
        rg0.j1.e().o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "main ui init view", null);
        ConversationListView conversationListView = this.f194433o;
        o5 o5Var = this.f194442x;
        if (conversationListView != null) {
            q qVar = this.f194441w;
            if (qVar.f195103p != null) {
                qVar.f(qVar.f195094d);
                qVar.f(qVar.f195095e);
                qVar.f(qVar.f195096f);
                qVar.f(qVar.f195097g);
            }
            LinearLayout linearLayout3 = o5Var.f195045h;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        this.f194438t = (TextView) findViewById(R.id.df_);
        this.f194439u = (LinearLayout) findViewById(R.id.j8f);
        ConversationListView conversationListView2 = (ConversationListView) findViewById(R.id.j8g);
        this.f194433o = conversationListView2;
        conversationListView2.D = getBounceView();
        Context context = conversationListView2.getContext();
        if (conversationListView2.f194376i == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "do initHeaderContainer", null);
            ((ba0.l) ((ca0.e) bv4.n0.c(ca0.e.class))).getClass();
            conversationListView2.f194376i = new TaskBarContainer(context);
            if (com.tencent.mm.ui.k7.f195861a.a()) {
                TaskBarContainer taskBarContainer = (TaskBarContainer) conversationListView2.f194376i;
                taskBarContainer.getClass();
                taskBarContainer.f162607r.setVisibility(8);
                View view = taskBarContainer.f162611v;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "setHideSearchIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "setHideSearchIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((RelativeLayout) conversationListView2.f194376i).setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            ca0.e eVar = (ca0.e) bv4.n0.c(ca0.e.class);
            com.tencent.mm.plugin.taskbar.ui.s sVar = conversationListView2.f194376i;
            ((ba0.l) eVar).getClass();
            com.tencent.mm.plugin.taskbar.ui.z zVar = new com.tencent.mm.plugin.taskbar.ui.z(context, conversationListView2, (TaskBarContainer) sVar);
            conversationListView2.f194377m = zVar;
            LinkedList linkedList = (LinkedList) zVar.f162863n;
            if (!linkedList.contains(conversationListView2)) {
                linkedList.add(conversationListView2);
            }
            conversationListView2.f194376i.setAnimController(conversationListView2.f194377m);
            if (conversationListView2.f194374g) {
                conversationListView2.f194375h = true;
                conversationListView2.addHeaderView((RelativeLayout) conversationListView2.f194376i);
            }
        }
        View viewFindViewById = findViewById(R.id.nhm);
        this.f194435q = viewFindViewById;
        this.f194433o.setStatusBarMaskView(viewFindViewById);
        d0();
        w50.i iVar = (w50.i) bv4.n0.c(w50.i.class);
        Activity context2 = getContext();
        ((w50.j) iVar).getClass();
        kotlin.jvm.internal.o.g(context2, "context");
        DynamicBgContainer dynamicBgContainer = new DynamicBgContainer(context2, null, 0, 6, null);
        this.f194436r = dynamicBgContainer;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(dynamicBgContainer, arrayList2.toArray(), "com/tencent/mm/ui/conversation/MainUI", "addDynamicBackgroundView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        dynamicBgContainer.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(dynamicBgContainer, "com/tencent/mm/ui/conversation/MainUI", "addDynamicBackgroundView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.G.addView(this.f194436r, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f194433o.setDrawingCacheEnabled(false);
        this.f194433o.setScrollingCacheEnabled(false);
        View viewFindViewById2 = findViewById(R.id.wl);
        this.f194437s = viewFindViewById2;
        ConversationListView conversationListView3 = this.f194433o;
        View view2 = this.f194436r;
        com.tencent.mm.plugin.taskbar.ui.s sVar2 = conversationListView3.f194376i;
        if (sVar2 != null) {
            TaskBarContainer taskBarContainer2 = (TaskBarContainer) sVar2;
            DynamicBgContainer dynamicBgContainer2 = (DynamicBgContainer) view2;
            GradientColorBackgroundView gradientColorBackgroundView = (GradientColorBackgroundView) viewFindViewById2;
            taskBarContainer2.f162598f = dynamicBgContainer2;
            taskBarContainer2.f162599g = gradientColorBackgroundView;
            com.tencent.mm.plugin.taskbar.ui.z zVar2 = taskBarContainer2.f162596d;
            if (zVar2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setBackgroundView", null);
                zVar2.f162865p = dynamicBgContainer2;
                zVar2.f162874t = gradientColorBackgroundView;
                dynamicBgContainer2.setGradientBgView(gradientColorBackgroundView);
            }
        }
        ol.j.f320412g.a(new f7(this));
        com.tencent.mm.ui.k7 k7Var = com.tencent.mm.ui.k7.f195861a;
        if (k7Var.a()) {
            this.f194433o.addHeaderView(k7Var.b(getContext(), LauncherUI.getInstance().V6()));
        }
        Activity context3 = getContext();
        ConversationListView conversationListView4 = this.f194433o;
        r3 r3Var = this.f194440v;
        LinearLayout linearLayout4 = this.f194439u;
        o5Var.getClass();
        kotlin.jvm.internal.o.g(context3, "context");
        o5Var.f195042e = context3;
        o5Var.f195043f = conversationListView4;
        o5Var.f195041d = r3Var;
        o5Var.f195045h = linearLayout4;
        o5Var.f195048n = (int) (context3.getResources().getDimension(R.dimen.i9) + 0.5f);
        o5Var.f195049o = (int) (context3.getResources().getDimension(R.dimen.hl) + 0.5f);
        o5Var.f195050p = (int) (is4.a.f(context3, R.dimen.b2) * is4.a.m(context3));
        if (com.tencent.mm.ui.t3.f196665a.a(context3)) {
            o5Var.f195050p += nk.c(context3);
        }
        o5Var.F = 0;
        o5Var.c(oj.h(context3).y, true);
        yp4.a aVarA = com.tencent.mm.ui.conversation.banner.j.a(o5Var.f195042e, com.tencent.mm.ui.conversation.banner.i.CHATTING_FOLD_BANNER, null);
        kotlin.jvm.internal.o.e(aVarA, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.banner.BaseBanner");
        yp4.b bVar = (yp4.b) aVarA;
        o5Var.f195044g = bVar;
        LinearLayout linearLayout5 = o5Var.f195045h;
        if (linearLayout5 != null) {
            linearLayout5.addView(bVar.f438413h);
        }
        LinearLayout linearLayout6 = o5Var.f195045h;
        if (linearLayout6 != null) {
            linearLayout6.setOnClickListener(new f5(o5Var, bVar));
        }
        yp4.b bVar2 = o5Var.f195044g;
        o5Var.f195046i = (bVar2 == null || (linearLayout2 = bVar2.f438413h) == null) ? null : linearLayout2.findViewById(R.id.mj_);
        yp4.b bVar3 = o5Var.f195044g;
        o5Var.f195047m = (bVar3 == null || (linearLayout = bVar3.f438413h) == null) ? null : (TextView) linearLayout.findViewById(R.id.g_u);
        ConversationListView conversationListView5 = o5Var.f195043f;
        if (conversationListView5 != null) {
            conversationListView5.setFoldBanner(o5Var.f195045h);
        }
        ConversationListView conversationListView6 = o5Var.f195043f;
        if (conversationListView6 != null) {
            conversationListView6.setFoldHelper(o5Var);
        }
        LinearLayout linearLayout7 = o5Var.f195045h;
        ViewGroup.LayoutParams layoutParams = linearLayout7 != null ? linearLayout7.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = o5Var.f195050p;
        }
        LinearLayout linearLayout8 = o5Var.f195045h;
        if (linearLayout8 != null) {
            linearLayout8.setLayoutParams(marginLayoutParams);
        }
        ConversationListView conversationListView7 = o5Var.f195043f;
        m05.a aVar2 = conversationListView7 != null ? new m05.a(conversationListView7) : null;
        o5Var.B = aVar2 != null ? new m05.b(aVar2) : null;
        nt0.n8.b().a(o5Var);
        nt0.n8.b().getClass();
        ConcurrentHashMap concurrentHashMap = qt0.w1.INSTANCE.f339678d.f375565a;
        if (!concurrentHashMap.contains(o5Var)) {
            concurrentHashMap.put(o5Var, Boolean.FALSE);
        }
        nt0.n8.b().getClass();
        ut0.c cVar = qt0.s1.INSTANCE.f339663d;
        Looper mainLooper = Looper.getMainLooper();
        ConcurrentHashMap concurrentHashMap2 = cVar.f375565a;
        if (!concurrentHashMap2.contains(o5Var)) {
            if (mainLooper != null) {
                concurrentHashMap2.put(o5Var, new Handler(mainLooper));
            } else {
                concurrentHashMap2.put(o5Var, Boolean.FALSE);
            }
        }
        o5Var.C.alive();
        ConversationListView conversationListView8 = this.f194433o;
        r3 r3Var2 = this.f194440v;
        na naVar = this.A;
        naVar.f195007a = conversationListView8;
        naVar.f195008b = r3Var2;
        naVar.f195009c = o5Var;
        com.tencent.mm.pluginsdk.ui.b0 b0Var = naVar.f195015i;
        conversationListView8.setOnScrollListener(b0Var);
        r3Var2.E = b0Var;
        com.tencent.mm.sdk.platformtools.x3.h(new la(naVar));
        LauncherUI.getInstance().V6().n();
        r3 r3Var3 = this.f194440v;
        ConversationListView conversationListView9 = this.f194433o;
        r3Var3.L = conversationListView9;
        conversationListView9.setAdapter((ListAdapter) r3Var3);
        ConversationListView conversationListView10 = this.f194433o;
        conversationListView10.setOnItemClickListener(new t2(this.f194440v, conversationListView10, getActivity()));
        ConversationListView conversationListView11 = this.f194433o;
        conversationListView11.setOnItemLongClickListener(new o3(this.f194440v, conversationListView11, getActivity(), this.B));
        this.f194433o.setonDispatchTouchEventListener(new g7(this));
        y34.a aVar3 = this.C;
        if (aVar3 != null) {
            this.f194433o.setActionBarUpdateCallback(aVar3);
        }
        MMFragmentActivity mMFragmentActivity = this.f194432n;
        if (mMFragmentActivity != null) {
            this.f194433o.setActivity(mMFragmentActivity);
        }
        j7 j7Var = this.K;
        if (j7Var != null) {
            b0(j7Var.f194884a, j7Var.f194885b, j7Var.f194886c);
        }
        this.f194433o.setSelection(0);
        ((ba0.l) ((ca0.e) bv4.n0.c(ca0.e.class))).getClass();
        this.f194434p = new com.tencent.mm.plugin.taskbar.ui.o2();
        if (this.f194433o.getTaskBarView() != null) {
            com.tencent.mm.plugin.taskbar.ui.t taskBarView = this.f194433o.getTaskBarView();
            com.tencent.mm.plugin.taskbar.ui.u uVar = this.f194434p;
            TaskBarView taskBarView2 = (TaskBarView) taskBarView;
            taskBarView2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "TaskBarView initPresenter", null);
            com.tencent.mm.plugin.taskbar.ui.o2 o2Var = (com.tencent.mm.plugin.taskbar.ui.o2) uVar;
            taskBarView2.W1 = o2Var;
            o2Var.getClass();
            o2Var.f162751a = taskBarView2;
            o2Var.A.alive();
            o2Var.f162775y.alive();
            com.tencent.mm.plugin.taskbar.ui.q2.f162788d = new WeakReference(o2Var);
            com.tencent.mm.plugin.taskbar.ui.w.f162830d = new WeakReference(o2Var);
            com.tencent.mm.plugin.taskbar.ui.b.f162658d = new WeakReference(o2Var);
            x34.o0 o0VarFa = ((x34.e0) bv4.n0.c(x34.e0.class)).fa();
            if (o0VarFa != null) {
                o0VarFa.add(o2Var.f162776z);
            }
            ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(o2Var.B);
            wt.z zVar3 = (wt.z) bv4.n0.c(wt.z.class);
            com.tencent.mm.plugin.taskbar.ui.c2 c2Var = (com.tencent.mm.plugin.taskbar.ui.c2) ((oh5.n) o2Var.C).getValue();
            vt.b bVar4 = (vt.b) zVar3;
            if (c2Var != null) {
                synchronized (bVar4.f385918f) {
                    bVar4.f385918f.remove(c2Var);
                }
            } else {
                bVar4.getClass();
            }
            wt.z zVar4 = (wt.z) bv4.n0.c(wt.z.class);
            com.tencent.mm.plugin.taskbar.ui.c2 c2Var2 = (com.tencent.mm.plugin.taskbar.ui.c2) ((oh5.n) o2Var.C).getValue();
            vt.b bVar5 = (vt.b) zVar4;
            if (c2Var2 != null) {
                synchronized (bVar5.f385918f) {
                    bVar5.f385918f.add(c2Var2);
                }
            } else {
                bVar5.getClass();
            }
            o2Var.n();
            o2Var.b(true, 2000L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "forceReloadData", null);
            Runnable runnable = taskBarView2.S2;
            taskBarView2.removeCallbacks(runnable);
            taskBarView2.postDelayed(runnable, 2000L);
            ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.taskbar.ui.i2(o2Var));
        }
        final q5 q5Var = this.f194443y;
        FragmentActivity activity = getActivity();
        q qVar2 = this.f194441w;
        o5 o5Var2 = this.f194442x;
        q5Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "onCreate %s", Integer.valueOf(activity.hashCode()));
        q5Var.f195134o = activity;
        q5Var.f195136q = qVar2;
        q5Var.f195137r = o5Var2;
        q5Var.f195138s = this;
        q5Var.f195135p = new WeakReference(activity);
        q5Var.f195130h = ((PowerManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power")).newWakeLock(26, "NetSceneInit Lock");
        nt0.n8.e().a(-1, q5Var);
        q5Var.f195131i = false;
        q5Var.f195140u.alive();
        q5Var.f195141v.alive();
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.ui.conversation.q5$$a
            @Override // java.lang.Runnable
            public final void run() {
                q5 q5Var2 = q5Var;
                q5Var2.getClass();
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), "DBRecoverStarted");
                if (r6Var.m()) {
                    ql3.f.INSTANCE.i("DBRepair", "Last recovery interrupted.", null);
                    r6Var.l();
                }
                FLock fLock = new FLock(com.tencent.mm.vfs.w6.i(new com.tencent.mm.vfs.z7(null, null, new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), "MMStarted").getPath(), null, null).toString(), true), true);
                q5Var2.f195142w = fLock;
                if (fLock.d()) {
                    q5Var2.f195142w.e();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DuplicateDetect", "No data multiple instance detected.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DuplicateDetect", "Data multiple instance detected.", null);
                    ql3.f.INSTANCE.idkeyStat(579L, 0L, 1L, true);
                }
                q5Var2.f195142w.b();
            }
        }, "InitHelper-Report");
        final gb gbVar = this.f194444z;
        r3 r3Var4 = this.f194440v;
        final ConversationListView conversationListView12 = this.f194433o;
        FragmentActivity activity2 = getActivity();
        gbVar.f194820e = r3Var4;
        gbVar.f194819d = activity2;
        gbVar.f194821f = conversationListView12;
        if (gbVar.f194822g == null) {
            final wa waVar = new wa(gbVar);
            final com.tencent.mm.app.b0 b0Var2 = com.tencent.mm.app.b0.f50648d;
            gbVar.f194822g = new IListener<RePullEmojiInfoDescEvent>(gbVar, b0Var2, waVar) { // from class: com.tencent.mm.ui.conversation.RefreshHelper$2

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f194491d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(b0Var2);
                    this.f194491d = waVar;
                    this.__eventId = -474068419;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    this.f194491d.sendEmptyMessage(0);
                    return false;
                }
            };
        }
        if (gbVar.f194823h == null) {
            gbVar.f194823h = new RefreshHelper$3(gbVar, com.tencent.mm.app.b0.f50648d);
        }
        if (gbVar.f194824i == null) {
            final com.tencent.mm.app.b0 b0Var3 = com.tencent.mm.app.b0.f50648d;
            gbVar.f194824i = new IListener<MainUISetTopEvent>(gbVar, b0Var3, conversationListView12) { // from class: com.tencent.mm.ui.conversation.RefreshHelper$4

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ConversationListView f194493d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(b0Var3);
                    this.f194493d = conversationListView12;
                    this.__eventId = -765268918;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ConversationListView conversationListView13 = this.f194493d;
                    if (conversationListView13 != null) {
                        conversationListView13.setSelection(0);
                    }
                    return false;
                }
            };
        }
        gbVar.f194822g.alive();
        gbVar.f194823h.alive();
        gbVar.f194824i.alive();
        gbVar.f194825m = new ya(gbVar);
        Looper.myQueue().addIdleHandler(gbVar.f194825m);
        conversationListView12.post(new ab(gbVar));
        com.tencent.mm.modelimage.d dVarAa = com.tencent.mm.modelimage.c2.aa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoGetBigImgLogic", "chattingMaskResId change from " + dVarAa.f66857f + " to 2131231802", null);
        dVarAa.f66857f = R.drawable.bzt;
        tq.a aVar4 = (tq.a) com.tencent.mm.sdk.event.q.f181913a.a(tq.a.class);
        FragmentActivity lifecycleOwner = thisActivity();
        at4.a observer = this.F;
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(observer, "observer");
        aVar4.f181879d.observe(lifecycleOwner, at4.g.MainThread, observer);
        rg0.m.f345537t = false;
        gl.b2.f248392w2.observe(this, com.tencent.mm.contact.d.f61766g);
        r3 r3Var5 = this.f194440v;
        r3Var5.getClass();
        if (((vr2.e) bv4.n0.c(vr2.e.class)) != null && (aVar = zr2.a.f447209d) != null) {
            aVar.add(r3Var5.X);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "kevin mainUIOnCreate time:%d uin:%d ver:%x", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(nt0.n8.b().D()), Integer.valueOf(lf.f366626g));
        if (LauncherUI.getInstance() != null) {
            boolean zIsInMultiWindowMode = LauncherUI.getInstance().isInMultiWindowMode();
            this.H = zIsInMultiWindowMode;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "initMultiWindowModeListener %s", Boolean.valueOf(zIsInMultiWindowMode));
        }
        this.f194433o.postDelayed(new r6(this), 200L);
        setOnVisibilityChangedListener(this.D);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void P() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabDestroy  acc:%b", Boolean.valueOf(rg0.j1.a()));
        ol.j.f320412g.a(new w6(this));
        o5 o5Var = this.f194442x;
        o5Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "onTabDestroy", null);
        o5Var.u();
        yp4.b bVar = o5Var.f195044g;
        if (bVar != null) {
            bVar.a();
        }
        m05.b bVar2 = o5Var.B;
        if (bVar2 != null) {
            bVar2.a();
        }
        if (rg0.j1.a()) {
            nt0.n8.b().H(o5Var);
            nt0.n8.b().getClass();
            qt0.w1.INSTANCE.f339678d.f375565a.remove(o5Var);
            nt0.n8.b().getClass();
            qt0.s1.INSTANCE.f339663d.f375565a.remove(o5Var);
        }
        o5Var.C.dead();
        o5Var.f195042e = null;
        q5 q5Var = this.f194443y;
        q5Var.getClass();
        try {
            q5Var.f195142w.e();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InitHelper", "onTabDestroy, dupDetectLock unlock failed : " + th6.getMessage(), null);
        }
        nt0.n8.e().s(-1, q5Var);
        ProgressDialog progressDialog = q5Var.f195133n;
        if (progressDialog != null) {
            progressDialog.dismiss();
            q5Var.f195133n = null;
        }
        q5Var.f195140u.dead();
        q5Var.f195141v.dead();
        gb gbVar = this.f194444z;
        IListener iListener = gbVar.f194822g;
        if (iListener != null) {
            iListener.dead();
            gbVar.f194822g = null;
        }
        gbVar.f194823h.dead();
        gbVar.f194824i.dead();
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).f(gbVar);
        }
        if (rg0.j1.a()) {
            int i16 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Util", "memory usage: h=%s/%s, e=%s/%s, n=%s/%s", yy0.t1.a(Debug.getGlobalAllocSize()), yy0.t1.a(Debug.getGlobalAllocSize() + Debug.getGlobalFreedSize()), yy0.t1.a(Debug.getGlobalExternalAllocSize()), yy0.t1.a(Debug.getGlobalExternalAllocSize() + Debug.getGlobalExternalFreedSize()), yy0.t1.a(Debug.getNativeHeapAllocatedSize()), yy0.t1.a(Debug.getNativeHeapSize()));
        }
        this.D = null;
        setOnVisibilityChangedListener(null);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void S() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabPause", null);
        if (oj.y()) {
            return;
        }
        ol.j.f320412g.a(new u6(this));
        this.f194443y.d();
        hideVKB();
        this.f194444z.a();
        X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void T() throws Resources.NotFoundException {
        ConversationListView conversationListView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabResume", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        System.currentTimeMillis();
        Y();
        ol.j.f320412g.a(new s6(this));
        System.currentTimeMillis();
        gb gbVar = this.f194444z;
        gbVar.getClass();
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).a(gbVar);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new bb(gbVar));
        Activity activity = gbVar.f194819d;
        if (com.tencent.mm.sdk.platformtools.a0.c()) {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("NewShowRating");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                Map mapC = com.tencent.mm.sdk.platformtools.da.c(strD, "ShowRatingNode", ProtocolPackage.ServerEncoding);
                String str = "0";
                int iIntValue = Integer.decode((mapC == null || mapC.get(".ShowRatingNode.MinVer") == null) ? "0" : (String) mapC.get(".ShowRatingNode.MinVer")).intValue();
                int iIntValue2 = Integer.decode((mapC == null || mapC.get(".ShowRatingNode.MaxVer") == null) ? "0" : (String) mapC.get(".ShowRatingNode.MaxVer")).intValue();
                if (mapC != null && mapC.get(".ShowRatingNode.WaitDays") != null) {
                    str = (String) mapC.get(".ShowRatingNode.WaitDays");
                }
                int iIntValue3 = Integer.decode(str).intValue();
                int i16 = lf.f366626g;
                if (iIntValue <= i16 && i16 <= iIntValue2) {
                    SharedPreferences sharedPreferences = activity.getSharedPreferences("show_rating_preferences", 0);
                    int i17 = sharedPreferences.getInt("show_rating_flag", 0);
                    int i18 = sharedPreferences.getInt("show_rating_version", 0);
                    long j16 = sharedPreferences.getLong("show_rating_timestamp", 0L);
                    boolean z17 = sharedPreferences.getBoolean("show_rating_again", false);
                    long j17 = (iIntValue3 == 0 ? 7 : iIntValue3) * 86400000;
                    if (i18 == 0 || iIntValue > i18 || i18 > iIntValue2) {
                        sharedPreferences.edit().putInt("show_rating_version", lf.f366626g).commit();
                        sharedPreferences.edit().putInt("show_rating_flag", 0).commit();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        sharedPreferences.edit().putLong("show_rating_timestamp", jCurrentTimeMillis).commit();
                        sharedPreferences.edit().putBoolean("show_rating_again", false).commit();
                        sharedPreferences.edit().putInt("show_rating_wait_days", iIntValue3).commit();
                        sharedPreferences.edit().putInt("show_rating_first_second_time", (int) (System.currentTimeMillis() / 1000)).commit();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI.RatingDialogHelper", "[oneliang]current clientVersion=%s,has rating clientVersion=%s,dynamic config showRatting min version=%s,max version:%s,waitDaysMillis:%s", Integer.valueOf(lf.f366626g), Integer.valueOf(i18), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Long.valueOf(j17));
                        j16 = jCurrentTimeMillis;
                        i17 = 0;
                    }
                    int i19 = lf.f366626g;
                    if (iIntValue <= i19 && i19 <= iIntValue2 && i17 == 0 && j16 != 0 && System.currentTimeMillis() >= j16 + j17) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI.RatingDialogHelper", "[oneliang]show enjoy app dialog.", null);
                        ua.f195245a = tw4.e1.J(activity, false, activity.getString(R.string.j54), "", activity.getString(R.string.j4x), activity.getString(R.string.j4w), new oa(sharedPreferences, activity), new pa(sharedPreferences, activity));
                    } else if (z17 && j16 != 0 && System.currentTimeMillis() >= j16 + j17 + 345600000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI.RatingDialogHelper", "[oneliang]show rating dialog again.", null);
                        ua.b(activity, false);
                        sharedPreferences.edit().putInt("show_rating_flag", 3).commit();
                    } else if (i17 == 1) {
                        ua.b(activity, true);
                    } else if (i17 == 2) {
                        ua.a(activity);
                    } else if (i17 == 3) {
                        ua.b(activity, false);
                    }
                }
            }
        }
        Activity activity2 = gbVar.f194819d;
        if (activity2 != null && activity2.getIntent() != null && gbVar.f194819d.getIntent().getBooleanExtra("resend_fail_messages", false)) {
            com.tencent.mm.sdk.platformtools.x3.i(new eb(gbVar), 500L);
            gbVar.f194819d.getIntent().putExtra("resend_fail_messages", false);
        }
        LauncherUI launcherUI = (LauncherUI) gbVar.f194819d;
        if (launcherUI != null) {
            HomeUI homeUI = launcherUI.getHomeUI();
            Runnable runnable = gbVar.f194826n;
            LinkedList linkedList = homeUI.S;
            if (!linkedList.contains(runnable)) {
                linkedList.add(runnable);
            }
        }
        if (com.tencent.mm.sdk.platformtools.c2.c(gbVar.f194819d.getIntent(), "Main_ListToTop", false) && (conversationListView = gbVar.f194821f) != null) {
            conversationListView.post(new va(gbVar));
        }
        com.tencent.mm.sdk.platformtools.c2.m(gbVar.f194819d.getIntent(), "Main_ListToTop", false);
        q5 q5Var = this.f194443y;
        Object[] objArr = new Object[2];
        ProgressDialog progressDialog = q5Var.f195133n;
        objArr[0] = Integer.valueOf(progressDialog == null ? -1 : progressDialog.isShowing() ? 1 : 0);
        dv0.m0 m0Var = q5Var.f195132m;
        objArr[1] = Integer.valueOf(m0Var == null ? -2 : m0Var.hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "onTabResume tip:%d initscene:%d", objArr);
        q5Var.e();
        ((rd5.t0) rd5.t0.f344539d).j(new c6(q5Var), 300L);
        if (rg0.j1.a()) {
            if (!(this.f194443y.f195132m != null)) {
                int i26 = qy1.d.g().i("clicfg_exdevice_not_sync_data_in_mainui", 1, true, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessReclaimSwitch", "isExDeviceMainUISyncDataDisabled:" + i26, null);
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (i26 == 0) {
                    ((tq.c) com.tencent.mm.sdk.event.q.f181913a.a(tq.c.class)).B3(new Object());
                }
                ((m14.f) com.tencent.mm.sdk.event.q.f181913a.a(m14.f.class)).B3(4);
            }
        }
        p55.j bounceView = getBounceView();
        if (bounceView != 0) {
            ((NestedBounceView) bounceView).h(false);
            bounceView.setEnd2StartBgColor(getContext().getResources().getColor(R.color.c));
            t6 t6Var = new t6(this);
            ConversationListView conversationListView2 = this.f194433o;
            if (conversationListView2 != null) {
                conversationListView2.setTag(R.id.plp, t6Var);
            }
        }
        com.tencent.mm.ui.y9 controller = getController();
        if (controller != null) {
            int color = getActivity().getResources().getColor(R.color.a07);
            FrameLayout frameLayout = controller.f199235g;
            if (frameLayout != null) {
                View viewFindViewById = frameLayout.findViewById(R.id.og9);
                if (viewFindViewById == null) {
                    viewFindViewById = new View(controller.x());
                    viewFindViewById.setId(R.id.og9);
                    controller.f199235g.addView(viewFindViewById);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = nk.i(controller.x(), -1);
                }
                viewFindViewById.setBackgroundColor(color);
            }
        }
        String str3 = com.tencent.mm.ui.mmfb.sdk.l.f196062f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "facebook resetCheck", null);
        ((bb0.u) ((cb0.p) bv4.n0.c(cb0.p.class))).getClass();
        ((rd5.t0) rd5.t0.f344539d).g(bb0.t.f13986d);
        ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).ma(false);
        if (com.tencent.mm.ui.t3.f196665a.a(thisActivity())) {
            FrostedContentView frostedContentView = (FrostedContentView) findViewById(R.id.jlt);
            frostedContentView.a(true, ((LauncherUIBottomTabView) frostedContentView.getRootView().findViewById(R.id.huj)).getHeight());
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void U() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabStart", null);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void V() {
        com.tencent.mm.plugin.taskbar.ui.s sVar;
        TaskBarView taskBarView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabStop", null);
        if (oj.y()) {
            ol.j.f320412g.a(new v6(this));
            this.f194443y.d();
            hideVKB();
            this.f194444z.a();
            X();
        }
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView != null) {
            if (conversationListView.f194374g && (sVar = conversationListView.f194376i) != null && (taskBarView = ((TaskBarContainer) sVar).f162597e) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onStop", null);
                taskBarView.f162638u2 = true;
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            int iHashCode = conversationListView.hashCode();
            qq1.c cVar = qq1.c.MainUI;
            ((kq1.a) vVar).Hb("MainUI_PullDown", iHashCode, 1005, 0);
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void W() {
    }

    public void X() {
        r3 r3Var = this.f194440v;
        if (r3Var == null || !r3Var.I) {
            return;
        }
        r3Var.I = false;
        r3Var.f195894e = false;
        com.tencent.mm.sdk.platformtools.m2.j(r3Var.f195893d, "new cursor pasue", null);
        tw4.c6 c6Var = r3Var.A;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    public void Y() {
        z3 z3Var;
        ConcurrentHashMap concurrentHashMap;
        HashMap map;
        a4 a4Var;
        r3 r3Var = this.f194440v;
        if (r3Var == null || r3Var.I) {
            return;
        }
        r3Var.I = true;
        if (r3Var.f195172w == null) {
            r3Var.f195172w = new ArrayList();
        }
        ((ArrayList) r3Var.f195172w).clear();
        boolean z16 = ((nt0.w1.q() & 32768) == 0) && ((nt0.w1.q() & 4096) != 0);
        if (z16 != r3Var.P) {
            if (z16) {
                r3Var.g(5, (ht4.y0) nt0.n8.b().s(), "floatbottle");
            } else {
                r3Var.g(2, (ht4.y0) nt0.n8.b().s(), "floatbottle");
            }
            r3Var.P = z16;
        }
        if (r3Var.P) {
            ((ArrayList) r3Var.f195172w).add("floatbottle");
        }
        ((ArrayList) r3Var.f195172w).add("qmessage");
        boolean zO = r3Var.O();
        if (zO != r3Var.Q) {
            if (zO) {
                r3Var.g(2, (ht4.y0) nt0.n8.b().s(), "appbrand_notify_message");
            } else {
                r3Var.g(5, (ht4.y0) nt0.n8.b().s(), "appbrand_notify_message");
            }
            r3Var.Q = zO;
        }
        if (!r3Var.Q) {
            ((ArrayList) r3Var.f195172w).add("appbrand_notify_message");
        }
        if (r3Var.f195175y != null && (map = r3Var.f195169J) != null && !map.isEmpty()) {
            map.size();
            boolean z17 = false;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) entry.getValue();
                if (str != null && !str.equals("") && r3Var.f195175y.containsKey(str) && (a4Var = (a4) r3Var.f195175y.get(str)) != null) {
                    boolean zE4 = com.tencent.mm.storage.d3.E4(str);
                    if (d3Var != null) {
                        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                        String strB = nt0.x1.b(d3Var, str, zE4);
                        String str2 = a4Var.f194517b;
                        if (strB != null && !strB.equals(str2)) {
                            a4Var.f194517b = strB;
                            r3Var.R(a4Var, d3Var);
                            z17 = true;
                        }
                        boolean zN = nt0.b2.N(d3Var);
                        boolean z18 = d3Var.T == 0;
                        if (a4Var.f194527l != zN || z18 != a4Var.f194530o) {
                            a4Var.f194527l = zN;
                            a4Var.f194530o = z18;
                            z17 = true;
                        }
                    }
                }
            }
            if (z17) {
                r3Var.notifyDataSetChanged();
            }
            map.clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j(r3Var.f195893d, "newcursor resume syncNow ", null);
        r3Var.f195894e = true;
        r3Var.v(false, true);
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        boolean z19 = r3Var.U == jCurrentTimeMillis || !r3Var.V.equals(strD);
        r3Var.U = jCurrentTimeMillis;
        r3Var.V = strD;
        if (z19 && (concurrentHashMap = r3Var.f195175y) != null) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((a4) ((Map.Entry) it.next()).getValue()).f194518c = null;
            }
        }
        if (!r3Var.F || (z3Var = r3Var.H) == null) {
            return;
        }
        MainUI mainUI = ((e7) z3Var).f194761a;
        r3 r3Var2 = mainUI.f194440v;
        ConcurrentHashMap concurrentHashMap2 = r3Var2.f195175y;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.clear();
            r3Var2.N = true;
        }
        nt0.e eVarB = nt0.n8.b();
        r3 r3Var3 = mainUI.f194440v;
        eVarB.getClass();
        ut0.c cVar = qt0.s1.INSTANCE.f339663d;
        Looper mainLooper = Looper.getMainLooper();
        ConcurrentHashMap concurrentHashMap3 = cVar.f375565a;
        if (!concurrentHashMap3.contains(r3Var3)) {
            if (mainLooper != null) {
                concurrentHashMap3.put(r3Var3, new Handler(mainLooper));
            } else {
                concurrentHashMap3.put(r3Var3, Boolean.FALSE);
            }
        }
        ((ht4.y0) nt0.n8.b().r()).a(mainUI.f194440v);
        r3Var.F = false;
        r3Var.s(null, 1);
    }

    public final void Z(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "setListMargin isInMultiWindowMode: %b", Boolean.valueOf(this.H));
        ViewGroup.LayoutParams layoutParams = this.f194433o.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int i18 = layoutParams2.topMargin;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "setListMargin origin: %d, topMargin: %d", Integer.valueOf(i18), Integer.valueOf(i16));
            if (i18 <= 0 || this.H) {
                if (this.H) {
                    layoutParams2.topMargin = 0;
                } else {
                    layoutParams2.topMargin = i16;
                }
                this.f194433o.setLayoutParams(layoutParams);
            }
        }
        View view = this.f194435q;
        if (view != null) {
            int i19 = view.getLayoutParams().height;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "setStatusBarMaskView height origin: %d, new: %d isInMultiWindowMode:%s", Integer.valueOf(i19), Integer.valueOf(i17), Boolean.valueOf(this.H));
            if (i19 <= 0 || this.H) {
                if (this.H) {
                    this.f194435q.getLayoutParams().height = 0;
                } else {
                    this.f194435q.getLayoutParams().height = i17;
                }
            }
        }
    }

    public void b0(boolean z16, boolean z17, boolean z18) {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        com.tencent.mm.plugin.taskbar.ui.r rVar2;
        ConversationListView conversationListView = this.f194433o;
        if (!(conversationListView instanceof ConversationListView)) {
            this.K = new j7(this, z16, z17, z18);
            return;
        }
        conversationListView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[showAppBrandHeader] isShow:" + z16 + " isAnim:" + z17 + " isScrollFirst:" + z18, null);
        if (z16) {
            if (!conversationListView.f194374g || (rVar2 = conversationListView.f194377m) == null) {
                return;
            }
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar2).k(true, 600L, 2000);
            return;
        }
        if (!conversationListView.f194374g || (rVar = conversationListView.f194377m) == null) {
            return;
        }
        ((com.tencent.mm.plugin.taskbar.ui.z) rVar).a(0);
    }

    public void c0(long j16) {
        MainUIView mainUIView = this.G;
        if (mainUIView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainUI", "Unexpected. Call suspendRequestLayoutForAnimation() failed", null);
            return;
        }
        if (j16 > 800) {
            mainUIView.f194449h = j16;
        } else {
            mainUIView.f194449h = 800L;
        }
        synchronized (mainUIView) {
            mainUIView.f194446e = true;
            mainUIView.f194447f = System.currentTimeMillis();
            mainUIView.f194445d.removeCallbacks(mainUIView.f194450i);
            mainUIView.f194445d.postDelayed(mainUIView.f194450i, mainUIView.f194449h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUIView", "Pending further layout request for %sms.", Long.valueOf(mainUIView.f194449h));
    }

    public final void d0() throws Resources.NotFoundException, ClassNotFoundException {
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView == null) {
            return;
        }
        boolean showHeaderContainer = conversationListView.getShowHeaderContainer();
        int i16 = nk.i(getContext(), -1);
        int iA = qo4.l1.a(this.f194433o.getContext());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "initListViewPadding actionBarHeight: %d, statusBarHeight: %d, showHeadrContainer: %b", Integer.valueOf(iA), Integer.valueOf(i16), Boolean.valueOf(showHeaderContainer));
        h7 h7Var = new h7(this, showHeaderContainer);
        if (i16 <= 0) {
            this.f194433o.post(h7Var);
            return;
        }
        Z(showHeaderContainer ? 0 : iA, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "[trySetListViewMargin] statusHeight: %s, actionBarHeight: %d", Integer.valueOf(i16), Integer.valueOf(iA));
        this.f194433o.postDelayed(h7Var, 100L);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public View getLayoutView() {
        MainUIView mainUIView = (MainUIView) kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(getContext()), R.layout.bvn, null, false);
        this.G = mainUIView;
        return mainUIView;
    }

    @Override // com.tencent.mm.ui.p7
    public void m() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "dkinit onTabSwitchIn", null);
        Object[] objArr = new Object[2];
        q5 q5Var = this.f194443y;
        ProgressDialog progressDialog = q5Var.f195133n;
        objArr[0] = Integer.valueOf(progressDialog == null ? -1 : progressDialog.isShowing() ? 1 : 0);
        dv0.m0 m0Var = q5Var.f195132m;
        objArr[1] = Integer.valueOf(m0Var == null ? -2 : m0Var.hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "onTabSwitchIn tip:%d initscene:%d", objArr);
        if (q5Var.f195130h != null) {
            q5Var.e();
        }
        com.tencent.mm.ui.y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.m0();
        }
        if (this.f194440v != null) {
            com.tencent.mm.storage.k0.f183535a = kc.a();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException, ClassNotFoundException {
        super.onConfigurationChanged(newConfig);
        this.f194441w.h();
        o5 o5Var = this.f194442x;
        o5Var.getClass();
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        o5Var.c(oj.h(o5Var.f195042e).y, true);
        o5Var.B(true);
        if (LauncherUI.getInstance() == null || this.H == LauncherUI.getInstance().isInMultiWindowMode()) {
            return;
        }
        this.H = LauncherUI.getInstance().isInMultiWindowMode();
        d0();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "MainUI.onCreate", null);
        r3 r3Var = new r3(getContext(), this.f194442x, new d7(this));
        this.f194440v = r3Var;
        r3Var.f195170l1 = new c4(r3Var.f195897h, 18);
        nt0.e eVarB = nt0.n8.b();
        r3 r3Var2 = this.f194440v;
        eVarB.getClass();
        ut0.c cVar = qt0.s1.INSTANCE.f339663d;
        Looper mainLooper = Looper.getMainLooper();
        ConcurrentHashMap concurrentHashMap = cVar.f375565a;
        if (!concurrentHashMap.contains(r3Var2)) {
            if (mainLooper != null) {
                concurrentHashMap.put(r3Var2, new Handler(mainLooper));
            } else {
                concurrentHashMap.put(r3Var2, Boolean.FALSE);
            }
        }
        ((ht4.y0) nt0.n8.b().r()).a(this.f194440v);
        final r3 r3Var3 = this.f194440v;
        if (r3Var3.G == null) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            r3Var3.G = new IListener<BackupResetAccUinEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.ConversationWithCacheAdapter$2
                {
                    this.__eventId = -991574716;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    r3Var3.F = true;
                    return false;
                }
            };
        }
        r3Var3.G.alive();
        this.f194440v.H = new e7(this);
        tq.b bVar = (tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class);
        FragmentActivity lifecycleOwner = thisActivity();
        at4.a observer = this.E;
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(observer, "observer");
        bVar.f181879d.observe(lifecycleOwner, at4.g.MainThread, observer);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        zr2.a aVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onDestroy", null);
        this.A.b();
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "onDestroy", null);
            com.tencent.mm.plugin.taskbar.ui.s sVar = conversationListView.f194376i;
            if (sVar != null) {
                TaskBarContainer taskBarContainer = (TaskBarContainer) sVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "onDestroy", null);
                TaskBarView taskBarView = taskBarContainer.f162597e;
                if (taskBarView != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "TaskBarView onDestroy %d", Integer.valueOf(taskBarView.hashCode()));
                    taskBarView.W1.f162751a = null;
                    taskBarView.H2.dead();
                    try {
                        synchronized (taskBarView) {
                            com.tencent.mm.sdk.platformtools.q3 q3Var = taskBarView.X1;
                            if (q3Var != null) {
                                q3Var.removeCallbacksAndMessages(null);
                            }
                            taskBarView.X1 = null;
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TaskBarView", e16, "onDestroy exception", new Object[0]);
                    }
                }
                IListener iListener = taskBarContainer.M;
                if (iListener != null) {
                    iListener.dead();
                }
                Runnable runnable = taskBarContainer.L;
                if (runnable != null) {
                    taskBarContainer.removeCallbacks(runnable);
                    taskBarContainer.L = null;
                }
                DynamicBgContainer dynamicBgContainer = taskBarContainer.f162598f;
                if (dynamicBgContainer != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBgContainer.", "release", null);
                    dynamicBgContainer.released = true;
                    if (dynamicBgContainer.dynamicBgSurfaceView != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBgContainer.", "removed", null);
                        dynamicBgContainer.removeView(dynamicBgContainer.dynamicBgSurfaceView);
                        dynamicBgContainer.dynamicBgSurfaceView = null;
                    }
                }
            }
            com.tencent.mm.plugin.taskbar.ui.r rVar = conversationListView.f194377m;
            if (rVar != null) {
                com.tencent.mm.plugin.taskbar.ui.z zVar = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "DesktopAnimController onDestroy", null);
                ListView listView = zVar.f162856e;
                if (listView != null) {
                    Runnable runnable2 = zVar.f162888z;
                    if (runnable2 != null) {
                        listView.removeCallbacks(runnable2);
                        zVar.f162888z = null;
                    }
                    Runnable runnable3 = zVar.f162885y;
                    if (runnable3 != null) {
                        zVar.f162856e.removeCallbacks(runnable3);
                        zVar.f162885y = null;
                    }
                    Runnable runnable4 = zVar.X;
                    if (runnable4 != null) {
                        zVar.f162856e.removeCallbacks(runnable4);
                        zVar.X = null;
                    }
                }
                ((rd5.t0) rd5.t0.f344539d).A("AppBrandDesktopPerformanceMonitor");
                b44.f fVar = b44.f.INSTANCE;
                synchronized (fVar.f11959g) {
                    if (fVar.f11957e) {
                        de5.c cVar = fVar.f11958f;
                        if (cVar != null) {
                            cVar.cancel(false);
                        }
                        fVar.f11957e = false;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PerformanceMonitor", "PerformanceMonitor release", null);
                HashMap map = fVar.f11956d;
                if (map != null) {
                    map.clear();
                }
                zVar.D = false;
            }
            Runnable runnable5 = conversationListView.A;
            if (runnable5 != null) {
                conversationListView.removeCallbacks(runnable5);
            }
            Runnable runnable6 = conversationListView.f194391z;
            if (runnable6 != null) {
                conversationListView.removeCallbacks(runnable6);
            }
            IListener iListener2 = conversationListView.N;
            if (iListener2 != null) {
                iListener2.dead();
            }
        }
        com.tencent.mm.plugin.taskbar.ui.u uVar = this.f194434p;
        if (uVar != null) {
            com.tencent.mm.plugin.taskbar.ui.o2 o2Var = (com.tencent.mm.plugin.taskbar.ui.o2) uVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onDestroy", null);
            o2Var.f162751a = null;
            o2Var.A.dead();
            o2Var.f162775y.dead();
            com.tencent.mm.plugin.taskbar.ui.q2.f162788d = null;
            com.tencent.mm.plugin.taskbar.ui.w.f162830d = null;
            com.tencent.mm.plugin.taskbar.ui.b.f162658d = null;
            ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(o2Var.B);
            x34.o0 o0VarFa = ((x34.e0) bv4.n0.c(x34.e0.class)).fa();
            if (o0VarFa != null) {
                o0VarFa.remove(o2Var.f162776z);
            }
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPanelTaskBarController", "releaseAudioPanelTaskBarController " + bi1.r0.f16282a.hashCode(), null);
            di1.n1 n1Var = bi1.r0.f16283b;
            if (n1Var != null) {
                n1Var.release();
            }
            bi1.r0.f16283b = null;
            bi1.r0.f16287f = null;
            bi1.r0.f16288g = null;
            wt.z zVar2 = (wt.z) bv4.n0.c(wt.z.class);
            com.tencent.mm.plugin.taskbar.ui.c2 c2Var = (com.tencent.mm.plugin.taskbar.ui.c2) ((oh5.n) o2Var.C).getValue();
            vt.b bVar = (vt.b) zVar2;
            if (c2Var != null) {
                synchronized (bVar.f385918f) {
                    bVar.f385918f.remove(c2Var);
                }
            } else {
                bVar.getClass();
            }
        }
        super.onDestroy();
        tq.b bVar2 = (tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class);
        at4.a observer = this.E;
        kotlin.jvm.internal.o.g(observer, "observer");
        bVar2.f181879d.removeObserver(observer);
        r3 r3Var = this.f194440v;
        if (r3Var != null) {
            IListener iListener3 = r3Var.G;
            if (iListener3 != null) {
                iListener3.dead();
                r3Var.G = null;
            }
            r3 r3Var2 = this.f194440v;
            r3Var2.H = null;
            ConcurrentHashMap concurrentHashMap = r3Var2.f195175y;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                r3Var2.f195175y = null;
            }
            r3Var2.d(true);
            r3Var2.f195898i = null;
            r3.f195168p1.clear();
            if (((vr2.e) bv4.n0.c(vr2.e.class)) != null && (aVar = zr2.a.f447209d) != null) {
                aVar.remove(r3Var2.X);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "clear usernamePositionMap", null);
        }
        if (!rg0.j1.a() || this.f194440v == null) {
            return;
        }
        nt0.e eVarB = nt0.n8.b();
        r3 r3Var3 = this.f194440v;
        eVarB.getClass();
        qt0.s1.INSTANCE.f339663d.f375565a.remove(r3Var3);
        ((ht4.y0) nt0.n8.b().r()).e(this.f194440v);
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView == null || !conversationListView.p()) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f194433o.i(10L, 11, false);
        return true;
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        com.tencent.mm.plugin.taskbar.ui.s sVar;
        TaskBarView taskBarView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onPause", null);
        super.onPause();
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView != null) {
            if (conversationListView.f194374g && (sVar = conversationListView.f194376i) != null && (taskBarView = ((TaskBarContainer) sVar).f162597e) != null) {
                taskBarView.f162637t2 = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onPause isHeaderOpen: %b, needProcess: %b", Boolean.valueOf(taskBarView.f162633p2), Boolean.valueOf(taskBarView.f162639v2));
                if (taskBarView.f162633p2 && taskBarView.f162639v2) {
                    taskBarView.f162640w2 = true;
                    taskBarView.t1();
                }
                if (taskBarView.f162642y2) {
                    taskBarView.f162642y2 = false;
                    TaskBarContainer taskBarContainer = taskBarView.Z1;
                    if (taskBarContainer != null) {
                        int i16 = taskBarView.A2;
                        com.tencent.mm.plugin.taskbar.ui.z zVar = taskBarContainer.f162596d;
                        if (zVar != null) {
                            zVar.b(1000L, i16, false);
                        }
                        taskBarView.A2 = 0;
                    }
                }
                com.tencent.mm.plugin.taskbar.ui.o2 o2Var = taskBarView.W1;
                com.tencent.mm.plugin.taskbar.ui.a2 a2Var = o2Var.f162751a;
                if (a2Var != null && ((TaskBarView) a2Var).f162633p2) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = o2Var.f162771u;
                    if (jCurrentTimeMillis >= j16) {
                        o2Var.f162772v += jCurrentTimeMillis - j16;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onPause lastStartTime:%d,duration:%d,currentTime:%d", Long.valueOf(j16), Long.valueOf(o2Var.f162772v), Long.valueOf(jCurrentTimeMillis));
                }
                ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
                if (bi1.r0.f16284c) {
                    bi1.a0 a0Var = bi1.a.f16232b;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPanelFloatBallHelper", "onHeaderViewPause mHeaderOpen: " + a0Var.f16241u + ", mFloatBallAdded: " + a0Var.f16240t + ", ignoreNextPauseEvent: " + a0Var.f16243w, null);
                    a0Var.f16242v = true;
                    if (a0Var.f16241u && !a0Var.f16243w) {
                        a0Var.r2(true);
                    }
                    if (a0Var.f16243w) {
                        a0Var.f16243w = false;
                    }
                }
            }
            if (!conversationListView.f194374g || (rVar = conversationListView.f194377m) == null) {
                return;
            }
            com.tencent.mm.plugin.taskbar.ui.z zVar2 = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
            if (zVar2.g() && zVar2.N) {
                return;
            }
            zVar2.f();
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        int count;
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        com.tencent.mm.plugin.taskbar.ui.r rVar2;
        Object obj;
        com.tencent.mm.plugin.taskbar.ui.s sVar;
        TaskBarContainer taskBarContainer;
        TaskBarContainer taskBarContainer2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onResume", null);
        super.onResume();
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView != null) {
            if (conversationListView.f194374g && (sVar = conversationListView.f194376i) != null) {
                TaskBarContainer taskBarContainer3 = (TaskBarContainer) sVar;
                taskBarContainer3.g();
                TaskBarView taskBarView = taskBarContainer3.f162597e;
                if (taskBarView != null) {
                    taskBarView.f162637t2 = false;
                    taskBarView.f162638u2 = false;
                    taskBarView.f162636s2 = false;
                    if (taskBarView.C) {
                        taskBarView.setLayoutFrozen(false);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onResume isHeaderOpen: %b, needProcessSurfaceWhenResumed: %b, needCloseWhenPaused: %b", Boolean.valueOf(taskBarView.f162633p2), Boolean.valueOf(taskBarView.f162640w2), Boolean.valueOf(taskBarView.f162641x2));
                    if (taskBarView.f162633p2 && taskBarView.f162640w2) {
                        if (x34.j0.b() && (taskBarContainer2 = taskBarView.Z1) != null) {
                            com.tencent.mm.plugin.taskbar.ui.z zVar = taskBarContainer2.f162596d;
                            if (zVar != null ? zVar.g() : false) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "switchToDynamicBackgroundView", null);
                                ((View) taskBarView.Z1.getParent()).setBackgroundColor(taskBarView.f162618a2.getResources().getColor(R.color.a9e));
                                DynamicBgContainer backgroundGLSurfaceContainer = taskBarView.Z1.getBackgroundGLSurfaceContainer();
                                if (backgroundGLSurfaceContainer != null && taskBarView.F2) {
                                    synchronized (backgroundGLSurfaceContainer) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBgContainer.", "resume", null);
                                        GradientColorBackgroundView gradientBgView = backgroundGLSurfaceContainer.getGradientBgView();
                                        if (gradientBgView != null) {
                                            gradientBgView.setVisibility(0);
                                        }
                                        GradientColorBackgroundView gradientBgView2 = backgroundGLSurfaceContainer.getGradientBgView();
                                        if (gradientBgView2 != null) {
                                            gradientBgView2.setAlpha(1.0f);
                                        }
                                        DynamicBackgroundGLSurfaceView dynamicBackgroundGLSurfaceView = backgroundGLSurfaceContainer.dynamicBgSurfaceView;
                                        if (dynamicBackgroundGLSurfaceView != null) {
                                            dynamicBackgroundGLSurfaceView.c();
                                        }
                                        backgroundGLSurfaceContainer.postDelayed(new k93.a(backgroundGLSurfaceContainer), 100L);
                                    }
                                    taskBarView.F2 = false;
                                }
                            }
                        }
                        taskBarView.f162639v2 = true;
                        taskBarView.f162640w2 = true;
                    }
                    if (taskBarView.f162641x2 && (taskBarContainer = taskBarView.Z1) != null) {
                        if (taskBarView.f162633p2) {
                            int i16 = taskBarView.A2;
                            com.tencent.mm.plugin.taskbar.ui.z zVar2 = taskBarContainer.f162596d;
                            if (zVar2 != null) {
                                zVar2.b(0L, i16, true);
                            }
                        }
                        taskBarView.A2 = 0;
                        taskBarView.f162641x2 = false;
                    }
                    com.tencent.mm.plugin.taskbar.ui.o2 o2Var = taskBarView.W1;
                    if (o2Var != null) {
                        o2Var.n();
                        com.tencent.mm.plugin.taskbar.ui.a2 a2Var = o2Var.f162751a;
                        if (a2Var != null && ((TaskBarView) a2Var).f162633p2) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis >= o2Var.f162771u) {
                                o2Var.f162771u = jCurrentTimeMillis;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onResume lastStartTime:%d,duration:%d,currentTime:%d", Long.valueOf(o2Var.f162771u), Long.valueOf(o2Var.f162772v), Long.valueOf(jCurrentTimeMillis));
                        }
                        ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
                        if (bi1.r0.f16284c) {
                            bi1.a0 a0Var = bi1.a.f16232b;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPanelFloatBallHelper", "onHeaderViewResume mHeaderOpen: " + a0Var.f16241u + ", mFloatBallAdded: " + a0Var.f16240t, null);
                            a0Var.f16242v = false;
                            if (a0Var.f16241u) {
                                a0Var.r2(false);
                            }
                            di1.n1 n1Var = bi1.r0.f16283b;
                            if (n1Var != null) {
                                n1Var.onResume();
                            }
                        }
                        if ((o2Var.f162766p == 0) && o2Var.f162761k == 1) {
                            ((rd5.t0) rd5.t0.f344539d).j(com.tencent.mm.plugin.taskbar.ui.g2.f162712d, 1000L);
                        }
                    }
                    taskBarView.post(taskBarView.R2);
                    taskBarView.l1();
                }
                taskBarContainer3.b();
            }
            if (conversationListView.f194374g && (rVar2 = conversationListView.f194377m) != null && ((com.tencent.mm.plugin.taskbar.ui.z) rVar2).g() && (obj = conversationListView.f194376i) != null && ((RelativeLayout) obj).getBottom() < is4.a.b(conversationListView.getContext(), 100)) {
                if (oj.C()) {
                    conversationListView.x(1.0f, conversationListView.getResources().getColor(R.color.j7), conversationListView.getResources().getColor(R.color.by));
                } else {
                    conversationListView.x(1.0f, conversationListView.getResources().getColor(R.color.a07), conversationListView.getResources().getColor(R.color.bx));
                }
            }
            if (conversationListView.f194374g && (rVar = conversationListView.f194377m) != null) {
                com.tencent.mm.plugin.taskbar.ui.z zVar3 = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
                Boolean boolValueOf = Boolean.valueOf(zVar3.g());
                TaskBarContainer taskBarContainer4 = zVar3.f162857f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onResume isVisibleHeader: %b, bottom: %d, height: %d, scrollOffset:%d isCurrentMainUI: %b", boolValueOf, Integer.valueOf(taskBarContainer4.getBottom()), Integer.valueOf(taskBarContainer4.getHeight()), Integer.valueOf(zVar3.f162862m), Boolean.valueOf(zVar3.Y));
                zVar3.f162873s1 = false;
                if (zVar3.g() && taskBarContainer4.getBottom() < taskBarContainer4.getHeight()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onResume fastCloseHeader", null);
                    zVar3.b(0L, 0, true);
                }
                if (!zVar3.N) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onResume enableBottomTabSwitch true", null);
                    zVar3.d(true);
                } else if (!zVar3.Y) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onResume not main ui and header open, then close header", null);
                    zVar3.b(0L, 0, true);
                }
            }
            ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
            ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
            conversationListView.y(true);
        }
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        this.f194431J = sharedPreferencesD;
        if (sharedPreferencesD != null) {
            if (sharedPreferencesD.getBoolean("conversation_box_tip", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "firstInit ConvBox navigation page", null);
                r3 r3Var = this.f194440v;
                if (r3Var != null && (count = r3Var.getCount()) > 0) {
                    int firstVisiblePosition = (this.f194433o.getFirstVisiblePosition() - this.f194433o.getHeaderViewsCount()) + 1;
                    if (firstVisiblePosition < 0) {
                        firstVisiblePosition = 0;
                    }
                    int iAbs = Math.abs((firstVisiblePosition + 1) % count);
                    while (true) {
                        if (iAbs == firstVisiblePosition) {
                            iAbs = 0;
                            break;
                        } else if (com.tencent.mm.storage.d3.H3(((com.tencent.mm.storage.p3) this.f194440v.getItem(iAbs)).l1())) {
                            break;
                        } else {
                            iAbs = (iAbs + 1) % count;
                        }
                    }
                    this.f194433o.post(new i7(this, this.f194433o.getHeaderViewsCount() + iAbs));
                    com.tencent.mm.sdk.platformtools.x3.l(this.I);
                    q6 q6Var = new q6(this);
                    this.I = q6Var;
                    com.tencent.mm.sdk.platformtools.x3.i(q6Var, 1000L);
                    this.f194431J.edit().putBoolean("conversation_box_tip", false).apply();
                }
            }
            if (this.f194440v != null) {
                this.f194431J.edit().putInt("heavy_user_session_cnt", this.f194440v.getCount()).commit();
            }
        }
    }

    @Override // com.tencent.mm.ui.p7
    public void t() {
        com.tencent.mm.plugin.taskbar.ui.z zVar;
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "onTabSwitchOut", null);
        ConversationListView conversationListView = this.f194433o;
        if (conversationListView != null) {
            conversationListView.s();
            com.tencent.mm.plugin.taskbar.ui.r rVar = conversationListView.f194377m;
            if (rVar != null && (view = (zVar = (com.tencent.mm.plugin.taskbar.ui.z) rVar).B1) != null) {
                zVar.H = true;
                view.setTranslationY(0.0f);
            }
        }
        if (this.f194440v != null) {
            com.tencent.mm.ui.report.g0.f196501c.clear();
        }
    }
}
