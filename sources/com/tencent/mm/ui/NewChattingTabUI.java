package com.tencent.mm.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.MessageQueue;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingContextCheck;
import com.tencent.mm.repairer.config.chatting.RepairerConfigSplitChattingPreload;
import com.tencent.mm.repairer.config.chatting.RepairerConfigSwipeBackLikeIOSAnim;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIProxy;
import com.tencent.mm.ui.conversation.MainUI;
import com.tencent.mm.ui.tools.TestTimeForChatting;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class NewChattingTabUI implements c8 {

    /* renamed from: a */
    public MMFragmentActivity f185436a;

    /* renamed from: b */
    public final d8 f185437b;

    /* renamed from: c */
    public TestTimeForChatting f185438c;

    /* renamed from: d */
    public int f185439d;

    /* renamed from: e */
    public MessageQueue.IdleHandler f185440e;

    /* renamed from: f */
    public OnLayoutChangedLinearLayout f185441f;

    /* renamed from: g */
    public String f185442g;

    /* renamed from: h */
    public String f185443h;

    /* renamed from: i */
    public Bundle f185444i;

    /* renamed from: j */
    public boolean f185445j;

    /* renamed from: m */
    public BaseChattingUIFragment f185448m;
    private IChattingUIProxy mChattingUIProxy;

    /* renamed from: o */
    public long f185450o;

    /* renamed from: q */
    public Bitmap f185452q;

    /* renamed from: s */
    public Animation f185454s;

    /* renamed from: u */
    public Animation f185456u;

    /* renamed from: k */
    public boolean f185446k = true;

    /* renamed from: l */
    public boolean f185447l = false;

    /* renamed from: n */
    public final Boolean[] f185449n = {null};

    /* renamed from: p */
    public final tf f185451p = new tf(this, null);

    /* renamed from: r */
    public boolean f185453r = false;
    Runnable mStartChattingRunnable = new mf(this);

    /* renamed from: t */
    public final tw4.y8 f185455t = new pf(this);

    public NewChattingTabUI(d8 d8Var) {
        this.f185437b = d8Var;
    }

    public static void b(NewChattingTabUI newChattingTabUI) {
        newChattingTabUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[doJobOnChattingAnimStart] cost:%sms", Long.valueOf(System.currentTimeMillis() - newChattingTabUI.f185450o));
        newChattingTabUI.f185447l = true;
        TestTimeForChatting testTimeForChatting = newChattingTabUI.f185438c;
        if (testTimeForChatting != null) {
            testTimeForChatting.setTranslationX(0.0f);
            newChattingTabUI.f185438c.e();
            BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
            if (baseChattingUIFragment == null || !baseChattingUIFragment.isSupportNavigationSwipeBack()) {
                return;
            }
            newChattingTabUI.f185448m.getSwipeBackLayout().setEnableGesture(false);
        }
    }

    public static void c(NewChattingTabUI newChattingTabUI) {
        newChattingTabUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[doJobOnChattingAnimEnd]", null);
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
        newChattingTabUI.f185447l = false;
        if (newChattingTabUI.f185438c != null) {
            ((rd5.t0) rd5.t0.f344539d).D(new rf(newChattingTabUI));
            BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
            if (baseChattingUIFragment == null || !baseChattingUIFragment.isSupportNavigationSwipeBack()) {
                return;
            }
            newChattingTabUI.f185448m.getSwipeBackLayout().setEnableGesture(true);
        }
    }

    public static void e(NewChattingTabUI newChattingTabUI, Intent intent, boolean z16) {
        boolean z17;
        if (!newChattingTabUI.m()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (newChattingTabUI.l()) {
                ChattingUIFragment chattingUIFragment = new ChattingUIFragment();
                newChattingTabUI.f185448m = chattingUIFragment;
                newChattingTabUI.mChattingUIProxy = new ChattingUIProxy(newChattingTabUI.f185436a, chattingUIFragment);
                z17 = true;
            } else {
                z17 = false;
            }
            try {
                newChattingTabUI.g();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.NewChattingTabUI", e16, "[prepareChattingFragment]", new Object[0]);
            }
            if (intent != null) {
                newChattingTabUI.f185448m.getArguments().putAll(com.tencent.mm.sdk.platformtools.c2.e(intent));
            }
            if (z17) {
                newChattingTabUI.mChattingUIProxy.onInit(newChattingTabUI.f185439d, z16);
                newChattingTabUI.f185441f = (OnLayoutChangedLinearLayout) newChattingTabUI.f185448m.getView().findViewById(R.id.bkb);
                newChattingTabUI.f185448m.f186529m = true;
            } else {
                newChattingTabUI.mChattingUIProxy.onEnterBegin();
            }
            if (newChattingTabUI.f185448m.isSupportNavigationSwipeBack()) {
                newChattingTabUI.f185448m.getSwipeBackLayout().setNeedRequestActivityTranslucent(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "ashu::prepareChattingFragment use %dms, needInit %B, Intent %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(z17), intent);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (newChattingTabUI.l()) {
            ChattingUIFragment chattingUIFragment2 = new ChattingUIFragment();
            newChattingTabUI.f185448m = chattingUIFragment2;
            newChattingTabUI.mChattingUIProxy = new ChattingUIProxy(newChattingTabUI.f185436a, chattingUIFragment2);
        }
        try {
            newChattingTabUI.g();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.NewChattingTabUI", e17, "[prepareChattingFragment]", new Object[0]);
        }
        if (intent != null) {
            newChattingTabUI.f185448m.getArguments().putAll(com.tencent.mm.sdk.platformtools.c2.e(intent));
        }
        if (z16) {
            BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
            if (!baseChattingUIFragment.f186529m) {
                baseChattingUIFragment.u0(newChattingTabUI.f185436a);
            }
        } else {
            if (newChattingTabUI.f185448m.f186529m) {
                newChattingTabUI.mChattingUIProxy.onEnterBegin();
            } else {
                newChattingTabUI.mChattingUIProxy.onInit(newChattingTabUI.f185439d, false);
                newChattingTabUI.f185441f = (OnLayoutChangedLinearLayout) newChattingTabUI.f185448m.getView().findViewById(R.id.bkb);
                newChattingTabUI.f185448m.f186529m = true;
            }
            if (newChattingTabUI.f185448m.isSupportNavigationSwipeBack()) {
                newChattingTabUI.f185448m.getSwipeBackLayout().setNeedRequestActivityTranslucent(false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "ashu::prepareChattingFragment use %dms, needInit %B, Intent %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), Boolean.valueOf(!newChattingTabUI.f185448m.f186529m), intent);
    }

    public final boolean a(boolean z16, int i16) {
        HomeUI homeUI = (HomeUI) this.f185437b;
        homeUI.getClass();
        if (!(homeUI.f185167p == HomeUI.ActivityStatus.ACTIVITY_RESUME)) {
            return false;
        }
        View viewFindViewById = this.f185436a.findViewById(R.id.huh);
        if (viewFindViewById == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.NewChattingTabUI", "[onSettle] null == container", null);
            return true;
        }
        ImageView imageView = (ImageView) this.f185436a.findViewById(R.id.l3_);
        if (imageView != null && imageView.getVisibility() == 8 && imageView.getDrawable() != null) {
            imageView.setVisibility(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onSettle] prepareView VISIBLE", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/NewChattingTabUI", "_performOnSettleImpl", "(ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/NewChattingTabUI", "_performOnSettleImpl", "(ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (imageView == null || imageView.getVisibility() != 0) {
            int width = viewFindViewById.getWidth() == 0 ? this.f185436a.getResources().getDisplayMetrics().widthPixels : viewFindViewById.getWidth();
            if (z16) {
                com.tencent.mm.ui.tools.f4.a(viewFindViewById, 208L, 0.0f, 0.0f, null);
            } else {
                com.tencent.mm.ui.tools.f4.a(viewFindViewById, 234L, (width * (-1)) / 2.5f, 0.0f, null);
            }
        } else {
            int width2 = imageView.getWidth() == 0 ? this.f185436a.getResources().getDisplayMetrics().widthPixels : imageView.getWidth();
            if (z16) {
                com.tencent.mm.ui.tools.f4.a(imageView, 208L, 0.0f, 0.0f, null);
            } else {
                com.tencent.mm.ui.tools.f4.a(imageView, 234L, (width2 * (-1)) / 2.5f, 0.0f, null);
            }
        }
        return true;
    }

    public boolean f(boolean z16) throws Resources.NotFoundException {
        BaseChattingUIFragment baseChattingUIFragment;
        ImageView imageView;
        Object[] objArr = new Object[1];
        TestTimeForChatting testTimeForChatting = this.f185438c;
        objArr[0] = Boolean.valueOf(testTimeForChatting == null ? false : testTimeForChatting.isShown());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "try closeChatting, ishow:%b", objArr);
        i(false);
        TestTimeForChatting testTimeForChatting2 = this.f185438c;
        if (testTimeForChatting2 == null || testTimeForChatting2.getVisibility() == 8 || (baseChattingUIFragment = this.f185448m) == null || this.f185436a == null) {
            return false;
        }
        if (baseChattingUIFragment.isSupportNavigationSwipeBack()) {
            y45.p2.c(this.f185436a);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[closeChatting] needAnim:%b", Boolean.valueOf(z16));
        ((ca4.i0) ((ab0.u) bv4.n0.c(ab0.u.class))).da("ChattingUI", 4);
        this.f185446k = true;
        if (z16 && this.f185456u == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f185436a, nc.f196248d);
            this.f185456u = animationLoadAnimation;
            animationLoadAnimation.setAnimationListener(new qf(this));
        }
        tw4.m9.a(true, new Intent().putExtra("classname", "mainui").putExtra("main_process", false));
        if (this.f185448m.isSupportCustomActionBar() && (imageView = (ImageView) this.f185436a.getWindow().getDecorView().findViewById(R.id.l3_)) != null && imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[closeChatting] prepareView GONE", null);
        }
        q(0);
        if (z16) {
            this.mChattingUIProxy.onExitBegin();
            this.mChattingUIProxy.onExitEnd();
            this.f185438c.startAnimation(this.f185456u);
        } else {
            this.mChattingUIProxy.onExitBegin();
            this.mChattingUIProxy.onExitEnd();
            this.f185438c.setVisibility(8);
            this.f185436a.onSwipe(1.0f);
            s();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x045f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.NewChattingTabUI.g():void");
    }

    public void h() {
        if (k()) {
            ((ca4.i0) ((ab0.u) bv4.n0.c(ab0.u.class))).da("ChattingUI", 4);
            BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
            if (baseChattingUIFragment == null || !baseChattingUIFragment.isSupportNavigationSwipeBack()) {
                return;
            }
            this.f185448m.getSwipeBackLayout().setEnableGesture(false);
        }
    }

    public void i(boolean z16) {
        if (z16) {
            BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
            if (baseChattingUIFragment == null || baseChattingUIFragment.getView() == null) {
                return;
            }
            this.f185448m.getView().setImportantForAccessibility(1);
            return;
        }
        BaseChattingUIFragment baseChattingUIFragment2 = this.f185448m;
        if (baseChattingUIFragment2 == null || baseChattingUIFragment2.getView() == null || oj.y()) {
            return;
        }
        this.f185448m.getView().setImportantForAccessibility(4);
    }

    public final int j() {
        int i16;
        int iH = nk.h(this.f185436a);
        boolean zIsInMultiWindowMode = LauncherUI.getInstance() != null ? LauncherUI.getInstance().isInMultiWindowMode() : false;
        if (!zIsInMultiWindowMode) {
            SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
            if ((sharedPreferencesD != null ? sharedPreferencesD.getBoolean("Main_need_read_top_margin", false) : false) && (i16 = sharedPreferencesD.getInt("Main_top_marign", -1)) >= 0) {
                return i16;
            }
        }
        if (zIsInMultiWindowMode) {
            iH = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "getTopHeight statusHeight:%s, isInMultiWindowMode:%s", Integer.valueOf(iH), Boolean.valueOf(zIsInMultiWindowMode));
        return iH;
    }

    public boolean k() {
        BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
        if (baseChattingUIFragment == null) {
            return false;
        }
        return baseChattingUIFragment.f186525f.f315261i;
    }

    public boolean l() {
        oy4.l lVar;
        BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
        if (baseChattingUIFragment == null) {
            return true;
        }
        nx4.c cVar = baseChattingUIFragment.f186525f;
        cVar.getClass();
        if (!(((qy1.d.g().c(new RepairerConfigChattingContextCheck()) == 1) != cVar.f315258f) || ((lVar = baseChattingUIFragment.f186530n) != null && lVar.a()))) {
            return false;
        }
        androidx.fragment.app.i2 i2VarBeginTransaction = this.f185436a.getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.j(this.f185448m);
        i2VarBeginTransaction.g();
        return true;
    }

    public final boolean m() {
        Boolean[] boolArr = this.f185449n;
        if (boolArr[0] == null) {
            synchronized (boolArr) {
                Boolean[] boolArr2 = this.f185449n;
                if (boolArr2[0] == null) {
                    boolean z16 = true;
                    if (qy1.d.g().c(new RepairerConfigSplitChattingPreload()) != 1) {
                        z16 = false;
                    }
                    boolArr2[0] = Boolean.valueOf(z16);
                }
            }
        }
        return this.f185449n[0].booleanValue();
    }

    public final boolean n() {
        return tw4.f.e() && p002do.a.a() && !yn.e.e(this.f185436a);
    }

    public boolean o(boolean z16, int i16) {
        MainUI mainUI;
        com.tencent.mm.ui.conversation.r3 r3Var;
        if (!n()) {
            return true;
        }
        if (z16 && (mainUI = (MainUI) ((HomeUI) this.f185437b).f185171t.f185362o.get(0)) != null && (r3Var = mainUI.f194440v) != null) {
            r3Var.W.b(170);
        }
        return a(z16, i16);
    }

    public final void p() {
        Bitmap bitmap = this.f185452q;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "bitmap recycle %s", this.f185452q.toString());
        this.f185452q.recycle();
    }

    public final void q(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[setLauncherContainerVisible] visible:%s", Integer.valueOf(i16));
        MMFragmentActivity mMFragmentActivity = this.f185436a;
        if (mMFragmentActivity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.NewChattingTabUI", "[setLauncherContainerVisible] getActivity is null", null);
            return;
        }
        View viewFindViewById = mMFragmentActivity.findViewById(R.id.huh);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == i16) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/NewChattingTabUI", "setLauncherContainerVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/NewChattingTabUI", "setLauncherContainerVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void r(String str, Bundle bundle, boolean z16) {
        d8 d8Var;
        SwipeBackLayout swipeBackLayout;
        this.f185450o = System.currentTimeMillis();
        boolean z17 = (oj.s0() && (oj.Q() || oj.R() || oj.y() || oj.d0())) || oj.Y() || oj.t0();
        if (!z17) {
            BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
            if (baseChattingUIFragment != null && (swipeBackLayout = baseChattingUIFragment.getSwipeBackLayout()) != null && !swipeBackLayout.B) {
                LinkedList linkedList = y45.p2.f429909a;
                swipeBackLayout.setLikeIOSAnim(qy1.d.g().c(new RepairerConfigSwipeBackLikeIOSAnim()) == 1);
            }
            com.tencent.mm.sdk.platformtools.r3.b(true);
            if (z16) {
                if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_chatting_ui_anim_suspend_request_layout_extend, 1) == 1) && (d8Var = this.f185437b) != null) {
                    HomeUI homeUI = (HomeUI) d8Var;
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_chatting_ui_anim_suspend_request_layout, 1) == 1) {
                        MMFragment mMFragmentH = homeUI.f185171t.h(0);
                        if (mMFragmentH instanceof MainUI) {
                            ((MainUI) mMFragmentH).c0(4000L);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "Suspend requestLayout() disabled.", null);
                    }
                }
            }
        }
        if (m() && !z17 && l()) {
            ChattingUIFragment chattingUIFragment = new ChattingUIFragment();
            this.f185448m = chattingUIFragment;
            this.mChattingUIProxy = new ChattingUIProxy(this.f185436a, chattingUIFragment);
        }
        Object[] objArr = new Object[3];
        TestTimeForChatting testTimeForChatting = this.f185438c;
        objArr[0] = Boolean.valueOf(testTimeForChatting == null ? false : testTimeForChatting.isShown());
        objArr[1] = str;
        objArr[2] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "try startChatting, ishow:%b userName:%s needAnim:%b", objArr);
        i(true);
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
        this.f185453r = false;
        this.f185444i = bundle;
        this.f185443h = str;
        this.f185445j = z16;
        if (z16) {
            oh5.g gVar = com.tencent.mm.ui.chatting.adapter.m.f186799a;
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            BaseChattingUIFragment baseChattingUIFragment2 = this.f185448m;
            if (baseChattingUIFragment2 != null) {
                baseChattingUIFragment2.w0();
            }
        }
        if (!z17) {
            rg0.j1.e().p();
            com.tencent.mm.sdk.platformtools.x3.m(-8);
            com.tencent.mm.sdk.platformtools.x3.l(this.mStartChattingRunnable);
            com.tencent.mm.sdk.platformtools.x3.h(this.mStartChattingRunnable);
            return;
        }
        Intent intent = new Intent(this.f185436a, (Class<?>) ChattingUI.class);
        intent.putExtra("Chat_User", this.f185443h);
        intent.addFlags(67108864);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        MMFragmentActivity mMFragmentActivity = this.f185436a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/ui/NewChattingTabUI", "startChatting", "(Ljava/lang/String;Landroid/os/Bundle;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFragmentActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFragmentActivity, "com/tencent/mm/ui/NewChattingTabUI", "startChatting", "(Ljava/lang/String;Landroid/os/Bundle;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void s() {
        if (n()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f185448m == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "ashutest: tryResetChattingSwipeStatus, chattingFragment NULL ? %B", objArr);
            BaseChattingUIFragment baseChattingUIFragment = this.f185448m;
            if (baseChattingUIFragment != null) {
                SwipeBackLayout swipeBackLayout = baseChattingUIFragment.getSwipeBackLayout();
                swipeBackLayout.f198044v = false;
                swipeBackLayout.E = false;
                this.f185448m.getSwipeBackLayout().f198036n = 0.0f;
            }
        }
    }
}
