package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Debug;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.Mars;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.feature.IAccExptService;
import com.tencent.mm.app.f6;
import com.tencent.mm.autogen.events.CheckHotPatchAlertEvent;
import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.MultiWindowModeChangedEvent;
import com.tencent.mm.autogen.events.NotifyEnterChattingEvent;
import com.tencent.mm.autogen.events.OPPOFloatWindowModeChangedEvent;
import com.tencent.mm.autogen.events.PatTipNeedDismissEvent;
import com.tencent.mm.autogen.mmdata.rpt.SightAutoDownloadAndPlaySettingStruct;
import com.tencent.mm.blink.FirstScreenFrameLayout;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.account.ui.MMFBAuthUI;
import com.tencent.mm.plugin.event.TopStoryLauncherStartEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity;
import com.tencent.mm.repairer.config.chatting.RepairerConfigLauncherUIX2CPreload;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.HomeUI.AnonymousClass1;
import com.tencent.mm.ui.HomeUI.PlusActionView;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.conversation.ConversationListView;
import com.tencent.mm.ui.conversation.MainUI;
import com.tencent.mm.ui.launcher.LauncherUIRegistry$LauncherUIMoveTaskToBackEvent;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import com.tencent.mm.xlog.app.XLogSetup;
import dl.am;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.jv3;

@tw4.a(3)
/* loaded from: classes9.dex */
public class LauncherUI extends MMSecDataFragmentActivity {
    private NewChattingTabUI chattingTabUI;

    /* renamed from: i */
    public final IListener f185234i = new IListener<NotifyEnterChattingEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.LauncherUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1684644523;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "enterChattingUIEventIListener execute", null);
            Intent intent = new Intent(LauncherUI.this, (Class<?>) LauncherUI.class);
            intent.putExtra("nofification_type", "new_msg_nofification");
            intent.putExtra("Main_User", ((NotifyEnterChattingEvent) iEvent).f51886g.f213523a);
            intent.putExtra("talkerCount", 1);
            intent.addFlags(536870912);
            intent.addFlags(67108864);
            LauncherUI launcherUI = LauncherUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(launcherUI, arrayList.toArray(), "com/tencent/mm/ui/LauncherUI$1", "callback", "(Lcom/tencent/mm/autogen/events/NotifyEnterChattingEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            launcherUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(launcherUI, "com/tencent/mm/ui/LauncherUI$1", "callback", "(Lcom/tencent/mm/autogen/events/NotifyEnterChattingEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return false;
        }
    };

    /* renamed from: m */
    public final HomeUI f185235m;

    /* renamed from: n */
    public final o8 f185236n;

    /* renamed from: o */
    public Intent f185237o;

    /* renamed from: p */
    public boolean f185238p;

    /* renamed from: q */
    public boolean f185239q;

    /* renamed from: r */
    public boolean f185240r;

    /* renamed from: s */
    public qb0.y f185241s;

    /* renamed from: t */
    public final qo4.l2 f185242t;

    /* renamed from: u */
    public final com.tencent.mm.sdk.platformtools.q3 f185243u;

    /* renamed from: v */
    public final Runnable f185244v;

    /* renamed from: w */
    public boolean f185245w;

    /* renamed from: x */
    public int f185246x;

    /* renamed from: y */
    public boolean f185247y;

    /* renamed from: z */
    public static final ArrayList f185233z = new ArrayList();
    public static final ArrayList A = new ArrayList();
    public static boolean B = true;
    public static boolean C = false;
    public static Boolean D = null;

    /* renamed from: com.tencent.mm.ui.LauncherUI$1 */
    /* loaded from: classes7.dex */
    public class AnonymousClass1 extends IListener<NotifyEnterChattingEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1684644523;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "enterChattingUIEventIListener execute", null);
            Intent intent = new Intent(LauncherUI.this, (Class<?>) LauncherUI.class);
            intent.putExtra("nofification_type", "new_msg_nofification");
            intent.putExtra("Main_User", ((NotifyEnterChattingEvent) iEvent).f51886g.f213523a);
            intent.putExtra("talkerCount", 1);
            intent.addFlags(536870912);
            intent.addFlags(67108864);
            LauncherUI launcherUI = LauncherUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(launcherUI, arrayList.toArray(), "com/tencent/mm/ui/LauncherUI$1", "callback", "(Lcom/tencent/mm/autogen/events/NotifyEnterChattingEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            launcherUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(launcherUI, "com/tencent/mm/ui/LauncherUI$1", "callback", "(Lcom/tencent/mm/autogen/events/NotifyEnterChattingEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return false;
        }
    }

    public LauncherUI() {
        HomeUI homeUI = new HomeUI();
        this.f185235m = homeUI;
        this.chattingTabUI = new NewChattingTabUI(homeUI);
        this.f185236n = new o8();
        this.f185237o = null;
        this.f185238p = false;
        this.f185239q = false;
        this.f185240r = false;
        this.f185242t = new qo4.l2("MicroMsg.LauncherUI");
        this.f185243u = new com.tencent.mm.sdk.platformtools.q3();
        this.f185244v = new b8(this);
        this.f185245w = false;
        this.f185246x = 0;
        this.f185247y = false;
    }

    public static void d7(Context context) {
        Intent intent = new Intent(context, (Class<?>) LauncherUI.class);
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/LauncherUI", "startMainTabUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/LauncherUI", "startMainTabUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static int getCurrentTabIndex() {
        if (getInstance() == null || getInstance().getHomeUI() == null || getInstance().getHomeUI().getMainTabUI() == null) {
            return -1;
        }
        return getInstance().getHomeUI().getMainTabUI().f185352e;
    }

    public static LauncherUI getInstance() {
        ArrayList arrayList = f185233z;
        if (!arrayList.isEmpty()) {
            return (LauncherUI) arrayList.get(0);
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI", "LauncherUI instances should not be empty. %s", new com.tencent.mm.sdk.platformtools.c4());
        return null;
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public boolean N6() {
        NewChattingTabUI newChattingTabUI;
        if (D == null) {
            D = Boolean.valueOf(oj.Q() || oj.a0());
        }
        return (!D.booleanValue() || (newChattingTabUI = this.chattingTabUI) == null) ? !D.booleanValue() : newChattingTabUI.k();
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public void O6() {
        super.O6();
        if (this.f185238p) {
            this.chattingTabUI.o(true, 0);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.huh);
        if (viewGroup != null) {
            viewGroup.setImportantForAccessibility(1);
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public void P6() {
        ImageView imageView;
        if (!this.chattingTabUI.k() && (imageView = (ImageView) findViewById(R.id.l3_)) != null && imageView.getDrawable() != null) {
            imageView.setImageDrawable(null);
        }
        if (this.f185238p) {
            this.chattingTabUI.o(false, 0);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.huh);
        if (viewGroup == null || oj.y()) {
            return;
        }
        viewGroup.setImportantForAccessibility(4);
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public void Q6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onVASEnter hasPauseByVASEnter:%s", Boolean.valueOf(this.f185247y));
        if (getCurrentTabIndex() == 2) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Jb(com.tencent.mm.plugin.finder.extension.reddot.i2.f99790f);
        }
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        if (newChattingTabUI == null || !newChattingTabUI.k()) {
            return;
        }
        MMFragment currentFragmet = getCurrentFragmet();
        if (currentFragmet instanceof BaseChattingUIFragment) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onVASEnter!! chatting onPause", null);
            BaseChattingUIFragment baseChattingUIFragment = (BaseChattingUIFragment) currentFragmet;
            baseChattingUIFragment.O();
            baseChattingUIFragment.T();
            PatTipNeedDismissEvent patTipNeedDismissEvent = new PatTipNeedDismissEvent();
            patTipNeedDismissEvent.f51954g.f212434a = false;
            patTipNeedDismissEvent.e();
            baseChattingUIFragment.f186525f.f315261i = false;
            this.f185247y = true;
            this.chattingTabUI.i(false);
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher
    public void R6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onVASExit hasPauseByVASEnter:%s", Boolean.valueOf(this.f185247y));
        getHomeUI().r();
        if (this.f185247y) {
            if (this.chattingTabUI != null) {
                MMFragment currentFragmet = getCurrentFragmet();
                if (currentFragmet instanceof BaseChattingUIFragment) {
                    BaseChattingUIFragment baseChattingUIFragment = (BaseChattingUIFragment) currentFragmet;
                    boolean z16 = baseChattingUIFragment.f186525f.f315261i;
                    boolean z17 = !isPaused();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onVASExit!! try chatting onResume isForeground:%s isActivityForeground:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
                    if (!z16) {
                        baseChattingUIFragment.f186525f.f315261i = true;
                        if (z17) {
                            baseChattingUIFragment.S();
                            baseChattingUIFragment.P();
                            this.chattingTabUI.i(true);
                        }
                    }
                }
            }
            this.f185247y = false;
        }
        if (getCurrentTabIndex() == 2) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            com.tencent.mm.plugin.finder.extension.reddot.i2 i2Var = com.tencent.mm.plugin.finder.extension.reddot.i2.f99790f;
            dz0.w6 w6Var = (dz0.w6) f5Var;
            w6Var.getClass();
            w6Var.ke().u(i2Var, null);
        }
        yd ydVar = getHomeUI().f185171t.f185349b;
        ydVar.getClass();
        ol.j.f320412g.a(new le(ydVar, null));
        pp2.e9 e9Var = ydVar.f199279f;
        if (e9Var != null) {
            ((com.tencent.mm.plugin.finder.extension.reddot.f) e9Var).f99687f.alive();
            pp2.c9.X(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "Discovery", null, 2, null);
        }
        ((com.tencent.mm.plugin.finder.extension.reddot.s1) ((pp2.d8) bv4.n0.c(pp2.d8.class))).sa();
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity
    /* renamed from: S6 */
    public boolean getF143230h() {
        r75.q0.a();
        return qy1.d.g().c(new RepairerConfigLauncherUIX2CPreload()) == 1;
    }

    public final void T6() {
        if (!rg0.j1.b().m()) {
            if (rg0.j1.b().n()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "[whatsnew] account not initiate, skip whatsnew.", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "[whatsnew] not login yet, skip.", null);
                return;
            }
        }
        Intent intent = this.f185237o;
        if (!((intent == null || com.tencent.mm.sdk.platformtools.c2.c(intent, "Intro_Switch", false) || !nt0.n8.h() || rg0.m.s()) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "[whatsnew] notSwitchOrHold is false, skip whatsnew.", null);
            return;
        }
        boolean zC = com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "LauncherUI.enter_from_reg", false);
        boolean zG = dw4.b.f216875a.g(true);
        qp4.o oVar = qp4.p.f338844a;
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(zC);
        objArr[1] = Boolean.valueOf(rg0.j1.a());
        objArr[2] = Boolean.valueOf(oVar == null);
        objArr[3] = Boolean.FALSE;
        objArr[4] = Boolean.valueOf(zG);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "[whatsnew] do not show whatsnew. enter_from_reg=%s accHasReady=%s MMAppMgr is null %s isWhatsNewAvailable=%s, isAccessibilityEnabled=%s", objArr);
    }

    public final void U6() {
        ArrayList arrayList = f185233z;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.remove(iIndexOf);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "checktask delteInstance index %d, size:%d, hashCode: 0x%x", Integer.valueOf(iIndexOf), Integer.valueOf(arrayList.size()), Integer.valueOf(hashCode()));
    }

    public MainTabUI V6() {
        return this.f185235m.getMainTabUI();
    }

    public final boolean W6() {
        Intent intent = this.f185237o;
        if (intent != null) {
            if (com.tencent.mm.sdk.platformtools.c2.c(intent, "absolutely_exit", false) || com.tencent.mm.sdk.platformtools.c2.g(this.f185237o, "absolutely_exit_pid", 0) == Process.myPid()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI", "resumeLogoutJump launcherOnResume exit absolutely!!! hashCode[%d]", Integer.valueOf(hashCode()));
                finish();
                nb.f(com.tencent.mm.sdk.platformtools.c2.c(this.f185237o, "kill_service", true));
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.c2.c(this.f185237o, "can_finish", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump exit obviously", null);
                nt0.n8.e().w(true);
                if (rg0.k2.c(getApplicationContext())) {
                    Context applicationContext = getApplicationContext();
                    if (com.tencent.mm.booter.o.d()) {
                        com.tencent.mm.app.e0.e();
                    } else {
                        try {
                            applicationContext.stopService(new Intent(applicationContext, (Class<?>) CoreService.class));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceHelper", "stopServiceInstance() Exception:%s", e16.getMessage());
                        }
                    }
                }
                com.tencent.mm.plugin.report.service.f0.e(8);
                sendBroadcast(new Intent("com.tencent.mm.ui.ACTION_FORCE_DEACTIVE").setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b), com.tencent.mm.sdk.platformtools.y9.a());
                finish();
                tw4.f.i(this);
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.c2.c(this.f185237o, "exit_and_restart", false)) {
                Mars.onSingalCrash(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "exit and restart myself.", null);
                com.tencent.mm.sdk.platformtools.m2.b();
                finish();
                Intent intent2 = new Intent(this, (Class<?>) LauncherUI.class);
                intent2.addFlags(67108864);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/LauncherUI", "handleExitIntent", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "handleExitIntent", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "restart, try to kill mm pid %d", Integer.valueOf(Process.myPid()));
                nb.i();
                int iMyPid = Process.myPid();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iMyPid));
                Object obj = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/ui/LauncherUI", "handleExitIntent", "()Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/ui/LauncherUI", "handleExitIntent", "()Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X6(android.content.Intent r25) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.LauncherUI.X6(android.content.Intent):void");
    }

    public boolean Y6() {
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        if (newChattingTabUI != null) {
            return newChattingTabUI.k();
        }
        return false;
    }

    public final void Z6(Intent intent, LauncherUI launcherUI, String str) {
        intent.putExtra("Contact_User", "opencustomerservicemsg");
        intent.putExtra("open_im_kefu_chatting_username", str);
        intent.putExtra("open_im_kefu_jump_chatting", true);
        intent.putExtra("open_im_kefu_conversation_list_ui_from_scene", 2);
        intent.addFlags(67108864);
        oq4.l.u(this, ".ui.conversation.OpenImKefuServiceConversationUI", intent, null);
        launcherUI.overridePendingTransition(0, R.anim.d6);
    }

    public final void a7(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "handleJump, isWxGame and LiteApp", null);
        intent.putExtra("Chat_User", "gh_25d9ac85a4bc");
        intent.putExtra("game_plugun_click_time", System.currentTimeMillis());
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ka(this, intent);
    }

    public final void b7(boolean z16) {
        o8 o8Var = this.f185236n;
        if (z16) {
            o8Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.LauncherUICheckPermissionHelper", "ingore check permission on init", null);
            return;
        }
        o8Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.LauncherUICheckPermissionHelper", "checkOnResume", null);
        if (o8Var.f196273a) {
            o8Var.f196273a = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x050a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c7() {
        /*
            Method dump skipped, instructions count: 1639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.LauncherUI.c7():void");
    }

    public void closeChatting(boolean z16) {
        ConversationListView conversationListView;
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        if (this.chattingTabUI.f(z16)) {
            boolean zIsSupportCustomActionBar = this.chattingTabUI.f185448m.isSupportCustomActionBar();
            HomeUI homeUI = this.f185235m;
            if (!zIsSupportCustomActionBar) {
                homeUI.l();
            }
            homeUI.f185168q.supportInvalidateOptionsMenu();
            if (nt0.w1.I().booleanValue()) {
                if (rg0.j1.a()) {
                    Boolean boolValueOf = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340227, null)));
                    if (!boolValueOf.booleanValue() && !com.tencent.mm.ui.contact.z3.f194319n.booleanValue()) {
                        HomeUI.Z = Boolean.TRUE;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.x8.k1((Long) nt0.n8.b().q().l(340240, null), 0L);
                    Boolean boolValueOf2 = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340230, null)));
                    Boolean boolValueOf3 = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340228, null)));
                    Boolean boolValueOf4 = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340229, null)));
                    if (boolValueOf.booleanValue() && boolValueOf3.booleanValue() && boolValueOf4.booleanValue() && !boolValueOf2.booleanValue() && jCurrentTimeMillis >= 432000000) {
                        HomeUI.f185149a0 = Boolean.TRUE;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "mmcore has not ready", null);
                }
            }
            MainTabUI mainTabUI = homeUI.f185171t;
            if (mainTabUI.f185352e == 0 && rg0.j1.n().f345592b.f66676n) {
                ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(true);
            } else {
                ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
            }
            ViewGroup viewGroup = (ViewGroup) mainTabUI.f185348a.findViewById(R.id.huh);
            if (viewGroup != null) {
                viewGroup.setImportantForAccessibility(1);
            }
            HashMap map = mainTabUI.f185362o;
            MainUI mainUI = (MainUI) map.get(0);
            if (mainUI != null) {
                mainUI.Y();
            }
            ab0.u uVar = (ab0.u) bv4.n0.c(ab0.u.class);
            int i16 = mainTabUI.f185352e;
            ca4.i0 i0Var = (ca4.i0) uVar;
            i0Var.getClass();
            String str = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : "MoreTabUI" : "FindMoreFriendUI" : "AddressUI" : "MainUI";
            if (str != null) {
                i0Var.da(str, 3);
            }
            MainUI mainUI2 = (MainUI) map.get(0);
            if (mainUI2 != null) {
                mainUI2.getContentView();
                y9 y9Var = mainUI2.mController;
                if (y9Var != null) {
                    y9Var.m0();
                }
                mainUI2.onHiddenChanged(false);
            }
            MainTabUI mainTabUIV6 = V6();
            mainTabUIV6.f185356i = Boolean.FALSE;
            MainUI mainUI3 = (MainUI) mainTabUIV6.f185362o.get(0);
            if (mainUI3 == null || (conversationListView = mainUI3.f194433o) == null || (rVar = conversationListView.f194377m) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onChattingClose", null);
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).f162873s1 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x031f, code lost:
    
        if (r0 == false) goto L265;
     */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0329 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r25) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.LauncherUI.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        U6();
        Integer numValueOf = Integer.valueOf(hashCode());
        Integer numValueOf2 = Integer.valueOf(f185233z.size());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "checktask Launcherui onfinish 0x%x,instance size %d, stack: %s", numValueOf, numValueOf2, new com.tencent.mm.sdk.platformtools.c4());
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.o2
    public boolean forceRemoveNoMatchOnPath() {
        this.chattingTabUI.getClass();
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public MMFragment getCurrentFragmet() {
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        BaseChattingUIFragment baseChattingUIFragment = !newChattingTabUI.f185446k ? newChattingTabUI.f185448m : null;
        return baseChattingUIFragment == null ? super.getCurrentFragmet() : baseChattingUIFragment;
    }

    public HomeUI getHomeUI() {
        return this.f185235m;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public boolean moveTaskToBack(boolean z16) {
        try {
            return super.moveTaskToBack(z16);
        } finally {
            LauncherUIRegistry$LauncherUIMoveTaskToBackEvent launcherUIRegistry$LauncherUIMoveTaskToBackEvent = new LauncherUIRegistry$LauncherUIMoveTaskToBackEvent();
            launcherUIRegistry$LauncherUIMoveTaskToBackEvent.f195920g = this;
            launcherUIRegistry$LauncherUIMoveTaskToBackEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        BaseChattingUIFragment baseChattingUIFragment;
        boolean z16;
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        newChattingTabUI.getClass();
        if ((i16 == 2001 || i16 == 30763 || i16 == 226 || i16 == 3001 || i16 == 30762 || i16 == 1111 || i16 == 229) && (baseChattingUIFragment = newChattingTabUI.f185448m) != null) {
            baseChattingUIFragment.onActivityResult(i16, i17, intent);
        }
        int i18 = 65535 & i16;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.NewChattingTabUI", "check request code %d", Integer.valueOf(i18));
        if ((i18 == 217 || i18 == 218 || i18 == 226) && newChattingTabUI.f185448m == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "on select image ActivityResult. the chattingUI maybe kill in the background.", null);
            tf tfVar = newChattingTabUI.f185451p;
            com.tencent.mm.sdk.platformtools.x3.l(tfVar);
            tfVar.f196682d = 0;
            tfVar.f196683e = i16;
            tfVar.f196684f = i17;
            tfVar.f196685g = intent;
            com.tencent.mm.sdk.platformtools.x3.h(tfVar);
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        HomeUI homeUI = this.f185235m;
        if (!homeUI.f185152a || i16 == 1) {
            return;
        }
        if (i16 == 22722) {
            String str = (String) rg0.j1.u().d().l(274436, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "showAgreements %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            Bundle bundleExtra2 = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra2 == null || !bundleExtra2.getString("go_next", "").equals("agree_privacy")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "disagree privacy policy", null);
                rg0.j1.d().g(new oz0.c(2, str, ""));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 5L, 1L, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "agree privacy policy", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 4L, 1L, false);
                rg0.j1.d().g(new oz0.c(1, str, ""));
                if (cv0.c.f(str) && rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_NEED_BIRTHDAY_BOOLEAN_SYNC, false)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "needbirthday true", null);
                    com.tencent.mm.sdk.platformtools.x3.i(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.33
                        public AnonymousClass33() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            HomeUI homeUI2 = HomeUI.this;
                            String string = homeUI2.f185168q.getString(R.string.fr0, com.tencent.mm.sdk.platformtools.k2.d());
                            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_NEED_CONFIRM_BOOLEAN_SYNC, false)) {
                                HomeUI.e(homeUI2, string, 22723, homeUI2.f185168q.getString(R.string.fr2, com.tencent.mm.sdk.platformtools.k2.d()));
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "needconfirm false", null);
                                Bundle bundle = new Bundle();
                                bundle.putString("close_dialog_msg", homeUI2.f185159h);
                                bundle.putString("close_dialog_cancel", homeUI2.f185161j);
                                bundle.putString("close_dialog_ok", homeUI2.f185160i);
                                bundle.putBoolean("close_dialog_ok_close", false);
                                HomeUI.d(homeUI2, string, 22723, bundle);
                            }
                            tw4.f.f(homeUI2.f185168q);
                        }
                    }, 100L);
                }
            }
        } else if (i16 == 22723) {
            String str2 = (String) rg0.j1.u().d().l(274436, null);
            Bundle bundleExtra3 = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra3 != null) {
                if (bundleExtra3.getString("go_next", "").equals("birthdayComfirmOK")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "verify birthday ok", null);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_BIRTHDAY_BOOLEAN_SYNC, Boolean.FALSE);
                } else if (bundleExtra3.getString("go_next", "").equals("gdpr_confirm_logout")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "quit verify birthday after H5-warnning", null);
                    rg0.j1.d().g(new oz0.c(2, str2, ""));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 5L, 1L, false);
                }
            }
        }
        if (i16 == 65534 && i17 == -1) {
            com.tencent.mm.sdk.platformtools.f3.b("welcome_page_show");
            rg0.k2.a(homeUI.f185168q, true);
            nb.e();
            nb.c(homeUI.f185168q);
            homeUI.f185168q.finish();
            return;
        }
        if (i16 != 30764 || intent == null || (bundleExtra = intent.getBundleExtra("result_data")) == null || !bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
            return;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        MMFragmentActivity mMFragmentActivity = homeUI.f185168q;
        ((g70.f) jVar).getClass();
        pp4.u.i(mMFragmentActivity, "android.permission.ACCESS_FINE_LOCATION", 66);
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (L6()) {
            super.onBackPressed();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onBackPressed", null);
        MMFragmentActivity mMFragmentActivity = this.f185235m.f185168q;
        if (mMFragmentActivity != null) {
            try {
                mMFragmentActivity.moveTaskToBack(true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.HomeUI", e16, "", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        HomeUI homeUI = this.f185235m;
        qo4.l1.b(homeUI.f185168q, homeUI.K, 0);
        if (eo.e0.e() || qt4.e.a() || eo.e0.f()) {
            OPPOFloatWindowModeChangedEvent oPPOFloatWindowModeChangedEvent = new OPPOFloatWindowModeChangedEvent();
            boolean zContains = configuration.toString().contains("mWindowingMode=100");
            am amVar = oPPOFloatWindowModeChangedEvent.f51901g;
            amVar.f212326a = zContains;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onConfigurationChanged: OPPO isInMultiWindowMode:%s ", Boolean.valueOf(amVar.f212326a));
            oPPOFloatWindowModeChangedEvent.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02cc  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.LauncherUI.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) throws Resources.NotFoundException {
        ImageView imageView;
        ImageView imageView2;
        if (this.chattingTabUI.k()) {
            return false;
        }
        final HomeUI homeUI = this.f185235m;
        c8 c8Var = homeUI.f185169r;
        if (c8Var == null || ((NewChattingTabUI) c8Var).k()) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(homeUI.f185169r == null);
            objArr[1] = Boolean.valueOf(((NewChattingTabUI) homeUI.f185169r).k());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "unCreateOptionsMenu, %b, %b", objArr);
            return false;
        }
        int iL = homeUI.f185168q.getSupportActionBar().l();
        int iF = is4.a.f(homeUI.f185168q, R.dimen.df);
        if (iL == 0) {
            DisplayMetrics displayMetrics = homeUI.f185168q.getResources().getDisplayMetrics();
            iL = displayMetrics.widthPixels > displayMetrics.heightPixels ? homeUI.f185168q.getResources().getDimensionPixelSize(R.dimen.ax) : homeUI.f185168q.getResources().getDimensionPixelSize(R.dimen.ay);
        }
        MenuItem menuItemAdd = menu.add(0, R.id.jha, 0, R.string.jzr);
        homeUI.F = menuItemAdd;
        Drawable drawable = homeUI.f185168q.getResources().getDrawable(R.raw.actionbar_icon_dark_search);
        gk.f(drawable, homeUI.f185168q.getResources().getColor(R.color.FG_0));
        menuItemAdd.setIcon(drawable);
        if (homeUI.f185158g) {
            homeUI.F.setIcon(R.raw.actionbar_icon_light_search);
        }
        if (homeUI.D == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iF, iL);
            View viewInflate = LayoutInflater.from(homeUI.f185168q).inflate(R.layout.be, (ViewGroup) null);
            homeUI.D = viewInflate;
            homeUI.E = (ImageView) viewInflate.findViewById(R.id.h5n);
            homeUI.D.setLayoutParams(layoutParams);
            homeUI.D.setMinimumHeight(iL);
            homeUI.D.setMinimumWidth(iF);
            ImageView imageView3 = homeUI.E;
            Drawable drawable2 = homeUI.f185168q.getResources().getDrawable(R.raw.actionbar_icon_dark_search);
            gk.f(drawable2, homeUI.f185168q.getResources().getColor(R.color.FG_0));
            imageView3.setImageDrawable(drawable2);
            homeUI.D.setContentDescription(homeUI.k(R.string.jzr));
            homeUI.D.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.mm.ui.HomeUI.16
                public AnonymousClass16() {
                }

                /* JADX WARN: Removed duplicated region for block: B:60:0x004d  */
                @Override // android.view.View.OnLongClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public boolean onLongClick(android.view.View r15) {
                    /*
                        r14 = this;
                        java.lang.String r0 = "com/tencent/mm/ui/HomeUI$16"
                        java.lang.String r1 = "android/view/View$OnLongClickListener"
                        java.lang.String r2 = "onLongClick"
                        java.lang.String r3 = "(Landroid/view/View;)Z"
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        r4.add(r15)
                        java.lang.Object[] r5 = r4.toArray()
                        r4.clear()
                        r4 = r14
                        ie0.a.b(r0, r1, r2, r3, r4, r5)
                        int r0 = com.tencent.mm.sdk.platformtools.z.f182623h
                        r1 = 788529167(0x2f00000f, float:1.1641553E-10)
                        r2 = 1
                        r3 = 0
                        if (r0 == r1) goto L2c
                        r1 = 788529166(0x2f00000e, float:1.1641552E-10)
                        if (r0 != r1) goto L2a
                        goto L2c
                    L2a:
                        r0 = r3
                        goto L2d
                    L2c:
                        r0 = r2
                    L2d:
                        if (r0 != 0) goto L38
                        boolean r0 = vs4.c.a()
                        if (r0 == 0) goto L36
                        goto L38
                    L36:
                        r0 = r3
                        goto L39
                    L38:
                        r0 = r2
                    L39:
                        if (r0 != 0) goto L4d
                        java.lang.Class<iw1.e0> r0 = iw1.e0.class
                        bv4.m r0 = bv4.n0.c(r0)
                        iw1.e0 r0 = (iw1.e0) r0
                        iw1.d0 r1 = iw1.d0.clicfg_local_wechat_repair_entrance_flag_and
                        oy1.e r0 = (oy1.e) r0
                        int r0 = r0.sa(r1, r3)
                        if (r0 != r2) goto L95
                    L4d:
                        android.content.Intent r0 = new android.content.Intent
                        r0.<init>()
                        com.tencent.mm.ui.HomeUI r2 = com.tencent.mm.ui.HomeUI.this
                        com.tencent.mm.ui.MMFragmentActivity r4 = r2.f185168q
                        java.lang.String r5 = "com.tencent.mm.plugin.repairer.ui.RepairerMainUI"
                        r0.setClassName(r4, r5)
                        com.tencent.mm.ui.MMFragmentActivity r2 = r2.f185168q
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        r4.add(r0)
                        java.util.Collections.reverse(r4)
                        java.lang.Object[] r7 = r4.toArray()
                        java.lang.String r8 = "com/tencent/mm/ui/HomeUI$16"
                        java.lang.String r9 = "onLongClick"
                        java.lang.String r10 = "(Landroid/view/View;)Z"
                        java.lang.String r11 = "Undefined"
                        java.lang.String r12 = "startActivity"
                        java.lang.String r13 = "(Landroid/content/Intent;)V"
                        r6 = r2
                        ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
                        java.lang.Object r0 = r4.get(r3)
                        android.content.Intent r0 = (android.content.Intent) r0
                        r2.startActivity(r0)
                        java.lang.String r7 = "com/tencent/mm/ui/HomeUI$16"
                        java.lang.String r8 = "onLongClick"
                        java.lang.String r9 = "(Landroid/view/View;)Z"
                        java.lang.String r10 = "Undefined"
                        java.lang.String r11 = "startActivity"
                        java.lang.String r12 = "(Landroid/content/Intent;)V"
                        r6 = r2
                        ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
                    L95:
                        java.lang.String r6 = "com/tencent/mm/ui/HomeUI$16"
                        java.lang.String r7 = "android/view/View$OnLongClickListener"
                        java.lang.String r8 = "onLongClick"
                        java.lang.String r9 = "(Landroid/view/View;)Z"
                        r4 = 0
                        r5 = r14
                        ie0.a.i(r4, r5, r6, r7, r8, r9)
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.HomeUI.AnonymousClass16.onLongClick(android.view.View):boolean");
                }
            });
            homeUI.D.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.17
                public AnonymousClass17() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/HomeUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    Boolean bool = HomeUI.Z;
                    HomeUI.this.m();
                    ie0.a.h(this, "com/tencent/mm/ui/HomeUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            homeUI.D.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.18
                public AnonymousClass18() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    HomeUI.this.f185168q.supportInvalidateOptionsMenu();
                }

                public String toString() {
                    return super.toString() + "|supportInvalidateOptionsMenu";
                }
            });
        }
        homeUI.F.setActionView(homeUI.D);
        homeUI.G = menu.add(0, R.id.jga, 0, R.string.jzq);
        if (homeUI.f185176y == null) {
            homeUI.f185175x = homeUI.new PlusActionView(iF, iL);
        }
        if (k7.f195861a.a() && homeUI.B == null) {
            ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(iF, iL);
            View viewInflate2 = LayoutInflater.from(homeUI.f185168q).inflate(R.layout.bf, (ViewGroup) null);
            homeUI.B = viewInflate2;
            homeUI.C = (ImageView) viewInflate2.findViewById(R.id.h5n);
            homeUI.B.setLayoutParams(layoutParams2);
            homeUI.B.setMinimumHeight(iL);
            homeUI.B.setMinimumWidth(iF);
            homeUI.C.setImageResource(R.raw.person_plus_regular);
            homeUI.B.setContentDescription(homeUI.k(R.string.gum));
            homeUI.B.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Boolean bool = HomeUI.Z;
                    HomeUI homeUI2 = homeUI;
                    homeUI2.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/HomeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", homeUI2, array);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10919, "0");
                    new Intent().putExtra("invite_friend_scene", 2);
                    oq4.l.j(homeUI2.f185168q, "subapp", ".ui.pluginapp.AddMoreFriendsUI", new Intent(), null);
                    if (!com.tencent.mm.sdk.platformtools.v9.f182560b) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - homeUI2.f185151J > 10000) {
                            homeUI2.f185151J = jCurrentTimeMillis;
                            homeUI2.I = 1;
                        } else {
                            int i16 = homeUI2.I + 1;
                            homeUI2.I = i16;
                            if (i16 >= 5) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "Switch to MonkeyEnv now.", null);
                                com.tencent.mm.sdk.platformtools.v9.f182560b = true;
                            }
                        }
                    }
                    ie0.a.h(homeUI2, "com/tencent/mm/ui/HomeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        homeUI.g();
        if (rg0.j1.b().m()) {
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(homeUI.f185175x);
        }
        if (homeUI.f185158g && (imageView2 = homeUI.f185177z) != null) {
            imageView2.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        }
        if (homeUI.f185158g && (imageView = homeUI.C) != null) {
            imageView.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        }
        ol.j.f320412g.a(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.19
            public AnonymousClass19() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Boolean bool = HomeUI.Z;
                HomeUI.this.s(false);
            }
        });
        homeUI.G.setActionView(homeUI.f185176y);
        homeUI.f();
        MenuItem menuItem = homeUI.G;
        if (menuItem != null) {
            if (homeUI.H) {
                menuItem.setShowAsAction(2);
                homeUI.G.setVisible(true);
                homeUI.g();
                TextView textView = homeUI.f185156e;
                if (textView != null) {
                    textView.setVisibility(4);
                }
            } else {
                menuItem.setVisible(false);
                homeUI.G.setEnabled(false);
                TextView textView2 = homeUI.f185156e;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        }
        MenuItem menuItem2 = homeUI.F;
        if (menuItem2 != null) {
            if (homeUI.H) {
                menuItem2.setShowAsAction(2);
                homeUI.F.setVisible(true);
                homeUI.g();
                TextView textView3 = homeUI.f185156e;
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
            } else {
                menuItem2.setVisible(false);
                homeUI.F.setEnabled(false);
                TextView textView4 = homeUI.f185156e;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
        }
        homeUI.f185176y.getLayoutParams().width = iF;
        homeUI.f185176y.getLayoutParams().height = iL;
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ol.a.a(512);
        ol.a.f320391w = false;
        super.onDestroy();
        HomeUI homeUI = this.f185235m;
        if (homeUI != null) {
            homeUI.f185171t.e();
            f7 f7Var = homeUI.f185170s;
            if (f7Var != null) {
                f7Var.f195471l.dead();
                f7Var.f195473n.dead();
            }
            if (homeUI.f185152a) {
                Looper.myQueue().removeIdleHandler(homeUI.O);
            }
            homeUI.M.dead();
            homeUI.N.dead();
        }
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        if (newChattingTabUI != null) {
            newChattingTabUI.p();
            com.tencent.mm.sdk.platformtools.x3.l(newChattingTabUI.mStartChattingRunnable);
            Looper.myQueue().removeIdleHandler(newChattingTabUI.f185440e);
        }
        qb0.y yVar = this.f185241s;
        if (yVar != null) {
            eg4.e eVar = (eg4.e) yVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HKOfflineLogic", "doOnDestroy", null);
            eVar.f221197d = null;
            eVar.f221199f = null;
            eVar.f221198e = false;
            eVar.f221200g = null;
            rg0.j1.d().s(2540, eVar);
            this.f185241s = null;
        }
        this.f185234i.dead();
        U6();
        Integer numValueOf = Integer.valueOf(hashCode());
        Integer numValueOf2 = Integer.valueOf(getTaskId());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "checktask onDestroy 0x%x, taskid %d, task:%s, instancesize %d", numValueOf, numValueOf2, new com.tencent.mm.sdk.platformtools.u8(this), Integer.valueOf(f185233z.size()));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z16) {
        super.onMultiWindowModeChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onMultiWindowModeChanged2 isInMultiWindowMode: %b", Boolean.valueOf(z16));
        MultiWindowModeChangedEvent multiWindowModeChangedEvent = new MultiWindowModeChangedEvent();
        multiWindowModeChangedEvent.f51853g.f212724a = z16;
        multiWindowModeChangedEvent.e();
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws IllegalAccessException, InstantiationException {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onNewIntent 0x%x task:%s", numValueOf, new com.tencent.mm.sdk.platformtools.u8(this));
        this.f185237o = intent;
        super.onNewIntent(intent);
        setIntent(intent);
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if ("android.intent.action.MAIN".equals(intent.getAction()) && b8Var != null && ((com.tencent.mm.plugin.finder.service.l3) b8Var).da(this)) {
            return;
        }
        Intent intent2 = this.f185237o;
        if (intent2 != null && com.tencent.mm.sdk.platformtools.c2.c(intent2, "LauncherUI.jump_from_uimode_check", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "dancy onNewIntent uimode check from background, finish LauncherUI", null);
            finish();
            return;
        }
        if (b8Var != null && "new_msg_nofification".equals(intent.getStringExtra("nofification_type"))) {
            ah0.v.T(0L, new com.tencent.mm.plugin.finder.service.f3((com.tencent.mm.plugin.finder.service.l3) b8Var));
        }
        ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.pluginsdk.model.app.i1(this, ""), "reportLaunchWechat");
        if (W6()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onNewIntent handleExitIntent", null);
            return;
        }
        Intent intent3 = this.f185237o;
        if (intent3 != null && com.tencent.mm.sdk.platformtools.c2.c(intent3, "Intro_Need_Clear_Top ", false)) {
            finish();
            d7(this);
            return;
        }
        if ((intent.getFlags() & 67108864) == 67108864) {
            closeChatting(false);
        }
        MainTabUI mainTabUI = this.f185235m.f185171t;
        mainTabUI.getClass();
        if ((intent.getFlags() & 67108864) == 67108864) {
            mainTabUI.f185351d = true;
        }
        if (this.f185238p) {
            X6(intent);
        }
        ie3.c.a().getClass();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        HomeUI homeUI = this.f185235m;
        MMFragment currentFragmet = homeUI.f185168q.getCurrentFragmet();
        boolean z16 = false;
        if ((currentFragmet == null || !currentFragmet.isShowing()) && !((NewChattingTabUI) homeUI.f185169r).k()) {
            if (menuItem.getItemId() == R.id.jga) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10919, "0");
                homeUI.n();
            } else if (menuItem.getItemId() == R.id.jha) {
                homeUI.m();
            }
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        hashCode();
        super.onPause();
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Fa();
        }
        qo4.l2 l2Var = this.f185242t;
        boolean zA = l2Var.a("onPause");
        if (zA) {
            l2Var.f338538a = false;
        }
        if (zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "recreate activity %s, skip this onPause", null);
            return;
        }
        ol.a.a(512);
        ol.a.f320391w = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "not skip this onPause", null);
        MMFragment currentFragmet = getCurrentFragmet();
        this.f185243u.removeCallbacksAndMessages(null);
        if (!oj.y()) {
            this.f185235m.i();
            this.chattingTabUI.h();
        }
        if (currentFragmet != null) {
            return;
        }
        this.f185239q = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (this.f185236n.a(this, i16, strArr, iArr)) {
            return;
        }
        HomeUI homeUI = this.f185235m;
        homeUI.getClass();
        if (i16 == 16 || i16 == 80) {
            int i17 = i16 == 80 ? R.string.hhn : R.string.hh8;
            if (iArr[0] != 0) {
                tw4.e1.B(homeUI.f185168q, homeUI.k(i17), homeUI.k(R.string.hht), homeUI.k(R.string.g6z), homeUI.k(R.string.aq7), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.34
                    public AnonymousClass34() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i18) {
                        dialogInterface.dismiss();
                        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                        MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
                        ((g70.f) jVar).getClass();
                        pp4.u.g(mMFragmentActivity);
                    }
                }, new DialogInterface.OnClickListener(homeUI) { // from class: com.tencent.mm.ui.HomeUI.35
                    public AnonymousClass35(HomeUI homeUI2) {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i18) {
                        dialogInterface.dismiss();
                    }
                });
            }
        } else if (i16 != 65) {
            if (i16 == 66) {
                if (iArr[0] == 0) {
                    MMFragment mMFragmentG = homeUI2.f185171t.g();
                    if (mMFragmentG instanceof FindMoreFriendsUI) {
                        ((FindMoreFriendsUI) mMFragmentG).j0();
                    }
                } else {
                    tw4.e1.B(homeUI2.f185168q, homeUI2.k(R.string.hhm), homeUI2.k(R.string.hht), homeUI2.k(R.string.g6z), homeUI2.k(R.string.aq7), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.37
                        public AnonymousClass37() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i18) {
                            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                            MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
                            ((g70.f) jVar).getClass();
                            pp4.u.g(mMFragmentActivity);
                        }
                    }, null);
                }
            }
        } else if (iArr[0] == 0) {
            homeUI2.m();
        } else {
            tw4.e1.B(homeUI2.f185168q, homeUI2.k(R.string.hhm), homeUI2.k(R.string.hht), homeUI2.k(R.string.g6z), homeUI2.k(R.string.aq7), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.36
                public AnonymousClass36() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i18) {
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
                    ((g70.f) jVar).getClass();
                    pp4.u.g(mMFragmentActivity);
                }
            }, null);
        }
        BaseChattingUIFragment baseChattingUIFragment = this.chattingTabUI.f185448m;
        if (baseChattingUIFragment != null) {
            baseChattingUIFragment.onRequestPermissionsResult(i16, strArr, iArr);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        newChattingTabUI.getClass();
        String string = bundle.getString("last_restore_talker");
        newChattingTabUI.f185442g = string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "onRestoreInstanceState:%s", string);
        this.f185245w = bundle.getBoolean("last_stay_chatting");
        this.f185246x = bundle.getInt("last_stay_tab");
        if (this.f185245w) {
            NewChattingTabUI newChattingTabUI2 = this.chattingTabUI;
            newChattingTabUI2.r(newChattingTabUI2.f185442g, null, false);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException {
        String str;
        String action;
        String str2;
        MoreTabUI moreTabUI;
        PullDownListView pullDownListView;
        com.tencent.mm.ui.conversation.r3 r3Var;
        Object[] objArr;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onResume %s", Integer.valueOf(hashCode()));
        super.onResume();
        if (this.f185242t.a("onResume")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "recreate activity %s, skip this onResume", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "not skip this onResume", null);
        B = false;
        if (rg0.m.t()) {
            c7();
        } else {
            Intent intent = this.f185237o;
            if ((intent == null || com.tencent.mm.sdk.platformtools.c2.c(intent, "Intro_Switch", false) || !nt0.n8.h() || rg0.m.s()) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "doOnResumeImp notSwitchorHold, hasDoInit:%b", Boolean.valueOf(this.f185238p));
                if (!rg0.j1.a()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI", "accHasNotReady, kill self", null);
                    finish();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "try to kill mm pid %d", Integer.valueOf(Process.myPid()));
                    int iMyPid = Process.myPid();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(iMyPid));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/LauncherUI", "onResume", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/ui/LauncherUI", "onResume", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    return;
                }
                if (!this.f185238p) {
                    this.f185238p = true;
                    final HomeUI homeUI = this.f185235m;
                    homeUI.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "doOnCreate", null);
                    ((q14.f) bv4.n0.c(q14.f.class)).getClass();
                    if (s14.f.f351463b.f()) {
                        ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_STORY_NEW_FEATURE_TIP_BOOLEAN_SYNC, Boolean.TRUE)).booleanValue();
                    }
                    f7 f7Var = homeUI.f185170s;
                    f7Var.f195471l.alive();
                    f7Var.f195473n.alive();
                    getWindow().setCallback(new ew4.f(getWindow().getCallback(), this));
                    if (com.tencent.mm.sdk.platformtools.a3.o()) {
                        com.tencent.mm.sdk.platformtools.a3.w();
                        XLogSetup.realSetupXlog();
                    }
                    homeUI.f185162k = new hg(this, homeUI.f185171t);
                    homeUI.f185152a = true;
                    NotifyReceiver.d();
                    ((com.tencent.mm.booter.notification.x) nt0.n8.f()).g(1);
                    if (rg0.j1.a()) {
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        MMActivity.initLanguage(homeUI.f185168q);
                        try {
                            HashSet hashSet = new HashSet();
                            String[] strArrSplit = homeUI.k(R.string.bll).split(";");
                            hashSet.add(strArrSplit[0]);
                            if (strArrSplit.length > 1) {
                                hashSet.add(strArrSplit[1]);
                            }
                            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                            nt0.x1.f314533a = hashSet;
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.HomeUI", e16, "", new Object[0]);
                        }
                        rg0.j1.i();
                        rg0.j1.e().j(new Runnable(homeUI) { // from class: com.tencent.mm.ui.HomeUI.23
                            public AnonymousClass23(final HomeUI homeUI2) {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                new CheckLanguageChangeEvent().e();
                            }
                        });
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        homeUI2.K = kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(homeUI2.f185168q), R.layout.bvp, null, false);
                        int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getColor(R.color.a07);
                        if (homeUI2.K != null) {
                            homeUI2.K.setBackgroundColor(color);
                        }
                        ol.j jVar = ol.j.f320412g;
                        synchronized (jVar) {
                            jVar.f320414b = true;
                        }
                        FirstScreenFrameLayout firstScreenFrameLayout = (FirstScreenFrameLayout) homeUI2.K.findViewById(R.id.g6w);
                        firstScreenFrameLayout.f60324d = new ol.l(homeUI2) { // from class: com.tencent.mm.ui.HomeUI.3

                            /* renamed from: com.tencent.mm.ui.HomeUI$3$1 */
                            /* loaded from: classes8.dex */
                            class AnonymousClass1 implements a65.a {
                                public AnonymousClass1(AnonymousClass3 anonymousClass3) {
                                }

                                @Override // a65.a
                                public Object call(Object obj) {
                                    ArrayList arrayList = ol.a.f320389u;
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        long[] jArr = (long[]) it.next();
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup %s, %s, %s", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[2]));
                                        arrayList2.add(new IDKey(jArr[0], jArr[1], jArr[2]));
                                    }
                                    if (arrayList2.size() > 0) {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList2, false, false);
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup report size %s", Integer.valueOf(arrayList.size()));
                                    arrayList.clear();
                                    Iterator it5 = ol.a.f320390v.iterator();
                                    while (it5.hasNext()) {
                                        Object[] objArr = (Object[]) it5.next();
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(((Integer) objArr[0]).intValue(), (Object[]) objArr[1]);
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup kv %s, %s", objArr[0], ((Object[]) objArr[1])[0]);
                                    }
                                    return null;
                                }
                            }

                            public AnonymousClass3(final HomeUI homeUI2) {
                            }

                            @Override // ol.l
                            public void a() {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "afterDraw", null);
                                if (HomeUI.f185150b0) {
                                    HomeUI.f185150b0 = false;
                                    long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                                    if (nativeHeapAllocatedSize > 209715200) {
                                        if (nativeHeapAllocatedSize < 419430400) {
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(959L, 190L, 1L);
                                        } else if (nativeHeapAllocatedSize < 629145600) {
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(959L, 191L, 1L);
                                        } else if (nativeHeapAllocatedSize < 838860800) {
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(959L, 192L, 1L);
                                        } else {
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(959L, 193L, 1L);
                                        }
                                    }
                                }
                                if (!ol.a.f320391w ? false : ol.a.a(256)) {
                                    ol.a.e(6);
                                    long jCurrentTimeMillis = System.currentTimeMillis() - ol.a.f320392x;
                                    ol.a.c(ol.a.f320376h, jCurrentTimeMillis);
                                    if (jCurrentTimeMillis <= 3000) {
                                        ol.a.c(ol.a.f320377i, 1L);
                                    } else if (jCurrentTimeMillis > 3000 && jCurrentTimeMillis <= 6000) {
                                        ol.a.c(ol.a.f320378j, 1L);
                                    } else if (jCurrentTimeMillis <= 6000 || jCurrentTimeMillis > 10000) {
                                        ol.a.c(ol.a.f320380l, 1L);
                                    } else {
                                        ol.a.c(ol.a.f320379k, 1L);
                                    }
                                    ol.a.c(ol.a.f320369a, 1L);
                                    long jElapsedRealtime = SystemClock.elapsedRealtime() - ol.a.f320393y;
                                    ol.a.d(ol.a.f320382n, jElapsedRealtime);
                                    if (jElapsedRealtime <= 2000) {
                                        ol.a.d(ol.a.f320383o, 1L);
                                    } else if (jElapsedRealtime > 2000 && jElapsedRealtime <= 4000) {
                                        ol.a.d(ol.a.f320384p, 1L);
                                    } else if (jElapsedRealtime > 4000 && jElapsedRealtime <= 6000) {
                                        ol.a.d(ol.a.f320385q, 1L);
                                    } else if (jElapsedRealtime > 6000 && jElapsedRealtime <= 8000) {
                                        ol.a.d(ol.a.f320386r, 1L);
                                    } else if (jElapsedRealtime <= 8000 || jElapsedRealtime > 10000) {
                                        ol.a.d(ol.a.f320388t, 1L);
                                    } else {
                                        ol.a.d(ol.a.f320387s, 1L);
                                    }
                                    ol.a.d(ol.a.f320381m, 1L);
                                    ol.a.f320390v.add(new Object[]{15854, new Object[]{Long.valueOf(jElapsedRealtime)}});
                                    rg0.c2.b("First Screen");
                                    ((e65.q) e65.u.d()).j(500L).i(new a65.a(this) { // from class: com.tencent.mm.ui.HomeUI.3.1
                                        public AnonymousClass1(AnonymousClass3 this) {
                                        }

                                        @Override // a65.a
                                        public Object call(Object obj2) {
                                            ArrayList arrayList2 = ol.a.f320389u;
                                            ArrayList arrayList22 = new ArrayList();
                                            Iterator it = arrayList2.iterator();
                                            while (it.hasNext()) {
                                                long[] jArr = (long[]) it.next();
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup %s, %s, %s", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[2]));
                                                arrayList22.add(new IDKey(jArr[0], jArr[1], jArr[2]));
                                            }
                                            if (arrayList22.size() > 0) {
                                                com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList22, false, false);
                                            }
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup report size %s", Integer.valueOf(arrayList2.size()));
                                            arrayList2.clear();
                                            Iterator it5 = ol.a.f320390v.iterator();
                                            while (it5.hasNext()) {
                                                Object[] objArr2 = (Object[]) it5.next();
                                                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(((Integer) objArr2[0]).intValue(), (Object[]) objArr2[1]);
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "blink-startup kv %s, %s", objArr2[0], ((Object[]) objArr2[1])[0]);
                                            }
                                            return null;
                                        }
                                    });
                                }
                                ol.j jVar2 = ol.j.f320412g;
                                synchronized (jVar2) {
                                    if (jVar2.f320414b) {
                                        jVar2.f320414b = false;
                                        jVar2.b();
                                    }
                                }
                            }
                        };
                        if (qt4.e.a()) {
                            firstScreenFrameLayout.postInvalidate();
                        }
                        System.currentTimeMillis();
                        homeUI2.f185168q.setContentView(homeUI2.K);
                        Looper.myQueue().addIdleHandler(homeUI2.O);
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        homeUI2.l();
                        homeUI2.f185154c.L();
                        homeUI2.K.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.4
                            public AnonymousClass4() {
                            }

                            @Override // java.lang.Runnable
                            public void run() throws Resources.NotFoundException {
                                Boolean bool = HomeUI.Z;
                                HomeUI homeUI2 = HomeUI.this;
                                homeUI2.v(true);
                                nt0.n8.b().q().z(327947, homeUI2.f185154c.l());
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "contentView.post then setFullScreenAfterSetContentView, padding: %s", Integer.valueOf(homeUI2.K.getPaddingTop()));
                                qo4.l1.b(homeUI2.f185168q, homeUI2.K, 0);
                            }

                            public String toString() {
                                return super.toString() + "|updateTitle";
                            }
                        });
                        System.currentTimeMillis();
                        com.tencent.mm.sdk.platformtools.x3.i(new Runnable(homeUI2) { // from class: com.tencent.mm.ui.HomeUI.5
                            public AnonymousClass5(final HomeUI homeUI2) {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                u4.d.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c(new Intent(ConstantsAPI.ACTION_REFRESH_WXAPP));
                            }

                            public String toString() {
                                return super.toString() + "|sendBroadcast";
                            }
                        }, 2000L);
                        homeUI2.K.addOnLayoutChangeListener(homeUI2.f185173v);
                        qo4.l1.b(homeUI2.f185168q, homeUI2.K, 0);
                        homeUI2.K.postDelayed(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.6
                            public AnonymousClass6() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "contentView.post, padding: %s", Integer.valueOf(HomeUI.this.K.getPaddingTop()));
                            }
                        }, 20L);
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        qk.b(context);
                        m7.b(context);
                        o9.b(context);
                        dk.b(context);
                        uf.c(context);
                        vd.d(1);
                        com.tencent.mm.ui.tools.mb.b(new com.tencent.mm.ui.tools.lb() { // from class: com.tencent.mm.ui.HomeUI$$a
                            @Override // com.tencent.mm.ui.tools.lb
                            public final void a() throws Resources.NotFoundException {
                                Boolean bool = HomeUI.Z;
                                homeUI2.v(true);
                            }
                        }, homeUI2.f185168q);
                        homeUI2.M.alive();
                        homeUI2.N.alive();
                        homeUI2.f185171t.d();
                        if (homeUI2.K != null) {
                            homeUI2.K.setBackground(null);
                        }
                        homeUI2.f185171t.f185354g = homeUI2.new AnonymousClass1();
                        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                HomeUI homeUI2 = HomeUI.this;
                                Boolean bool = HomeUI.Z;
                                homeUI2.getClass();
                                SightAutoDownloadAndPlaySettingStruct sightAutoDownloadAndPlaySettingStruct = new SightAutoDownloadAndPlaySettingStruct();
                                sightAutoDownloadAndPlaySettingStruct.f57462d = 1;
                                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN;
                                Boolean bool2 = Boolean.TRUE;
                                sightAutoDownloadAndPlaySettingStruct.f57463e = ((Boolean) r2VarD.m(y2Var, bool2)).booleanValue() ? 1 : 2;
                                sightAutoDownloadAndPlaySettingStruct.f57464f = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, bool2)).booleanValue() ? 1 : 2;
                                sightAutoDownloadAndPlaySettingStruct.f57465g = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, bool2)).booleanValue() ? 1 : 2;
                                sightAutoDownloadAndPlaySettingStruct.f57466h = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, bool2)).booleanValue() ? 1 : 2;
                                sightAutoDownloadAndPlaySettingStruct.f57467i = ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).sa() ? 1 : 2;
                                sightAutoDownloadAndPlaySettingStruct.k();
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                synchronized (g0Var.f148847i) {
                                    for (Pair pair : g0Var.f148847i) {
                                        g0Var.z(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportManagerKvCheck", "clear all pendding stat %d", Integer.valueOf(((LinkedList) g0Var.f148847i).size()));
                                    ((LinkedList) g0Var.f148847i).clear();
                                }
                            }
                        });
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "mmcore has not ready, finish launcherui", null);
                        homeUI2.f185168q.finish();
                    }
                    X6(getIntent());
                }
                HomeUI homeUI2 = this.f185235m;
                homeUI2.getClass();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                homeUI2.f185171t.g();
                homeUI2.f185171t.f(((NewChattingTabUI) homeUI2.f185169r).k());
                f7 f7Var2 = homeUI2.f185170s;
                f7Var2.getClass();
                CheckHotPatchAlertEvent checkHotPatchAlertEvent = new CheckHotPatchAlertEvent();
                checkHotPatchAlertEvent.e();
                dl.o2 o2Var = checkHotPatchAlertEvent.f51396g;
                if (o2Var.f213737a && !com.tencent.mm.sdk.platformtools.x8.K0(o2Var.f213738b)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "  now show msg:%s", o2Var.f213738b);
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(f7Var2.f195460a);
                    r1Var.t(f7Var2.c(R.string.z9));
                    r1Var.h(f7Var2.c(R.string.z8));
                    r1Var.f198587a.f198396b.f198337u = o2Var.f213738b;
                    r1Var.a(false);
                    r1Var.l(new g6(f7Var2));
                    r1Var.o();
                }
                dl.ah ahVar = f7Var2.f195462c;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "doOnResumeCheck", null);
                if (f7Var2.f(ahVar)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "doOnResumeCheck, showGlobalAlert", null);
                } else {
                    rg0.j1.e().k(new u6(f7Var2), 500L);
                }
                f7Var2.f195462c = null;
                vs4.c.f385905a = true;
                boolean zK = ((NewChattingTabUI) homeUI2.f185169r).k();
                if (!zK && rg0.j1.a()) {
                    ol.j.f320412g.a(new Runnable(homeUI2) { // from class: com.tencent.mm.ui.HomeUI.8
                        public AnonymousClass8(HomeUI homeUI22) {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Map map = com.tencent.mm.plugin.sight.decode.model.s.H;
                            hb0.k0 k0Var = (hb0.k0) bv4.n0.c(hb0.k0.class);
                            com.tencent.mm.plugin.sight.decode.model.c cVar = new com.tencent.mm.plugin.sight.decode.model.c();
                            ((gb0.i1) k0Var).getClass();
                            aw0.m2.Fa(cVar, 0L);
                        }
                    });
                    if (xv0.d.b() != null && xv0.d.a() != null) {
                        w03.b bVar = ((x03.x0) xv0.d.a()).f419305b;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(bVar != null ? bVar.f388253e : "")) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "launcher onResume end track %s", ((x03.v0) xv0.d.b()).f419290u);
                            ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
                            exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
                            exitTrackRoomEvent.e();
                        }
                    }
                }
                if (!zK) {
                    ab0.u uVar = (ab0.u) bv4.n0.c(ab0.u.class);
                    int i16 = homeUI22.f185171t.f185352e;
                    ca4.i0 i0Var = (ca4.i0) uVar;
                    i0Var.getClass();
                    String str3 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : "MoreTabUI" : "FindMoreFriendUI" : "AddressUI" : "MainUI";
                    if (str3 != null) {
                        i0Var.da(str3, 3);
                    }
                    MainUI mainUI = (MainUI) homeUI22.f185171t.f185362o.get(0);
                    if (mainUI != null && (r3Var = mainUI.f194440v) != null) {
                        r3Var.W.b(260);
                    }
                }
                y45.p2.c(homeUI22.f185168q);
                homeUI22.f185168q.onSwipe(1.0f);
                homeUI22.f185167p = HomeUI.ActivityStatus.ACTIVITY_RESUME;
                if (homeUI22.f185153b) {
                    homeUI22.f185153b = false;
                }
                com.tencent.mm.modelavatar.z0.f66473b = 0;
                com.tencent.mm.modelavatar.z0.f66474c.d();
                System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "[Launching Application]", null);
                rg0.k2.a(homeUI22.f185168q, false);
                rg0.k2.b(homeUI22.f185168q, false);
                System.currentTimeMillis();
                homeUI22.r();
                System.currentTimeMillis();
                if (getInstance() != null) {
                    ol.j jVar2 = ol.j.f320412g;
                    synchronized (jVar2) {
                        jVar2.f320416d = false;
                    }
                    ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
                    nt0.cc.f314154a.f("showprivacypolicy", homeUI22.T);
                    homeUI22.s(false);
                    homeUI22.L.alive();
                    System.currentTimeMillis();
                    rg0.j1.a();
                }
                System.currentTimeMillis();
                System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "initView " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                if (homeUI22.f185153b) {
                    homeUI22.f185153b = false;
                }
                if (com.tencent.mm.app.u4.f51212c == null) {
                    com.tencent.mm.app.u4.f51212c = new com.tencent.mm.app.u4();
                }
                com.tencent.mm.app.u4 u4Var = com.tencent.mm.app.u4.f51212c;
                u4Var.f51213a = true;
                com.tencent.mm.sdk.platformtools.q3 q3Var = u4Var.f51214b;
                q3Var.removeMessages(-1999);
                q3Var.removeMessages(-2999);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "start time check LauncherUI Launcher onResume end: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LOGIN_SHOW_BIND_THIRD_ADD_TYPE_INT;
                int iR = r2VarD.r(y2Var, 0);
                if (iR != 0) {
                    rg0.j1.u().d().x(y2Var, 0);
                    if (!nt0.w1.v() && iR == 1) {
                        tw4.e1.t(homeUI22.f185168q, homeUI22.k(R.string.ghh), "", new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.9
                            public AnonymousClass9() {
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i17) {
                                HomeUI homeUI3 = HomeUI.this;
                                MMFragmentActivity mMFragmentActivity = homeUI3.f185168q;
                                Intent intent2 = new Intent(homeUI3.f185168q, (Class<?>) MMFBAuthUI.class);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(intent2);
                                Collections.reverse(arrayList2);
                                ie0.a.d(mMFragmentActivity, arrayList2.toArray(), "com/tencent/mm/ui/HomeUI$9", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                mMFragmentActivity.startActivity((Intent) arrayList2.get(0));
                                ie0.a.f(mMFragmentActivity, "com/tencent/mm/ui/HomeUI$9", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            }
                        }, null);
                    }
                }
                ol.j jVar3 = ol.j.f320412g;
                jVar3.a(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.10
                    public AnonymousClass10() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        int i17;
                        HomeUI homeUI3 = HomeUI.this;
                        Boolean bool = HomeUI.Z;
                        homeUI3.getClass();
                        ((rd5.t0) rd5.t0.f344539d).p(new Runnable(homeUI3) { // from class: com.tencent.mm.ui.HomeUI.11
                            public AnonymousClass11(HomeUI homeUI32) {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                int iO = is4.a.o(com.tencent.mm.sdk.platformtools.a3.f181960a);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (jCurrentTimeMillis2 - com.tencent.mm.sdk.platformtools.r4.G().p("font_size_report_time", 0L) > 604800000) {
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14239, Integer.valueOf(iO));
                                    com.tencent.mm.sdk.platformtools.r4.G().y("font_size_report_time", jCurrentTimeMillis2);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "using font size kvReport logID:%d , usingFontSize: %d", 14239, Integer.valueOf(iO));
                                }
                            }
                        });
                        HomeUI homeUI4 = HomeUI.this;
                        homeUI4.getClass();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (jCurrentTimeMillis2 - com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getLong("dark_mode_status", 0L) > 86400000) {
                            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            int i18 = oj.F() ? oj.I() ? 1 : 2 : 0;
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var.c(18893, 1, Integer.valueOf(oj.C() ? 1 : 0), 2, Integer.valueOf(i18), Integer.valueOf(oj.F() ? 1 : 0));
                            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putLong("dark_mode_status", jCurrentTimeMillis2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                            MMFragmentActivity mMFragmentActivity = homeUI4.f185168q;
                            if (mMFragmentActivity == null) {
                                i17 = 0;
                                g0Var.c(18893, 3, Integer.valueOf(i17), 2, Integer.valueOf(i18), Integer.valueOf(oj.F() ? 1 : 0));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                            } else {
                                int i19 = mMFragmentActivity.getBaseContext().getResources().getConfiguration().uiMode & 48;
                                if (i19 != 16) {
                                    if (i19 == 32) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test isSystemDarkMode darkmode", null);
                                        i17 = 1;
                                    }
                                    g0Var.c(18893, 3, Integer.valueOf(i17), 2, Integer.valueOf(i18), Integer.valueOf(oj.F() ? 1 : 0));
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test isSystemDarkMode not darkmode", null);
                                }
                                i17 = 0;
                                g0Var.c(18893, 3, Integer.valueOf(i17), 2, Integer.valueOf(i18), Integer.valueOf(oj.F() ? 1 : 0));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                            }
                        }
                        if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_follow_system_need_report", false)) {
                            Object[] objArr2 = new Object[4];
                            objArr2[0] = 18893;
                            objArr2[1] = 4;
                            objArr2[2] = Integer.valueOf(oj.C() ? 1 : 0);
                            objArr2[3] = Integer.valueOf(oj.I() ? 1 : 2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s, action:%s, dark:%s, mode:%s", objArr2);
                            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            Object[] objArr3 = new Object[5];
                            objArr3[0] = 4;
                            objArr3[1] = Integer.valueOf(oj.C() ? 1 : 0);
                            objArr3[2] = 2;
                            objArr3[3] = Integer.valueOf(oj.I() ? 1 : 2);
                            objArr3[4] = Integer.valueOf(oj.F() ? 1 : 0);
                            g0Var2.c(18893, objArr3);
                            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system_need_report", false);
                        }
                        if (oj.C() && !oj.L()) {
                            if (!js4.j.f284047a) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMUIModeManager", "dark mode used: %s", Boolean.TRUE);
                                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_used", true);
                                js4.j.f284047a = true;
                            }
                            if (oj.I()) {
                                HomeUI homeUI5 = HomeUI.this;
                                homeUI5.getClass();
                                if (!com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_notice_dialog", false)) {
                                    com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(homeUI5.f185168q);
                                    r1Var2.g(homeUI5.f185168q.getResources().getString(R.string.bn1));
                                    r1Var2.m(R.string.vi);
                                    r1Var2.l(new com.tencent.mm.ui.widget.dialog.t1(homeUI5) { // from class: com.tencent.mm.ui.HomeUI.12
                                        public AnonymousClass12(HomeUI homeUI52) {
                                        }

                                        @Override // com.tencent.mm.ui.widget.dialog.t1
                                        public void a(boolean z17, String str5) {
                                        }
                                    });
                                    r1Var2.o();
                                    com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_notice_dialog", true);
                                }
                            }
                        }
                        HomeUI homeUI6 = HomeUI.this;
                        homeUI6.getClass();
                        if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("caremode_setting_succeed", false)) {
                            homeUI6.getMainTabUI().a(3);
                            Intent intent2 = new Intent();
                            intent2.setClassName(homeUI6.f185168q, "com.tencent.mm.plugin.setting.ui.setting.SettingsUI");
                            intent2.putExtra("jumptocare", true);
                            VASActivity.Companion.getClass();
                            intent2.putExtra(VASActivity.KEY_VAS_START_MODE, 0);
                            MMFragmentActivity mMFragmentActivity2 = homeUI6.f185168q;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(intent2);
                            Collections.reverse(arrayList2);
                            ie0.a.d(mMFragmentActivity2, arrayList2.toArray(), "com/tencent/mm/ui/HomeUI", "showCareModeNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            mMFragmentActivity2.startActivity((Intent) arrayList2.get(0));
                            ie0.a.f(mMFragmentActivity2, "com/tencent/mm/ui/HomeUI", "showCareModeNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                        com.tencent.mm.sdk.platformtools.x8.n1(Boolean.valueOf(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_NOTICE_BOOLEAN, false)));
                        js4.d.b();
                        int i26 = js4.d.a().getInt("care_mode_font_size", 0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCareModeManager", "getCareModeFontSize:%s", Integer.valueOf(i26));
                        int iB = hp3.e.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        boolean z17 = js4.d.a().getBoolean("care_mode_change", false);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCareModeManager", "getCareModeChange:%s", Boolean.valueOf(z17));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "careModeChange:%s, careModeFontSize:%s, currentIndex:%s", Boolean.valueOf(z17), Integer.valueOf(i26), Integer.valueOf(iB));
                        if (z17) {
                            js4.d.i(false);
                            if (js4.d.b()) {
                                boolean z18 = js4.d.e() && iB < 5;
                                i90.m0 m0VarMa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma();
                                i90.m0 m0Var = i90.m0.f268528e;
                                boolean z19 = m0VarMa == m0Var && ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya() != m0Var;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "MMCareMode updateHearingAid = %b, updateLargeFont = %b", Boolean.valueOf(z19), Boolean.valueOf(z18));
                                if (z18 || z19) {
                                    com.tencent.mm.ui.widget.dialog.r1 r1Var3 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                                    if (!z18) {
                                        r1Var3.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n77));
                                    } else if (z19) {
                                        r1Var3.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n76));
                                    } else {
                                        r1Var3.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n75));
                                    }
                                    r1Var3.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n73));
                                    r1Var3.j(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.b6w));
                                    r1Var3.l(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.ui.HomeUI.13

                                        /* renamed from: a */
                                        public final /* synthetic */ boolean f185184a;

                                        /* renamed from: b */
                                        public final /* synthetic */ boolean f185185b;

                                        public AnonymousClass13(boolean z182, boolean z192) {
                                            z = z182;
                                            z = z192;
                                        }

                                        @Override // com.tencent.mm.ui.widget.dialog.t1
                                        public void a(boolean z26, String str5) {
                                            if (z26) {
                                                if (z) {
                                                    js4.b.g(5);
                                                    js4.d.j(5);
                                                }
                                                if (z) {
                                                    LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
                                                    if (lifecycleScope != null) {
                                                        ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ia(lifecycleScope, ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).sa() != i90.m0.f268528e ? ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).sa() : ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya());
                                                    } else {
                                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "showCareModeNotice(), lifecycleScope is null", null);
                                                    }
                                                }
                                                Intent intent3 = new Intent();
                                                intent3.putExtra("Intro_Need_Clear_Top ", true);
                                                ((com.tencent.mm.app.p7) hp3.g.b()).d(intent3, HomeUI.this.f185168q);
                                            }
                                        }
                                    });
                                    r1Var3.o();
                                }
                            } else {
                                if (i26 > 0 && js4.d.e()) {
                                    com.tencent.mm.ui.widget.dialog.r1 r1Var4 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                                    r1Var4.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n74));
                                    r1Var4.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n73));
                                    r1Var4.j(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.b6w));
                                    r1Var4.i(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.ui.HomeUI.14
                                        public AnonymousClass14() {
                                        }

                                        @Override // com.tencent.mm.ui.widget.dialog.t1
                                        public void a(boolean z26, String str5) {
                                            if (z26) {
                                                return;
                                            }
                                            js4.b.g(js4.b.d(com.tencent.mm.sdk.platformtools.a3.f181960a));
                                            js4.d.j(0);
                                            js4.d.k(false);
                                            Intent intent3 = new Intent();
                                            intent3.putExtra("Intro_Need_Clear_Top ", true);
                                            ((com.tencent.mm.app.p7) hp3.g.b()).d(intent3, HomeUI.this.f185168q);
                                        }
                                    });
                                    r1Var4.o();
                                }
                            }
                        }
                        if (js4.d.d()) {
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_STATE_BOOLEAN_SYNC, Boolean.FALSE);
                            js4.d.n(true);
                        }
                    }
                });
                if (homeUI22.f185172u) {
                    lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                    int iHashCode = homeUI22.hashCode();
                    qq1.c cVar = qq1.c.MainUI;
                    ((kq1.a) vVar).Db("MainUI_LeftScreen", iHashCode, 1006, 0);
                }
                if (homeUI22.getMainTabUI().f185352e != 3 && (pullDownListView = (moreTabUI = (MoreTabUI) homeUI22.getMainTabUI().h(3)).f185379u) != null && !pullDownListView.f198739J) {
                    pullDownListView.n();
                    moreTabUI.v0();
                }
                NewChattingTabUI newChattingTabUI = this.chattingTabUI;
                newChattingTabUI.getClass();
                com.tencent.mm.sdk.platformtools.x8.i1();
                if (newChattingTabUI.f185438c == null && newChattingTabUI.n()) {
                    newChattingTabUI.f185440e = new hf(newChattingTabUI);
                    com.tencent.mm.sdk.platformtools.x3.i(new Cif(newChattingTabUI), 50L);
                }
                MMFragmentActivity mMFragmentActivity = newChattingTabUI.f185436a;
                if ((mMFragmentActivity instanceof LauncherUI) && ((LauncherUI) mMFragmentActivity).K6() == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "tryInitVasContainer() called real create container inflate activity_common_vas_for_launcher", null);
                    View viewInflate = LayoutInflater.from(newChattingTabUI.f185436a).inflate(R.layout.bu, (ViewGroup) null);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/ui/NewChattingTabUI", "tryInitVasContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewInflate, "com/tencent/mm/ui/NewChattingTabUI", "tryInitVasContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ((ViewGroup) newChattingTabUI.f185436a.getWindow().getDecorView()).addView(viewInflate);
                }
                if (newChattingTabUI.k()) {
                    ((ca4.i0) ((ab0.u) bv4.n0.c(ab0.u.class))).da("ChattingUI", 3);
                    BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
                    if (baseChattingUIFragment != null && baseChattingUIFragment.isSupportNavigationSwipeBack()) {
                        newChattingTabUI.f185448m.getSwipeBackLayout().setEnableGesture(true);
                    }
                } else if (newChattingTabUI.f185453r) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.NewChattingTabUI", "[onResume] need exec this runnable!", null);
                    com.tencent.mm.sdk.platformtools.x3.l(newChattingTabUI.mStartChattingRunnable);
                    com.tencent.mm.sdk.platformtools.x3.h(newChattingTabUI.mStartChattingRunnable);
                    newChattingTabUI.f185453r = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeNormalJump", null);
                nc.a();
                if ("pushcontent_notification".equals(com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "nofification_type")) && !com.tencent.mm.sdk.platformtools.x8.K0(com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "Main_FromUserName"))) {
                    String strL = com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "Main_FromUserName");
                    int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "MainUI_User_Last_Msg_Type", 0);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI", "launch report, fromUserName = %s, msgType = %d" + strL + "" + iG, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10856, Integer.valueOf(iG), strL, 0);
                }
                String strL2 = com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "LauncherUI.Shortcut.LaunchType");
                if (strL2 != null) {
                    if (strL2.equals("launch_type_voip")) {
                        Intent intentPutExtra = new Intent().setClassName(this, "com.tencent.mm.ui.contact.VoipAddressUI").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip");
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intentPutExtra);
                        Collections.reverse(arrayList3);
                        str2 = "";
                        ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11034, 2, 0);
                    } else {
                        str2 = "";
                        if (strL2.equals("launch_type_voip_audio")) {
                            Intent intentPutExtra2 = new Intent().setClassName(this, "com.tencent.mm.ui.contact.VoipAddressUI").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip_audio");
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(intentPutExtra2);
                            Collections.reverse(arrayList4);
                            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            startActivity((Intent) arrayList4.get(0));
                            ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11034, 2, 1);
                        } else if (!strL2.equals("launch_type_scan_qrcode")) {
                            str = str2;
                            if (strL2.equals("launch_type_offline_wallet")) {
                                getIntent().putExtra("LauncherUI.Shortcut.LaunchType", str);
                                jv3 jv3Var = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "WalletOfflineEntranceUI", 3, jv3.class);
                                if (jv3Var != null) {
                                    jv3Var.f402705d = "launch_type_offline_wallet";
                                }
                                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
                                if (iIntValue == 0 || iIntValue == 1) {
                                    Intent className = new Intent().setClassName(this, "com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI");
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(className);
                                    Collections.reverse(arrayList5);
                                    ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    startActivity((Intent) arrayList5.get(0));
                                    ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                } else if (iIntValue == 8) {
                                    if (this.f185241s == null) {
                                        ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
                                        this.f185241s = new eg4.e();
                                    }
                                    ((eg4.e) this.f185241s).b(this);
                                }
                            } else if (strL2.equals("launch_type_my_qrcode")) {
                                getIntent().putExtra("LauncherUI.Shortcut.LaunchType", str);
                                jv3 jv3Var2 = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "SelfQRCodeUI", 3, jv3.class);
                                if (jv3Var2 != null) {
                                    jv3Var2.f402705d = "launch_type_my_qrcode";
                                }
                                Intent className2 = new Intent().setClassName(this, "com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI");
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(className2);
                                Collections.reverse(arrayList6);
                                ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                startActivity((Intent) arrayList6.get(0));
                                ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            }
                        } else if (com.tencent.mm.sdk.platformtools.i9.GlobalScan.k(this, null)) {
                            str = str2;
                            getIntent().putExtra("LauncherUI.Shortcut.LaunchType", str);
                            jv3 jv3Var3 = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "BaseScanUI", 3, jv3.class);
                            if (jv3Var3 != null) {
                                jv3Var3.f402705d = "launch_type_scan_qrcode";
                            }
                            Intent className3 = new Intent().setClassName(this, "com.tencent.mm.plugin.scanner.ui.BaseScanUI");
                            className3.putExtra("key_enable_multi_code", true);
                            className3.putExtra("key_scan_goods_enable_dynamic_wording", true);
                            className3.putExtra("key_enable_scan_code_product_merge", true);
                            className3.putExtra("key_scan_report_enter_scene", 14);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(className3);
                            Collections.reverse(arrayList7);
                            ie0.a.d(this, arrayList7.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            startActivity((Intent) arrayList7.get(0));
                            ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                    }
                    str = str2;
                } else {
                    str = "";
                }
                String strL3 = com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "LauncherUI.switch.tab");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strL3)) {
                    HomeUI homeUI3 = this.f185235m;
                    homeUI3.getMainTabUI().o(strL3);
                    if (strL3.equals("tab_find_friend")) {
                        homeUI3.getMainTabUI().h(2).getIntent().putExtra("LauncherUI.FindMore.HighLightPreference", getIntent().getStringExtra("LauncherUI.FindMore.HighLightPreference"));
                    }
                    getIntent().putExtra("LauncherUI.switch.tab", str);
                }
                getIntent().putExtra("LauncherUI.FindMore.HighLightPreference", str);
                if (com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "LauncherUI.From.Scaner.Shortcut", false) || this.f185240r) {
                    this.f185240r = false;
                    LauncherUI launcherUI = getInstance();
                    if (launcherUI != null) {
                        HomeUI homeUI4 = launcherUI.f185235m;
                        homeUI4.getClass();
                        rg0.j1.e().p();
                        yd ydVar = homeUI4.f185171t.f185349b;
                        ydVar.getClass();
                        jVar3.a(new oe(ydVar));
                        com.tencent.mm.sdk.platformtools.x3.h(homeUI4.P);
                    }
                    getIntent().putExtra("LauncherUI.From.Scaner.Shortcut", false);
                    getIntent().putExtra("LauncherUI.switch.tab", "tab_find_friend");
                }
                boolean zC = com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "LauncherUI.From.Biz.Shortcut", false);
                if (zC) {
                    action = com.tencent.mm.sdk.platformtools.c2.l(getIntent(), "LauncherUI.Shortcut.Username");
                } else {
                    zC = com.tencent.mm.sdk.platformtools.c2.c(getIntent(), "LauncherUI_From_Biz_Shortcut", false);
                    action = getIntent().getAction();
                }
                if (zC && !com.tencent.mm.sdk.platformtools.x8.K0(action)) {
                    String strG = qi1.c.g(action);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                        if (nt0.b2.H(strG)) {
                            if (bu0.z.j(strG)) {
                                ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                                if (bu0.z.f(strG)) {
                                    Intent intent2 = new Intent();
                                    intent2.setClassName(this, "com.tencent.mm.ui.bizchat.BizChatConversationUI");
                                    intent2.putExtra("Contact_User", strG);
                                    intent2.putExtra("biz_chat_from_scene", 9);
                                    intent2.addFlags(67108864);
                                    ArrayList arrayList8 = new ArrayList();
                                    arrayList8.add(intent2);
                                    Collections.reverse(arrayList8);
                                    ie0.a.d(this, arrayList8.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    startActivity((Intent) arrayList8.get(0));
                                    ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                } else {
                                    ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                                    if (bu0.z.i(strG)) {
                                        Intent intent3 = new Intent();
                                        intent3.setClassName(this, "com.tencent.mm.ui.conversation.EnterpriseConversationUI");
                                        intent3.putExtra("enterprise_biz_name", strG);
                                        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                                        intent3.putExtra("enterprise_biz_display_name", nt0.x1.c(strG));
                                        ArrayList arrayList9 = new ArrayList();
                                        arrayList9.add(intent3);
                                        Collections.reverse(arrayList9);
                                        ie0.a.d(this, arrayList9.toArray(), "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                        startActivity((Intent) arrayList9.get(0));
                                        ie0.a.f(this, "com/tencent/mm/ui/LauncherUI", "resumeNormalJump", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    } else if (bu0.z.k(strG)) {
                                        vj.o oVarB = bu0.z.b(strG);
                                        String strI0 = oVarB == null ? null : oVarB.I0();
                                        if (strI0 == null) {
                                            strI0 = str;
                                        }
                                        Intent intent4 = new Intent();
                                        intent4.putExtra("rawUrl", strI0);
                                        intent4.putExtra("useJs", true);
                                        intent4.putExtra("srcUsername", strG);
                                        intent4.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
                                        intent4.addFlags(67108864);
                                        oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent4, null);
                                    } else {
                                        LauncherUI launcherUI2 = getInstance();
                                        Bundle bundle = new Bundle();
                                        bundle.putInt("chat_from_scene", 3);
                                        launcherUI2.startChatting(strG, bundle, false);
                                    }
                                }
                            } else {
                                LauncherUI launcherUI3 = getInstance();
                                if (launcherUI3 != null) {
                                    launcherUI3.startChatting(strG, null, false);
                                }
                            }
                        }
                        getIntent().putExtra("LauncherUI_From_Biz_Shortcut", false);
                        getIntent().putExtra("LauncherUI.From.Biz.Shortcut", false);
                    }
                }
                this.f185239q = true;
            } else if (!C) {
                c7();
            }
        }
        ol.a.e(5);
        if (!C) {
            b7(false);
        }
        T6();
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallVisibilityUtil", "fixFloatBallIfNeed, try to fix", null);
            xVarDa.Y();
        } else {
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallVisibilityUtil", "fixFloatBallIfNeed, service is null", null);
        }
        ((mx2.i) bv4.n0.c(mx2.i.class)).X5();
        Map map = com.tencent.mm.plugin.base.stub.e0.f88312a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WXBizLogic", "checkWXBizEntry by LauncherUI", objArr);
        com.tencent.mm.plugin.base.stub.e0.f88318g = true;
        com.tencent.mm.plugin.base.stub.e0.f88319h = SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.base.stub.e0.d();
        ((IAccExptService) bv4.n0.c(IAccExptService.class)).checkEvilServiceStatus(this);
        if (rg0.j1.a()) {
            ((rd5.t0) rd5.t0.f344539d).g(new w7(this));
        }
        rg0.c2.b("LauncherUI");
        com.tencent.mm.app.g6.INSTANCE.h(f6.UNTIL_LAUNCHER_UI_ON_RESUME_END);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        BaseChattingUIFragment baseChattingUIFragment = this.chattingTabUI.f185448m;
        if (baseChattingUIFragment != null) {
            String strV = baseChattingUIFragment.f186525f.v();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "onSaveInstanceState:%s", strV);
                bundle.putString("last_restore_talker", strV);
            }
        }
        bundle.putBoolean("last_stay_chatting", getCurrentFragmet() != null);
        bundle.putInt("last_stay_tab", getCurrentTabIndex());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0031  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.o2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSettle(boolean r4, int r5, boolean r6) {
        /*
            r3 = this;
            boolean r0 = r3.f185238p
            if (r0 == 0) goto L3c
            com.tencent.mm.ui.NewChattingTabUI r0 = r3.chattingTabUI
            boolean r1 = r0.n()
            if (r1 != 0) goto Ld
            goto L31
        Ld:
            if (r4 == 0) goto L2f
            com.tencent.mm.ui.d8 r1 = r0.f185437b
            com.tencent.mm.ui.HomeUI r1 = (com.tencent.mm.ui.HomeUI) r1
            com.tencent.mm.ui.MainTabUI r1 = r1.f185171t
            java.util.HashMap r1 = r1.f185362o
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            com.tencent.mm.ui.conversation.MainUI r1 = (com.tencent.mm.ui.conversation.MainUI) r1
            if (r1 == 0) goto L2f
            com.tencent.mm.ui.conversation.r3 r1 = r1.f194440v
            if (r1 == 0) goto L2f
            com.tencent.mm.ui.conversation.y2 r1 = r1.W
            r2 = 170(0xaa, float:2.38E-43)
            r1.b(r2)
        L2f:
            if (r6 != 0) goto L33
        L31:
            r0 = 1
            goto L37
        L33:
            boolean r0 = r0.a(r4, r5)
        L37:
            if (r0 != 0) goto L3c
            super.onSettle(r4, r5, r6)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.LauncherUI.onSettle(boolean, int, boolean):void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Ia();
        }
        if (((h94.z) bv4.n0.c(h94.z.class)) != null) {
            h94.y yVar = (h94.y) bv4.n0.c(h94.y.class);
            if (yVar != null) {
                v94.y yVar2 = (v94.y) yVar;
                com.tencent.mm.sdk.platformtools.q3 q3VarAa = yVar2.aa();
                Message messageObtainMessage = yVar2.aa().obtainMessage();
                messageObtainMessage.what = 1003;
                q3VarAa.sendMessage(messageObtainMessage);
            }
            new TopStoryLauncherStartEvent().e();
        }
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "onStop %s", Integer.valueOf(hashCode()));
        ol.a.a(512);
        ol.a.f320391w = false;
        boolean zY = oj.y();
        HomeUI homeUI = this.f185235m;
        if (zY) {
            if (homeUI != null) {
                homeUI.i();
            }
            this.chattingTabUI.h();
        }
        homeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "doOnStop!!", null);
        if (!(nt0.n8.f314346b == null)) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
        }
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        nt0.cc.f314154a.o("showprivacypolicy", homeUI.T);
        super.onStop();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.o2
    public void onSwipe(float f16) {
        boolean z16;
        if (this.f185238p) {
            NewChattingTabUI newChattingTabUI = this.chattingTabUI;
            d8 d8Var = newChattingTabUI.f185437b;
            if (newChattingTabUI.n()) {
                if (f16 == 0.0f && !newChattingTabUI.f185446k) {
                    newChattingTabUI.q(0);
                    ImageView imageView = (ImageView) newChattingTabUI.f185436a.getWindow().getDecorView().findViewById(R.id.l3_);
                    if (imageView != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onSwipe] prepareView GONE no cache!", null);
                        imageView.setVisibility(8);
                        imageView.setImageDrawable(null);
                    }
                    Animation animation = newChattingTabUI.f185454s;
                    if (animation != null) {
                        animation.cancel();
                    }
                } else if (f16 == 1.0f && !newChattingTabUI.f185446k && !newChattingTabUI.f185448m.n0()) {
                    ImageView imageView2 = (ImageView) newChattingTabUI.f185436a.getWindow().getDecorView().findViewById(R.id.l3_);
                    if (imageView2 != null && imageView2.getVisibility() == 0 && imageView2.getTag() != null) {
                        View view = (View) imageView2.getTag();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/NewChattingTabUI", "onSwipe", "(F)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/ui/NewChattingTabUI", "onSwipe", "(F)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onSwipe] prepareView GONE", null);
                        imageView2.setVisibility(8);
                    }
                    if (newChattingTabUI.f185448m.getContentView() == null || newChattingTabUI.f185448m.getContentView().getX() > 0.0f) {
                        newChattingTabUI.q(0);
                    } else {
                        newChattingTabUI.q(8);
                    }
                }
                if (((HomeUI) d8Var).f185167p == HomeUI.ActivityStatus.ACTIVITY_RESUME) {
                    z16 = true;
                } else if (Float.compare(1.0f, f16) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onSwipe] return! consumedSuperCall:%s", Boolean.FALSE);
                    z16 = false;
                } else {
                    z16 = false;
                }
                MMFragmentActivity mMFragmentActivity = newChattingTabUI.f185436a;
                if (mMFragmentActivity != null) {
                    View viewFindViewById = mMFragmentActivity.findViewById(R.id.huh);
                    ImageView imageView3 = (ImageView) newChattingTabUI.f185436a.findViewById(R.id.l3_);
                    if (imageView3 != null && imageView3.getVisibility() == 8 && imageView3.getDrawable() != null && !newChattingTabUI.f185446k && f16 != 1.0f && f16 != 0.0f) {
                        imageView3.setVisibility(0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onSwipe] !1 && !0 prepareView VISIBLE", null);
                        newChattingTabUI.q(8);
                    }
                    if (Float.compare(1.0f, f16) <= 0) {
                        com.tencent.mm.ui.tools.f4.c(viewFindViewById, 0.0f, 0.0f);
                        if (imageView3 != null && imageView3.getDrawable() != null) {
                            com.tencent.mm.ui.tools.f4.c(imageView3, 0.0f, 0.0f);
                        }
                    } else if (imageView3 != null && imageView3.getDrawable() != null) {
                        com.tencent.mm.ui.tools.f4.c(imageView3, (imageView3.getWidth() / 2.5f) * (1.0f - f16) * (-1.0f), 0.0f);
                    } else if (viewFindViewById != null) {
                        com.tencent.mm.ui.tools.f4.c(viewFindViewById, (viewFindViewById.getWidth() / 2.5f) * (1.0f - f16) * (-1.0f), 0.0f);
                    }
                }
            } else {
                z16 = true;
            }
            if (z16) {
                return;
            }
            super.onSwipe(f16);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        ActionMode actionModeG;
        NewChattingTabUI newChattingTabUI = this.chattingTabUI;
        BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
        if (baseChattingUIFragment == null || baseChattingUIFragment.f0() == null || !((ChattingUIFragment) newChattingTabUI.f185448m).isSupportNavigationSwipeBack() || eo.h.b(22) || (actionModeG = newChattingTabUI.f185448m.f0().f196435z0.g(callback)) == null) {
            actionModeG = null;
        }
        return actionModeG == null ? super.onWindowStartingActionMode(callback) : actionModeG;
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        if (intent != null && intent.getComponent() != null) {
            com.tencent.mm.ui.tools.wb.f197498a.a(intent.getComponent().getClassName());
        }
        super.startActivityForResult(intent, i16, bundle);
    }

    public void startChatting(String str, Bundle bundle, boolean z16) {
        HomeUI homeUI = this.f185235m;
        homeUI.getClass();
        if (nt0.w1.I().booleanValue() && !HomeUI.Z.booleanValue()) {
            HomeUI.f185149a0.booleanValue();
        }
        boolean zY = oj.y();
        MainTabUI mainTabUI = homeUI.f185171t;
        if (zY) {
            mainTabUI.f185356i = Boolean.TRUE;
        } else {
            MainUI mainUI = (MainUI) mainTabUI.f185362o.get(0);
            ViewGroup viewGroup = (ViewGroup) mainTabUI.f185348a.findViewById(R.id.huh);
            boolean z17 = (oj.s0() && (oj.Q() || oj.R() || oj.y() || oj.d0())) || oj.Y() || oj.t0();
            if (viewGroup != null && !z17) {
                viewGroup.setImportantForAccessibility(4);
            }
            if (mainUI != null) {
                mainUI.onHiddenChanged(true);
            }
            ab0.u uVar = (ab0.u) bv4.n0.c(ab0.u.class);
            int i16 = mainTabUI.f185352e;
            ca4.i0 i0Var = (ca4.i0) uVar;
            i0Var.getClass();
            String str2 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : "MoreTabUI" : "FindMoreFriendUI" : "AddressUI" : "MainUI";
            if (str2 != null) {
                i0Var.da(str2, 4);
            }
            MainUI mainUI2 = (MainUI) mainTabUI.f185362o.get(0);
            if (mainUI2 != null) {
                mainUI2.X();
            }
            yd ydVar = mainTabUI.f185349b;
            ydVar.getClass();
            ol.j.f320412g.a(new oe(ydVar));
            mainTabUI.f185361n = true;
        }
        this.chattingTabUI.r(str, bundle, z16);
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.addAll(super.importUIComponents());
        ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).aa(this, hashSet);
        hashSet.add(dw4.j0.class);
        hashSet.add(dw4.a0.class);
        hashSet.add(dw4.n.class);
        hashSet.add(dw4.m.class);
        ((ja0.k0) bv4.n0.c(ja0.k0.class)).getClass();
        hashSet.add(j64.e.class);
        hashSet.add(o80.b.class);
        hashSet.add(r75.w0.class);
        hashSet.add(r35.e.class);
        hashSet.add(dw4.n0.class);
    }
}
