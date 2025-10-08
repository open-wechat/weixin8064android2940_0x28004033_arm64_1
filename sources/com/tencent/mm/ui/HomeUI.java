package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.autogen.events.MuteModePlayChangeEvent;
import com.tencent.mm.autogen.events.NotifyMulitTaskIconShowEvent;
import com.tencent.mm.autogen.events.UpdateMainActionBarViewEvent;
import com.tencent.mm.autogen.mmdata.rpt.SightAutoDownloadAndPlaySettingStruct;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.account.ui.MMFBAuthUI;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.pluginsdk.ui.chat.ChattingUILayout;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalBounceLogSwitch;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.conversation.MainUI;
import com.tencent.mm.ui.tools.TestTimeForChatting;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import dl.xz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.f96;

@tw4.a(3)
/* loaded from: classes9.dex */
public class HomeUI implements d8, f8, e8, y34.a {
    public static Boolean Z;

    /* renamed from: a0 */
    public static Boolean f185149a0;

    /* renamed from: b0 */
    public static boolean f185150b0;
    public View A;
    public View B;
    public ImageView C;
    public View D;
    public ImageView E;
    public MenuItem F;
    public MenuItem G;
    public View K;
    public final IListener L;
    public final IListener M;
    public final IListener N;
    public final MessageQueue.IdleHandler O;
    public final Runnable P;
    public int Q;
    public long R;
    public final LinkedList S;
    public final r53.o3 T;
    public long U;
    public long V;
    public long W;
    public long X;
    public long Y;

    /* renamed from: c */
    public androidx.appcompat.app.b f185154c;

    /* renamed from: d */
    public View f185155d;

    /* renamed from: e */
    public TextView f185156e;

    /* renamed from: f */
    public WeImageView f185157f;

    /* renamed from: h */
    public String f185159h;

    /* renamed from: i */
    public String f185160i;

    /* renamed from: j */
    public String f185161j;

    /* renamed from: k */
    public hg f185162k;

    /* renamed from: q */
    public MMFragmentActivity f185168q;

    /* renamed from: r */
    public c8 f185169r;

    /* renamed from: s */
    public f7 f185170s;

    /* renamed from: x */
    public PlusActionView f185175x;

    /* renamed from: y */
    public View f185176y;

    /* renamed from: z */
    public ImageView f185177z;

    /* renamed from: a */
    public boolean f185152a = false;

    /* renamed from: b */
    public boolean f185153b = false;

    /* renamed from: g */
    public boolean f185158g = false;

    /* renamed from: l */
    public boolean f185163l = true;

    /* renamed from: m */
    public int f185164m = 0;

    /* renamed from: n */
    public int f185165n = 0;

    /* renamed from: o */
    public int f185166o = 0;

    /* renamed from: p */
    public ActivityStatus f185167p = ActivityStatus.ACTIVITY_CREATE;

    /* renamed from: t */
    public final MainTabUI f185171t = new MainTabUI();

    /* renamed from: u */
    public boolean f185172u = false;

    /* renamed from: v */
    public final View.OnLayoutChangeListener f185173v = new View.OnLayoutChangeListener(this) { // from class: com.tencent.mm.ui.HomeUI.7
        public AnonymousClass7(HomeUI this) {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        }
    };

    /* renamed from: w */
    public final boolean f185174w = com.tencent.mm.sdk.platformtools.k2.j();
    public boolean H = true;
    public int I = 0;

    /* renamed from: J */
    public long f185151J = 0;

    /* renamed from: com.tencent.mm.ui.HomeUI$1 */
    class AnonymousClass1 implements wd {
        public AnonymousClass1() {
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$10 */
    /* loaded from: classes7.dex */
    class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16;
            HomeUI homeUI = HomeUI.this;
            Boolean bool = HomeUI.Z;
            homeUI.getClass();
            ((rd5.t0) rd5.t0.f344539d).p(new Runnable(homeUI) { // from class: com.tencent.mm.ui.HomeUI.11
                public AnonymousClass11(HomeUI homeUI2) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    int iO = is4.a.o(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - com.tencent.mm.sdk.platformtools.r4.G().p("font_size_report_time", 0L) > 604800000) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14239, Integer.valueOf(iO));
                        com.tencent.mm.sdk.platformtools.r4.G().y("font_size_report_time", jCurrentTimeMillis);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "using font size kvReport logID:%d , usingFontSize: %d", 14239, Integer.valueOf(iO));
                    }
                }
            });
            HomeUI homeUI2 = HomeUI.this;
            homeUI2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getLong("dark_mode_status", 0L) > 86400000) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i17 = oj.F() ? oj.I() ? 1 : 2 : 0;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(18893, 1, Integer.valueOf(oj.C() ? 1 : 0), 2, Integer.valueOf(i17), Integer.valueOf(oj.F() ? 1 : 0));
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putLong("dark_mode_status", jCurrentTimeMillis);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                MMFragmentActivity mMFragmentActivity = homeUI2.f185168q;
                if (mMFragmentActivity == null) {
                    i16 = 0;
                    g0Var.c(18893, 3, Integer.valueOf(i16), 2, Integer.valueOf(i17), Integer.valueOf(oj.F() ? 1 : 0));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                } else {
                    int i18 = mMFragmentActivity.getBaseContext().getResources().getConfiguration().uiMode & 48;
                    if (i18 != 16) {
                        if (i18 == 32) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test isSystemDarkMode darkmode", null);
                            i16 = 1;
                        }
                        g0Var.c(18893, 3, Integer.valueOf(i16), 2, Integer.valueOf(i17), Integer.valueOf(oj.F() ? 1 : 0));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test isSystemDarkMode not darkmode", null);
                    }
                    i16 = 0;
                    g0Var.c(18893, 3, Integer.valueOf(i16), 2, Integer.valueOf(i17), Integer.valueOf(oj.F() ? 1 : 0));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s , action: %s, isDark:%s", 18893, 1, Boolean.valueOf(oj.C()));
                }
            }
            if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_follow_system_need_report", false)) {
                Object[] objArr = new Object[4];
                objArr[0] = 18893;
                objArr[1] = 4;
                objArr[2] = Integer.valueOf(oj.C() ? 1 : 0);
                objArr[3] = Integer.valueOf(oj.I() ? 1 : 2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "dark mode kvReport logID:%s, action:%s, dark:%s, mode:%s", objArr);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr2 = new Object[5];
                objArr2[0] = 4;
                objArr2[1] = Integer.valueOf(oj.C() ? 1 : 0);
                objArr2[2] = 2;
                objArr2[3] = Integer.valueOf(oj.I() ? 1 : 2);
                objArr2[4] = Integer.valueOf(oj.F() ? 1 : 0);
                g0Var2.c(18893, objArr2);
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system_need_report", false);
            }
            if (oj.C() && !oj.L()) {
                if (!js4.j.f284047a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMUIModeManager", "dark mode used: %s", Boolean.TRUE);
                    com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_used", true);
                    js4.j.f284047a = true;
                }
                if (oj.I()) {
                    HomeUI homeUI3 = HomeUI.this;
                    homeUI3.getClass();
                    if (!com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_notice_dialog", false)) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(homeUI3.f185168q);
                        r1Var.g(homeUI3.f185168q.getResources().getString(R.string.bn1));
                        r1Var.m(R.string.vi);
                        r1Var.l(new com.tencent.mm.ui.widget.dialog.t1(homeUI3) { // from class: com.tencent.mm.ui.HomeUI.12
                            public AnonymousClass12(HomeUI homeUI32) {
                            }

                            @Override // com.tencent.mm.ui.widget.dialog.t1
                            public void a(boolean z16, String str2) {
                            }
                        });
                        r1Var.o();
                        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_notice_dialog", true);
                    }
                }
            }
            HomeUI homeUI4 = HomeUI.this;
            homeUI4.getClass();
            if (com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("caremode_setting_succeed", false)) {
                homeUI4.getMainTabUI().a(3);
                Intent intent = new Intent();
                intent.setClassName(homeUI4.f185168q, "com.tencent.mm.plugin.setting.ui.setting.SettingsUI");
                intent.putExtra("jumptocare", true);
                VASActivity.Companion.getClass();
                intent.putExtra(VASActivity.KEY_VAS_START_MODE, 0);
                MMFragmentActivity mMFragmentActivity2 = homeUI4.f185168q;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(mMFragmentActivity2, arrayList.toArray(), "com/tencent/mm/ui/HomeUI", "showCareModeNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMFragmentActivity2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(mMFragmentActivity2, "com/tencent/mm/ui/HomeUI", "showCareModeNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            com.tencent.mm.sdk.platformtools.x8.n1(Boolean.valueOf(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_NOTICE_BOOLEAN, false)));
            js4.d.b();
            int i19 = js4.d.a().getInt("care_mode_font_size", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCareModeManager", "getCareModeFontSize:%s", Integer.valueOf(i19));
            int iB = hp3.e.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            boolean z16 = js4.d.a().getBoolean("care_mode_change", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCareModeManager", "getCareModeChange:%s", Boolean.valueOf(z16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "careModeChange:%s, careModeFontSize:%s, currentIndex:%s", Boolean.valueOf(z16), Integer.valueOf(i19), Integer.valueOf(iB));
            if (z16) {
                js4.d.i(false);
                if (js4.d.b()) {
                    boolean z17 = js4.d.e() && iB < 5;
                    i90.m0 m0VarMa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma();
                    i90.m0 m0Var = i90.m0.f268528e;
                    boolean z18 = m0VarMa == m0Var && ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya() != m0Var;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "MMCareMode updateHearingAid = %b, updateLargeFont = %b", Boolean.valueOf(z18), Boolean.valueOf(z17));
                    if (z17 || z18) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        if (!z17) {
                            r1Var2.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n77));
                        } else if (z18) {
                            r1Var2.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n76));
                        } else {
                            r1Var2.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n75));
                        }
                        r1Var2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n73));
                        r1Var2.j(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.b6w));
                        r1Var2.l(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.ui.HomeUI.13

                            /* renamed from: a */
                            public final /* synthetic */ boolean f185184a;

                            /* renamed from: b */
                            public final /* synthetic */ boolean f185185b;

                            public AnonymousClass13(boolean z172, boolean z182) {
                                z = z172;
                                z = z182;
                            }

                            @Override // com.tencent.mm.ui.widget.dialog.t1
                            public void a(boolean z19, String str2) {
                                if (z19) {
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
                                    Intent intent2 = new Intent();
                                    intent2.putExtra("Intro_Need_Clear_Top ", true);
                                    ((com.tencent.mm.app.p7) hp3.g.b()).d(intent2, HomeUI.this.f185168q);
                                }
                            }
                        });
                        r1Var2.o();
                    }
                } else {
                    if (i19 > 0 && js4.d.e()) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var3 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        r1Var3.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n74));
                        r1Var3.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.n73));
                        r1Var3.j(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.b6w));
                        r1Var3.i(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.ui.HomeUI.14
                            public AnonymousClass14() {
                            }

                            @Override // com.tencent.mm.ui.widget.dialog.t1
                            public void a(boolean z19, String str2) {
                                if (z19) {
                                    return;
                                }
                                js4.b.g(js4.b.d(com.tencent.mm.sdk.platformtools.a3.f181960a));
                                js4.d.j(0);
                                js4.d.k(false);
                                Intent intent2 = new Intent();
                                intent2.putExtra("Intro_Need_Clear_Top ", true);
                                ((com.tencent.mm.app.p7) hp3.g.b()).d(intent2, HomeUI.this.f185168q);
                            }
                        });
                        r1Var3.o();
                    }
                }
            }
            if (js4.d.d()) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_STATE_BOOLEAN_SYNC, Boolean.FALSE);
                js4.d.n(true);
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$11 */
    /* loaded from: classes4.dex */
    class AnonymousClass11 implements Runnable {
        public AnonymousClass11(HomeUI homeUI2) {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iO = is4.a.o(com.tencent.mm.sdk.platformtools.a3.f181960a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - com.tencent.mm.sdk.platformtools.r4.G().p("font_size_report_time", 0L) > 604800000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14239, Integer.valueOf(iO));
                com.tencent.mm.sdk.platformtools.r4.G().y("font_size_report_time", jCurrentTimeMillis);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "using font size kvReport logID:%d , usingFontSize: %d", 14239, Integer.valueOf(iO));
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$12 */
    /* loaded from: classes7.dex */
    class AnonymousClass12 implements com.tencent.mm.ui.widget.dialog.t1 {
        public AnonymousClass12(HomeUI homeUI32) {
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z16, String str2) {
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$13 */
    /* loaded from: classes7.dex */
    class AnonymousClass13 implements com.tencent.mm.ui.widget.dialog.t1 {

        /* renamed from: a */
        public final /* synthetic */ boolean f185184a;

        /* renamed from: b */
        public final /* synthetic */ boolean f185185b;

        public AnonymousClass13(boolean z172, boolean z182) {
            z = z172;
            z = z182;
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z19, String str2) {
            if (z19) {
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
                Intent intent2 = new Intent();
                intent2.putExtra("Intro_Need_Clear_Top ", true);
                ((com.tencent.mm.app.p7) hp3.g.b()).d(intent2, HomeUI.this.f185168q);
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$14 */
    /* loaded from: classes7.dex */
    class AnonymousClass14 implements com.tencent.mm.ui.widget.dialog.t1 {
        public AnonymousClass14() {
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z19, String str2) {
            if (z19) {
                return;
            }
            js4.b.g(js4.b.d(com.tencent.mm.sdk.platformtools.a3.f181960a));
            js4.d.j(0);
            js4.d.k(false);
            Intent intent2 = new Intent();
            intent2.putExtra("Intro_Need_Clear_Top ", true);
            ((com.tencent.mm.app.p7) hp3.g.b()).d(intent2, HomeUI.this.f185168q);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$16 */
    /* loaded from: classes.dex */
    class AnonymousClass16 implements View.OnLongClickListener {
        public AnonymousClass16() {
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x004d  */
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
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$17 */
    class AnonymousClass17 implements View.OnClickListener {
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
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$18 */
    class AnonymousClass18 implements Runnable {
        public AnonymousClass18() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeUI.this.f185168q.supportInvalidateOptionsMenu();
        }

        public String toString() {
            return super.toString() + "|supportInvalidateOptionsMenu";
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$19 */
    class AnonymousClass19 implements Runnable {
        public AnonymousClass19() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Boolean bool = HomeUI.Z;
            HomeUI.this.s(false);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$2 */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeUI homeUI = HomeUI.this;
            Boolean bool = HomeUI.Z;
            homeUI.getClass();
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
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$20 */
    public class AnonymousClass20 extends IListener<DynamicConfigUpdatedEvent> {

        /* renamed from: com.tencent.mm.ui.HomeUI$20$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HomeUI homeUI = HomeUI.this;
                Boolean bool = HomeUI.Z;
                homeUI.s(true);
            }

            public String toString() {
                return super.toString() + "|updatePlusMenuNewTips";
            }
        }

        public AnonymousClass20(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -443124368;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            HomeUI homeUI = HomeUI.this;
            View view = homeUI.f185176y;
            if (view != null) {
                view.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.20.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        HomeUI homeUI2 = HomeUI.this;
                        Boolean bool = HomeUI.Z;
                        homeUI2.s(true);
                    }

                    public String toString() {
                        return super.toString() + "|updatePlusMenuNewTips";
                    }
                });
            }
            yd ydVar = homeUI.f185171t.f185349b;
            ydVar.getClass();
            ol.j.f320412g.a(new ne(ydVar));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$21 */
    public class AnonymousClass21 extends IListener<NotifyMulitTaskIconShowEvent> {

        /* renamed from: com.tencent.mm.ui.HomeUI$21$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ NotifyMulitTaskIconShowEvent f185196d;

            public AnonymousClass1(NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent) {
                notifyMulitTaskIconShowEvent = notifyMulitTaskIconShowEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                HomeUI homeUI = HomeUI.this;
                boolean z16 = notifyMulitTaskIconShowEvent.f51894g.f214165a;
                Boolean bool = HomeUI.Z;
                homeUI.h(z16);
            }

            public String toString() {
                return super.toString() + "|updateMultiTaskIcon";
            }
        }

        public AnonymousClass21(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 871897161;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent = (NotifyMulitTaskIconShowEvent) iEvent;
            TextView textView = HomeUI.this.f185156e;
            if (textView == null) {
                return false;
            }
            textView.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.21.1

                /* renamed from: d */
                public final /* synthetic */ NotifyMulitTaskIconShowEvent f185196d;

                public AnonymousClass1(NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent2) {
                    notifyMulitTaskIconShowEvent = notifyMulitTaskIconShowEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    HomeUI homeUI = HomeUI.this;
                    boolean z16 = notifyMulitTaskIconShowEvent.f51894g.f214165a;
                    Boolean bool = HomeUI.Z;
                    homeUI.h(z16);
                }

                public String toString() {
                    return super.toString() + "|updateMultiTaskIcon";
                }
            });
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$22 */
    public class AnonymousClass22 extends IListener<MuteModePlayChangeEvent> {
        public AnonymousClass22(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2077291978;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MuteModePlayChangeEvent muteModePlayChangeEvent = (MuteModePlayChangeEvent) iEvent;
            if (muteModePlayChangeEvent instanceof MuteModePlayChangeEvent) {
                boolean z16 = muteModePlayChangeEvent.f51859g.f213420a;
                boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                boolean z17 = js4.d.b() && js4.d.g();
                HomeUI homeUI = HomeUI.this;
                WeImageView weImageView = homeUI.f185157f;
                if (weImageView != null && !zIsTeenMode && z17 && homeUI.f185171t.f185352e == 0) {
                    weImageView.setVisibility(z16 ? 8 : 0);
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$23 */
    /* loaded from: classes3.dex */
    class AnonymousClass23 implements Runnable {
        public AnonymousClass23(HomeUI homeUI) {
        }

        @Override // java.lang.Runnable
        public void run() {
            new CheckLanguageChangeEvent().e();
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$24 */
    public class AnonymousClass24 implements MessageQueue.IdleHandler {

        /* renamed from: com.tencent.mm.ui.HomeUI$24$1 */
        class AnonymousClass1 implements nt0.y9 {
            public AnonymousClass1(AnonymousClass24 anonymousClass24) {
            }

            @Override // nt0.y9
            public void a(com.tencent.mm.network.s sVar) {
            }
        }

        /* renamed from: com.tencent.mm.ui.HomeUI$24$2 */
        /* loaded from: classes8.dex */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2(AnonymousClass24 anonymousClass24) {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.tencent.mm.plugin.report.service.c0.c();
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "loadFilesToReport error message : " + th6.getMessage(), null);
                }
            }
        }

        public AnonymousClass24() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) nt0.n8.b().q().l(15, null)) == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "not init finish , do not post sync task", null);
                return false;
            }
            String strA = nt0.l8.f314322c.a("login_user_name", "");
            if (nt0.n8.h() || !strA.equals("")) {
                nt0.n8.e().g(new nt0.z9(new nt0.y9(this) { // from class: com.tencent.mm.ui.HomeUI.24.1
                    public AnonymousClass1(AnonymousClass24 this) {
                    }

                    @Override // nt0.y9
                    public void a(com.tencent.mm.network.s sVar) {
                    }
                }, "launch normal"));
            }
            ot4.d.b(new com.tencent.mm.booter.c3(new com.tencent.mm.booter.d3(HomeUI.this.f185168q)), "StartupReport_report");
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("mm_proc_startup", 0);
            com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("mm_proc_startup");
            com.tencent.mm.sdk.platformtools.r4.U(sharedPreferences, r4VarM);
            String[] strArrSplit = r4VarM.getString("startup_info", "").split("=");
            if (strArrSplit != null && strArrSplit.length > 0) {
                com.tencent.mm.booter.o2 o2Var = new com.tencent.mm.booter.o2();
                if (o2Var.a(strArrSplit[strArrSplit.length - 1])) {
                    o2Var.f60635e = Process.myPid();
                    strArrSplit[strArrSplit.length - 1] = o2Var.toString();
                }
            }
            int iMyPid = Process.myPid();
            int iI1 = (int) com.tencent.mm.sdk.platformtools.x8.i1();
            String strB = com.tencent.mm.booter.p2.b(strArrSplit);
            String str = String.format("%d,%d,%d,%d,%d", 2, 1, Integer.valueOf(iMyPid), Integer.valueOf(iI1), 0);
            if (strB.length() > 0) {
                str = strB + "=" + str;
            }
            r4VarM.putString("startup_info", str);
            HomeUI.this.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable(this) { // from class: com.tencent.mm.ui.HomeUI.24.2
                public AnonymousClass2(AnonymousClass24 this) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.tencent.mm.plugin.report.service.c0.c();
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "loadFilesToReport error message : " + th6.getMessage(), null);
                    }
                }
            });
            Looper.myQueue().removeIdleHandler(HomeUI.this.O);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$25 */
    /* loaded from: classes.dex */
    public class AnonymousClass25 implements Runnable {
        public AnonymousClass25() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((zm3.e) bv4.n0.c(zm3.e.class)).getClass();
            int iJ = gp.b.j();
            if (iJ != 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27693, Integer.valueOf(iJ), 14);
            }
            HomeUI homeUI = HomeUI.this;
            if ((!gp.b.g(homeUI.f185168q) || gp.b.v(homeUI.f185168q)) && !gp.b.c(homeUI.f185168q, true)) {
                Intent intent = new Intent();
                intent.putExtra("BaseScanUI_select_scan_mode", 1);
                intent.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 0);
                intent.putExtra("key_enable_multi_code", true);
                intent.putExtra("key_scan_goods_enable_dynamic_wording", true);
                intent.putExtra("key_enable_scan_code_product_merge", true);
                intent.putExtra("key_scan_report_enter_scene", 14);
                intent.setFlags(65536);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11409, new Object[0]);
                oq4.l.j(homeUI.f185168q, "scanner", ".ui.BaseScanUI", intent, null);
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$26 */
    class AnonymousClass26 implements View.OnClickListener {
        public AnonymousClass26() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/HomeUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.plugin.multitask.m0 m0VarMa = ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).ma();
            Boolean bool = Boolean.FALSE;
            m0VarMa.j(bool, bool);
            ((MultiTaskUIC) ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(HomeUI.this.f185168q)).c4(true, 2);
            ie0.a.h(this, "com/tencent/mm/ui/HomeUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$27 */
    class AnonymousClass27 implements View.OnClickListener {
        public AnonymousClass27() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/HomeUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            new p55.w(HomeUI.this.f185168q).show();
            ie0.a.h(this, "com/tencent/mm/ui/HomeUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$28 */
    /* loaded from: classes.dex */
    class AnonymousClass28 implements View.OnClickListener {
        public AnonymousClass28() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/HomeUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            HomeUI homeUI = HomeUI.this;
            if (jElapsedRealtime - homeUI.R < 300) {
                Iterator it = homeUI.S.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
            homeUI.R = SystemClock.elapsedRealtime();
            ie0.a.h(this, "com/tencent/mm/ui/HomeUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$29 */
    class AnonymousClass29 implements DialogInterface.OnClickListener {
        public AnonymousClass29() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Boolean bool = HomeUI.Z;
            HomeUI.this.q();
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$3 */
    class AnonymousClass3 implements ol.l {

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

        public AnonymousClass3(HomeUI homeUI) {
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
                });
            }
            ol.j jVar = ol.j.f320412g;
            synchronized (jVar) {
                if (jVar.f320414b) {
                    jVar.f320414b = false;
                    jVar.b();
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$30 */
    class AnonymousClass30 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ int f185205d;

        public AnonymousClass30(int i16) {
            i = i16;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            try {
                com.tencent.mm.sdk.platformtools.w4.C(HomeUI.this.f185168q, i);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.HomeUI", e16, "", new Object[0]);
            }
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$31 */
    class AnonymousClass31 implements DialogInterface.OnClickListener {
        public AnonymousClass31() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Boolean bool = HomeUI.Z;
            HomeUI.this.q();
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$32 */
    /* loaded from: classes.dex */
    class AnonymousClass32 implements Runnable {
        public AnonymousClass32(HomeUI homeUI) {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tencent.mm.storage.r2 r2VarQ;
            if (!rg0.j1.a() || (r2VarQ = nt0.n8.b().q()) == null) {
                return;
            }
            r2VarQ.i(true);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$33 */
    class AnonymousClass33 implements Runnable {
        public AnonymousClass33() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeUI homeUI = HomeUI.this;
            String string = homeUI.f185168q.getString(R.string.fr0, com.tencent.mm.sdk.platformtools.k2.d());
            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_NEED_CONFIRM_BOOLEAN_SYNC, false)) {
                HomeUI.e(homeUI, string, 22723, homeUI.f185168q.getString(R.string.fr2, com.tencent.mm.sdk.platformtools.k2.d()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "needconfirm false", null);
                Bundle bundle = new Bundle();
                bundle.putString("close_dialog_msg", homeUI.f185159h);
                bundle.putString("close_dialog_cancel", homeUI.f185161j);
                bundle.putString("close_dialog_ok", homeUI.f185160i);
                bundle.putBoolean("close_dialog_ok_close", false);
                HomeUI.d(homeUI, string, 22723, bundle);
            }
            tw4.f.f(homeUI.f185168q);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$34 */
    /* loaded from: classes.dex */
    class AnonymousClass34 implements DialogInterface.OnClickListener {
        public AnonymousClass34() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
            ((g70.f) jVar).getClass();
            pp4.u.g(mMFragmentActivity);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$35 */
    class AnonymousClass35 implements DialogInterface.OnClickListener {
        public AnonymousClass35(HomeUI homeUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$36 */
    /* loaded from: classes.dex */
    class AnonymousClass36 implements DialogInterface.OnClickListener {
        public AnonymousClass36() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
            ((g70.f) jVar).getClass();
            pp4.u.g(mMFragmentActivity);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$37 */
    /* loaded from: classes.dex */
    class AnonymousClass37 implements DialogInterface.OnClickListener {
        public AnonymousClass37() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            MMFragmentActivity mMFragmentActivity = HomeUI.this.f185168q;
            ((g70.f) jVar).getClass();
            pp4.u.g(mMFragmentActivity);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$38 */
    public class AnonymousClass38 implements r53.o3 {
        public AnonymousClass38() {
        }

        @Override // r53.o3
        public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (!(str == null ? "" : str).equals("showprivacypolicy") || map == null) {
                return;
            }
            String str2 = (String) map.get(".sysmsg.showprivacypolicy.device_id");
            String str3 = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_content");
            HomeUI homeUI = HomeUI.this;
            homeUI.f185159h = str3;
            homeUI.f185160i = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_ok");
            homeUI.f185161j = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_cancel");
            boolean zEquals = "yes".equals(map.get(".sysmsg.showprivacypolicy.needbirthday"));
            boolean zEquals2 = "yes".equals(map.get(".sysmsg.showprivacypolicy.needopenplatform"));
            boolean zEquals3 = "yes".equals(map.get(".sysmsg.showprivacypolicy.needconfirm"));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_BIRTHDAY_BOOLEAN_SYNC, Boolean.valueOf(zEquals));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_OPENPLATFORM_BOOLEAN_SYNC, Boolean.valueOf(zEquals2));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_CONFIRM_BOOLEAN_SYNC, Boolean.valueOf(zEquals3));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "showprivacypolicy onNewXmlReceived, doubleCheckContent:%s, doubleCheckOk:%s, doubleCheckCancel:%s, needBirthday:%s, needOpenPlatform:%s, needConfirm:%s", homeUI.f185159h, homeUI.f185160i, homeUI.f185161j, Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(zEquals3));
            if (!vc5.h.f380943a.a(str2, vn.w0.k(), "showprivacypolicy", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "device id not match", null);
                return;
            }
            String string = rg0.j1.u().d().l(274436, "").toString();
            String string2 = homeUI.f185168q.getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), string, "login", 1, Integer.valueOf(zEquals2 ? 1 : 0));
            if (cv0.c.f(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "eu true, needconfirm: %s", Boolean.valueOf(zEquals3));
                if (zEquals3) {
                    HomeUI.e(homeUI, string2, 22722, homeUI.f185168q.getString(R.string.fr2, com.tencent.mm.sdk.platformtools.k2.d()));
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("close_dialog_msg", homeUI.f185159h);
                    bundle.putString("close_dialog_cancel", homeUI.f185161j);
                    bundle.putString("close_dialog_ok", homeUI.f185160i);
                    bundle.putBoolean("close_dialog_ok_close", false);
                    HomeUI.d(homeUI, string2, 22722, bundle);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "eu false", null);
                Bundle bundle2 = new Bundle();
                bundle2.putString("close_dialog_msg", homeUI.f185168q.getString(R.string.gb9));
                bundle2.putString("close_dialog_cancel", homeUI.f185168q.getString(R.string.git));
                bundle2.putString("close_dialog_ok", homeUI.f185168q.getString(R.string.gbb));
                bundle2.putBoolean("close_dialog_ok_close", false);
                HomeUI.d(homeUI, string2, 22722, bundle2);
            }
            tw4.f.f(homeUI.f185168q);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$4 */
    class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            Boolean bool = HomeUI.Z;
            HomeUI homeUI = HomeUI.this;
            homeUI.v(true);
            nt0.n8.b().q().z(327947, homeUI.f185154c.l());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "contentView.post then setFullScreenAfterSetContentView, padding: %s", Integer.valueOf(homeUI.K.getPaddingTop()));
            qo4.l1.b(homeUI.f185168q, homeUI.K, 0);
        }

        public String toString() {
            return super.toString() + "|updateTitle";
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$5 */
    /* loaded from: classes4.dex */
    class AnonymousClass5 implements Runnable {
        public AnonymousClass5(HomeUI homeUI) {
        }

        @Override // java.lang.Runnable
        public void run() {
            u4.d.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c(new Intent(ConstantsAPI.ACTION_REFRESH_WXAPP));
        }

        public String toString() {
            return super.toString() + "|sendBroadcast";
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$6 */
    class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "contentView.post, padding: %s", Integer.valueOf(HomeUI.this.K.getPaddingTop()));
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$7 */
    public class AnonymousClass7 implements View.OnLayoutChangeListener {
        public AnonymousClass7(HomeUI this) {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$8 */
    /* loaded from: classes4.dex */
    class AnonymousClass8 implements Runnable {
        public AnonymousClass8(HomeUI homeUI) {
        }

        @Override // java.lang.Runnable
        public void run() {
            Map map = com.tencent.mm.plugin.sight.decode.model.s.H;
            hb0.k0 k0Var = (hb0.k0) bv4.n0.c(hb0.k0.class);
            com.tencent.mm.plugin.sight.decode.model.c cVar = new com.tencent.mm.plugin.sight.decode.model.c();
            ((gb0.i1) k0Var).getClass();
            aw0.m2.Fa(cVar, 0L);
        }
    }

    /* renamed from: com.tencent.mm.ui.HomeUI$9 */
    /* loaded from: classes.dex */
    class AnonymousClass9 implements DialogInterface.OnClickListener {
        public AnonymousClass9() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            HomeUI homeUI = HomeUI.this;
            MMFragmentActivity mMFragmentActivity = homeUI.f185168q;
            Intent intent = new Intent(homeUI.f185168q, (Class<?>) MMFBAuthUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/ui/HomeUI$9", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mMFragmentActivity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(mMFragmentActivity, "com/tencent/mm/ui/HomeUI$9", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public enum ActivityStatus {
        ACTIVITY_CREATE,
        ACTIVITY_RESUME,
        ACTIVITY_PAUSE
    }

    public class PlusActionView implements com.tencent.mm.plugin.newtips.model.a {

        /* renamed from: com.tencent.mm.ui.HomeUI$PlusActionView$1 */
        class AnonymousClass1 implements View.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/HomeUI$PlusActionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10919, "0");
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(3);
                PlusActionView plusActionView = PlusActionView.this;
                HomeUI homeUI = HomeUI.this;
                Boolean bool = HomeUI.Z;
                homeUI.n();
                if (HomeUI.Z.booleanValue()) {
                    HomeUI homeUI2 = HomeUI.this;
                    Boolean bool2 = Boolean.TRUE;
                    homeUI2.o(bool2, bool2);
                }
                if (HomeUI.f185149a0.booleanValue()) {
                    HomeUI.this.o(Boolean.TRUE, Boolean.FALSE);
                }
                if (!com.tencent.mm.sdk.platformtools.v9.f182560b) {
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HomeUI homeUI3 = HomeUI.this;
                    if (jCurrentTimeMillis - homeUI3.f185151J > 10000) {
                        homeUI3.f185151J = jCurrentTimeMillis;
                        homeUI3.I = 1;
                    } else {
                        int i16 = homeUI3.I + 1;
                        homeUI3.I = i16;
                        if (i16 >= 5) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "Switch to MonkeyEnv now.", null);
                            com.tencent.mm.sdk.platformtools.v9.f182560b = true;
                        }
                    }
                }
                ie0.a.h(this, "com/tencent/mm/ui/HomeUI$PlusActionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        }

        /* renamed from: com.tencent.mm.ui.HomeUI$PlusActionView$2 */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HomeUI.this.f185168q.supportInvalidateOptionsMenu();
            }

            public String toString() {
                return super.toString() + "|supportInvalidateOptionsMenu";
            }
        }

        public PlusActionView(int i16, int i17) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(i16, i17);
            View viewInflate = LayoutInflater.from(HomeUI.this.f185168q).inflate(R.layout.bf, (ViewGroup) null);
            HomeUI.this.f185176y = viewInflate;
            HomeUI.this.f185177z = (ImageView) viewInflate.findViewById(R.id.h5n);
            HomeUI.this.A = HomeUI.this.f185176y.findViewById(R.id.o_w);
            HomeUI.this.f185176y.setLayoutParams(layoutParams);
            HomeUI.this.f185176y.setMinimumHeight(i17);
            HomeUI.this.f185176y.setMinimumWidth(i16);
            HomeUI.this.f185177z.setImageResource(R.raw.icons_outlined_add2);
            HomeUI.this.f185176y.setContentDescription(HomeUI.this.k(R.string.jzq));
            HomeUI.this.f185176y.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.PlusActionView.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/HomeUI$PlusActionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10919, "0");
                    ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                    jc3.i.ga().a(3);
                    PlusActionView plusActionView = PlusActionView.this;
                    HomeUI homeUI = HomeUI.this;
                    Boolean bool = HomeUI.Z;
                    homeUI.n();
                    if (HomeUI.Z.booleanValue()) {
                        HomeUI homeUI2 = HomeUI.this;
                        Boolean bool2 = Boolean.TRUE;
                        homeUI2.o(bool2, bool2);
                    }
                    if (HomeUI.f185149a0.booleanValue()) {
                        HomeUI.this.o(Boolean.TRUE, Boolean.FALSE);
                    }
                    if (!com.tencent.mm.sdk.platformtools.v9.f182560b) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        HomeUI homeUI3 = HomeUI.this;
                        if (jCurrentTimeMillis - homeUI3.f185151J > 10000) {
                            homeUI3.f185151J = jCurrentTimeMillis;
                            homeUI3.I = 1;
                        } else {
                            int i162 = homeUI3.I + 1;
                            homeUI3.I = i162;
                            if (i162 >= 5) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "Switch to MonkeyEnv now.", null);
                                com.tencent.mm.sdk.platformtools.v9.f182560b = true;
                            }
                        }
                    }
                    ie0.a.h(this, "com/tencent/mm/ui/HomeUI$PlusActionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            HomeUI.this.f185176y.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.PlusActionView.2
                public AnonymousClass2() {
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

        @Override // com.tencent.mm.plugin.newtips.model.a
        public String getPath() {
            return "plus";
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public View h() {
            return HomeUI.this.f185176y;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean i(boolean z16) {
            HomeUI homeUI = HomeUI.this;
            if (z16) {
                View view = homeUI.A;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/HomeUI$PlusActionView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/HomeUI$PlusActionView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
            View view2 = homeUI.A;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/HomeUI$PlusActionView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/HomeUI$PlusActionView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean j(boolean z16) {
            return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean k(boolean z16, f96 f96Var) {
            return false;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean m(boolean z16, f96 f96Var) {
            return false;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean n(boolean z16, f96 f96Var) {
            return false;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean o(boolean z16) {
            return false;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
            com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean q(boolean z16, f96 f96Var) {
            return false;
        }

        @Override // com.tencent.mm.plugin.newtips.model.a
        public boolean r() {
            return false;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        Z = bool;
        f185149a0 = bool;
        f185150b0 = true;
    }

    public HomeUI() {
        new HashMap();
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.L = new IListener<DynamicConfigUpdatedEvent>(b0Var) { // from class: com.tencent.mm.ui.HomeUI.20

            /* renamed from: com.tencent.mm.ui.HomeUI$20$1 */
            class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    HomeUI homeUI2 = HomeUI.this;
                    Boolean bool = HomeUI.Z;
                    homeUI2.s(true);
                }

                public String toString() {
                    return super.toString() + "|updatePlusMenuNewTips";
                }
            }

            public AnonymousClass20(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -443124368;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUI homeUI = HomeUI.this;
                View view = homeUI.f185176y;
                if (view != null) {
                    view.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.20.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            HomeUI homeUI2 = HomeUI.this;
                            Boolean bool = HomeUI.Z;
                            homeUI2.s(true);
                        }

                        public String toString() {
                            return super.toString() + "|updatePlusMenuNewTips";
                        }
                    });
                }
                yd ydVar = homeUI.f185171t.f185349b;
                ydVar.getClass();
                ol.j.f320412g.a(new ne(ydVar));
                return false;
            }
        };
        this.M = new IListener<NotifyMulitTaskIconShowEvent>(b0Var2) { // from class: com.tencent.mm.ui.HomeUI.21

            /* renamed from: com.tencent.mm.ui.HomeUI$21$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ NotifyMulitTaskIconShowEvent f185196d;

                public AnonymousClass1(NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent2) {
                    notifyMulitTaskIconShowEvent = notifyMulitTaskIconShowEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    HomeUI homeUI = HomeUI.this;
                    boolean z16 = notifyMulitTaskIconShowEvent.f51894g.f214165a;
                    Boolean bool = HomeUI.Z;
                    homeUI.h(z16);
                }

                public String toString() {
                    return super.toString() + "|updateMultiTaskIcon";
                }
            }

            public AnonymousClass21(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 871897161;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent2 = (NotifyMulitTaskIconShowEvent) iEvent;
                TextView textView = HomeUI.this.f185156e;
                if (textView == null) {
                    return false;
                }
                textView.post(new Runnable() { // from class: com.tencent.mm.ui.HomeUI.21.1

                    /* renamed from: d */
                    public final /* synthetic */ NotifyMulitTaskIconShowEvent f185196d;

                    public AnonymousClass1(NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent22) {
                        notifyMulitTaskIconShowEvent = notifyMulitTaskIconShowEvent22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        HomeUI homeUI = HomeUI.this;
                        boolean z16 = notifyMulitTaskIconShowEvent.f51894g.f214165a;
                        Boolean bool = HomeUI.Z;
                        homeUI.h(z16);
                    }

                    public String toString() {
                        return super.toString() + "|updateMultiTaskIcon";
                    }
                });
                return false;
            }
        };
        this.N = new IListener<MuteModePlayChangeEvent>(b0Var2) { // from class: com.tencent.mm.ui.HomeUI.22
            public AnonymousClass22(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2077291978;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MuteModePlayChangeEvent muteModePlayChangeEvent = (MuteModePlayChangeEvent) iEvent;
                if (muteModePlayChangeEvent instanceof MuteModePlayChangeEvent) {
                    boolean z16 = muteModePlayChangeEvent.f51859g.f213420a;
                    boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                    boolean z17 = js4.d.b() && js4.d.g();
                    HomeUI homeUI = HomeUI.this;
                    WeImageView weImageView = homeUI.f185157f;
                    if (weImageView != null && !zIsTeenMode && z17 && homeUI.f185171t.f185352e == 0) {
                        weImageView.setVisibility(z16 ? 8 : 0);
                    }
                }
                return false;
            }
        };
        this.O = new MessageQueue.IdleHandler() { // from class: com.tencent.mm.ui.HomeUI.24

            /* renamed from: com.tencent.mm.ui.HomeUI$24$1 */
            class AnonymousClass1 implements nt0.y9 {
                public AnonymousClass1(AnonymousClass24 this) {
                }

                @Override // nt0.y9
                public void a(com.tencent.mm.network.s sVar) {
                }
            }

            /* renamed from: com.tencent.mm.ui.HomeUI$24$2 */
            /* loaded from: classes8.dex */
            class AnonymousClass2 implements Runnable {
                public AnonymousClass2(AnonymousClass24 this) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.tencent.mm.plugin.report.service.c0.c();
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "loadFilesToReport error message : " + th6.getMessage(), null);
                    }
                }
            }

            public AnonymousClass24() {
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) nt0.n8.b().q().l(15, null)) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "not init finish , do not post sync task", null);
                    return false;
                }
                String strA = nt0.l8.f314322c.a("login_user_name", "");
                if (nt0.n8.h() || !strA.equals("")) {
                    nt0.n8.e().g(new nt0.z9(new nt0.y9(this) { // from class: com.tencent.mm.ui.HomeUI.24.1
                        public AnonymousClass1(AnonymousClass24 this) {
                        }

                        @Override // nt0.y9
                        public void a(com.tencent.mm.network.s sVar) {
                        }
                    }, "launch normal"));
                }
                ot4.d.b(new com.tencent.mm.booter.c3(new com.tencent.mm.booter.d3(HomeUI.this.f185168q)), "StartupReport_report");
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("mm_proc_startup", 0);
                com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("mm_proc_startup");
                com.tencent.mm.sdk.platformtools.r4.U(sharedPreferences, r4VarM);
                String[] strArrSplit = r4VarM.getString("startup_info", "").split("=");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    com.tencent.mm.booter.o2 o2Var = new com.tencent.mm.booter.o2();
                    if (o2Var.a(strArrSplit[strArrSplit.length - 1])) {
                        o2Var.f60635e = Process.myPid();
                        strArrSplit[strArrSplit.length - 1] = o2Var.toString();
                    }
                }
                int iMyPid = Process.myPid();
                int iI1 = (int) com.tencent.mm.sdk.platformtools.x8.i1();
                String strB = com.tencent.mm.booter.p2.b(strArrSplit);
                String str = String.format("%d,%d,%d,%d,%d", 2, 1, Integer.valueOf(iMyPid), Integer.valueOf(iI1), 0);
                if (strB.length() > 0) {
                    str = strB + "=" + str;
                }
                r4VarM.putString("startup_info", str);
                HomeUI.this.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new Runnable(this) { // from class: com.tencent.mm.ui.HomeUI.24.2
                    public AnonymousClass2(AnonymousClass24 this) {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.tencent.mm.plugin.report.service.c0.c();
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "loadFilesToReport error message : " + th6.getMessage(), null);
                        }
                    }
                });
                Looper.myQueue().removeIdleHandler(HomeUI.this.O);
                return false;
            }
        };
        this.P = new Runnable() { // from class: com.tencent.mm.ui.HomeUI.25
            public AnonymousClass25() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ((zm3.e) bv4.n0.c(zm3.e.class)).getClass();
                int iJ = gp.b.j();
                if (iJ != 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27693, Integer.valueOf(iJ), 14);
                }
                HomeUI homeUI = HomeUI.this;
                if ((!gp.b.g(homeUI.f185168q) || gp.b.v(homeUI.f185168q)) && !gp.b.c(homeUI.f185168q, true)) {
                    Intent intent = new Intent();
                    intent.putExtra("BaseScanUI_select_scan_mode", 1);
                    intent.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 0);
                    intent.putExtra("key_enable_multi_code", true);
                    intent.putExtra("key_scan_goods_enable_dynamic_wording", true);
                    intent.putExtra("key_enable_scan_code_product_merge", true);
                    intent.putExtra("key_scan_report_enter_scene", 14);
                    intent.setFlags(65536);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11409, new Object[0]);
                    oq4.l.j(homeUI.f185168q, "scanner", ".ui.BaseScanUI", intent, null);
                }
            }
        };
        this.Q = 0;
        this.R = SystemClock.elapsedRealtime();
        this.S = new LinkedList();
        this.T = new r53.o3() { // from class: com.tencent.mm.ui.HomeUI.38
            public AnonymousClass38() {
            }

            @Override // r53.o3
            public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (!(str == null ? "" : str).equals("showprivacypolicy") || map == null) {
                    return;
                }
                String str2 = (String) map.get(".sysmsg.showprivacypolicy.device_id");
                String str3 = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_content");
                HomeUI homeUI = HomeUI.this;
                homeUI.f185159h = str3;
                homeUI.f185160i = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_ok");
                homeUI.f185161j = (String) map.get(".sysmsg.showprivacypolicy.doublecheck_cancel");
                boolean zEquals = "yes".equals(map.get(".sysmsg.showprivacypolicy.needbirthday"));
                boolean zEquals2 = "yes".equals(map.get(".sysmsg.showprivacypolicy.needopenplatform"));
                boolean zEquals3 = "yes".equals(map.get(".sysmsg.showprivacypolicy.needconfirm"));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_BIRTHDAY_BOOLEAN_SYNC, Boolean.valueOf(zEquals));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_OPENPLATFORM_BOOLEAN_SYNC, Boolean.valueOf(zEquals2));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_CONFIRM_BOOLEAN_SYNC, Boolean.valueOf(zEquals3));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "showprivacypolicy onNewXmlReceived, doubleCheckContent:%s, doubleCheckOk:%s, doubleCheckCancel:%s, needBirthday:%s, needOpenPlatform:%s, needConfirm:%s", homeUI.f185159h, homeUI.f185160i, homeUI.f185161j, Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(zEquals3));
                if (!vc5.h.f380943a.a(str2, vn.w0.k(), "showprivacypolicy", false)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "device id not match", null);
                    return;
                }
                String string = rg0.j1.u().d().l(274436, "").toString();
                String string2 = homeUI.f185168q.getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), string, "login", 1, Integer.valueOf(zEquals2 ? 1 : 0));
                if (cv0.c.f(string)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "eu true, needconfirm: %s", Boolean.valueOf(zEquals3));
                    if (zEquals3) {
                        HomeUI.e(homeUI, string2, 22722, homeUI.f185168q.getString(R.string.fr2, com.tencent.mm.sdk.platformtools.k2.d()));
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("close_dialog_msg", homeUI.f185159h);
                        bundle.putString("close_dialog_cancel", homeUI.f185161j);
                        bundle.putString("close_dialog_ok", homeUI.f185160i);
                        bundle.putBoolean("close_dialog_ok_close", false);
                        HomeUI.d(homeUI, string2, 22722, bundle);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "eu false", null);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("close_dialog_msg", homeUI.f185168q.getString(R.string.gb9));
                    bundle2.putString("close_dialog_cancel", homeUI.f185168q.getString(R.string.git));
                    bundle2.putString("close_dialog_ok", homeUI.f185168q.getString(R.string.gbb));
                    bundle2.putBoolean("close_dialog_ok_close", false);
                    HomeUI.d(homeUI, string2, 22722, bundle2);
                }
                tw4.f.f(homeUI.f185168q);
            }
        };
        this.U = 8589934591L;
        this.V = 8589934591L;
        this.W = 8589934591L;
        this.X = 8589934591L;
        this.Y = 8589934591L;
    }

    public static void d(HomeUI homeUI, String str, int i16, Bundle bundle) {
        homeUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        if (bundle != null) {
            intent.putExtra("key_close_action", 1);
            intent.putExtra("key_close_data", bundle);
        }
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        if (i16 > 0) {
            oq4.l.n(homeUI.f185168q, "webview", ".ui.tools.WebViewUI", intent, i16);
        } else {
            oq4.l.j(homeUI.f185168q, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public static void e(HomeUI homeUI, String str, int i16, String str2) {
        homeUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("key_close_action", 2);
            Bundle bundle = new Bundle();
            bundle.putString("close_jump_url", str2);
            bundle.putInt("close_jump_url_request_code", 206);
            intent.putExtra("key_close_data", bundle);
        }
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        if (i16 > 0) {
            oq4.l.n(homeUI.f185168q, "webview", ".ui.tools.WebViewUI", intent, i16);
        } else {
            oq4.l.j(homeUI.f185168q, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    @Override // y34.a
    public void a(float f16, int i16, int i17) {
        MMFragment mMFragmentG = getMainTabUI().g();
        if (mMFragmentG != null) {
            if (mMFragmentG instanceof MoreTabUI) {
                p(this.f185168q.getResources().getColor(R.color.a9e));
                return;
            }
            if (mMFragmentG instanceof MainUI) {
                p(i16);
            } else {
                p(this.f185168q.getResources().getColor(R.color.a07));
            }
            if (i17 > 10) {
                j(this.D, false);
                j(this.f185176y, false);
            } else {
                j(this.D, true);
                j(this.f185176y, true);
            }
        }
    }

    @Override // y34.a
    public void b(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "updateStatusBar show: %b", Boolean.valueOf(z16));
        u(this.f185168q.getResources().getColor(z16 ? R.color.a07 : R.color.a9e));
    }

    @Override // y34.a
    public void c(float f16, int i16, int i17) {
        MainTabUI mainTabUI;
        TextView textView;
        if (i16 != 0 && (textView = this.f185156e) != null) {
            long j16 = i16;
            if (this.W != j16) {
                textView.setTextColor(i16);
                this.W = j16;
            }
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            long j17 = i17;
            if (this.X != j17) {
                imageView.setImageDrawable(gk.e(this.f185168q, R.raw.actionbar_icon_dark_search, i17));
                this.X = j17;
            }
        }
        if (k7.f195861a.a() && (mainTabUI = this.f185171t) != null && mainTabUI.f185352e == 1) {
            ImageView imageView2 = this.C;
            if (imageView2 != null) {
                long j18 = i17;
                if (this.Y != j18) {
                    imageView2.setImageDrawable(gk.e(this.f185168q, R.raw.person_plus_regular, i17));
                    this.Y = j18;
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView3 = this.f185177z;
        if (imageView3 != null) {
            long j19 = i17;
            if (this.Y != j19) {
                imageView3.setImageDrawable(gk.e(this.f185168q, R.raw.icons_outlined_add2, i17));
                this.Y = j19;
            }
        }
    }

    public final void f() {
        if (k7.f195861a.a() && this.G != null) {
            if (getMainTabUI() == null || getMainTabUI().f185352e != 1 || this.B == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "bindPlusItemActionView plusActionView", null);
                this.G.setActionView(this.f185176y);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "bindPlusItemActionView addFriendActionView", null);
                this.G.setActionView(this.B);
            }
        }
    }

    public final void g() {
        MenuItem menuItem;
        if (k7.f195861a.a()) {
            if (getMainTabUI() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "checkIfHideMenuItem getMainTabUI null", null);
                return;
            }
            int i16 = getMainTabUI().f185352e;
            if (i16 != 2) {
                if ((i16 == 0 || i16 == 1) && (menuItem = this.F) != null) {
                    menuItem.setVisible(false);
                    return;
                }
                return;
            }
            if (((Boolean) ((oh5.n) k7.f195863c).getValue()).booleanValue()) {
                return;
            }
            MenuItem menuItem2 = this.F;
            if (menuItem2 != null) {
                menuItem2.setVisible(false);
            }
            if (this.G == null || getMainTabUI() == null || getMainTabUI().f185352e != 2) {
                return;
            }
            this.G.setVisible(false);
        }
    }

    public MainTabUI getMainTabUI() {
        return this.f185171t;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(boolean r26) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.HomeUI.h(boolean):void");
    }

    public void i() {
        MainUI mainUI;
        MainTabUI mainTabUI = this.f185171t;
        if (this.f185152a && (mainUI = (MainUI) mainTabUI.f185362o.get(0)) != null) {
            mainUI.X();
        }
        yd ydVar = mainTabUI.f185349b;
        ydVar.getClass();
        if (rg0.j1.a()) {
            nt0.n8.b().q().e(ydVar.f199288r);
            ((ht4.y0) nt0.n8.b().s()).e(ydVar);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().m(ydVar.f199287q);
            ydVar.f199290t.dead();
            ydVar.f199284n.dead();
            ydVar.f199285o.dead();
        }
        pp2.e9 e9Var = ydVar.f199279f;
        if (e9Var != null) {
            ((com.tencent.mm.plugin.finder.extension.reddot.f) e9Var).f99687f.dead();
        }
        re reVar = ydVar.f199286p;
        String str = null;
        if (reVar != null) {
            reVar.f196438a = null;
            ydVar.f199286p = null;
        }
        tt.z zVar = (tt.z) bv4.n0.c(tt.z.class);
        tt.y listener = ydVar.f199289s;
        ut.o1 o1Var = (ut.o1) zVar;
        synchronized (o1Var) {
            kotlin.jvm.internal.o.g(listener, "listener");
            o1Var.f375511e.remove(listener);
        }
        f7 f7Var = this.f185170s;
        if (f7Var != null && f7Var.f195468i != null) {
            nt0.n8.e().s(255, f7Var.f195468i);
            nt0.n8.e().s(384, f7Var.f195468i);
            f7Var.f195468i = null;
        }
        vs4.c.f385905a = false;
        this.f185167p = ActivityStatus.ACTIVITY_PAUSE;
        if (!(nt0.n8.f314346b == null)) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
        }
        c8 c8Var = this.f185169r;
        boolean zK = c8Var != null ? ((NewChattingTabUI) c8Var).k() : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "edw onPause, chatting is show " + zK, null);
        if (!zK) {
            ab0.u uVar = (ab0.u) bv4.n0.c(ab0.u.class);
            int i16 = this.f185171t.f185352e;
            ca4.i0 i0Var = (ca4.i0) uVar;
            i0Var.getClass();
            if (i16 == 0) {
                str = "MainUI";
            } else if (i16 == 1) {
                str = "AddressUI";
            } else if (i16 == 2) {
                str = "FindMoreFriendUI";
            } else if (i16 == 3) {
                str = "MoreTabUI";
            }
            if (str != null) {
                i0Var.da(str, 4);
            }
        }
        if (!this.f185168q.isFinishing()) {
            y45.p2.d(this.f185168q);
        }
        if (this.f185152a) {
            ol.j jVar = ol.j.f320412g;
            synchronized (jVar) {
                jVar.f320416d = true;
                if (jVar.f320414b) {
                    jVar.b();
                }
            }
            if (rg0.j1.a()) {
                this.L.dead();
            }
        }
        hg hgVar = this.f185162k;
        if (hgVar == null || !hgVar.c()) {
            return;
        }
        this.f185162k.a();
    }

    public final void j(View view, boolean z16) {
        if (view != null) {
            if (z16) {
                view.setClickable(true);
            } else {
                view.setClickable(false);
                view.setBackground(null);
            }
        }
    }

    public String k(int i16) {
        return this.f185168q.getString(i16);
    }

    public final void l() {
        TextView textView;
        if (((NewChattingTabUI) this.f185169r).k()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "[initActionBar] isChattingForeground True!", null);
            return;
        }
        if (this.f185154c == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "[initActionBar] mActionBar == null", null);
            return;
        }
        this.f185158g = oj.C();
        this.f185154c.I(new ColorDrawable(this.f185168q.getResources().getColor(android.R.color.transparent)));
        this.f185154c.F(false);
        this.f185154c.B(false);
        this.f185154c.E(false);
        this.f185154c.D(true);
        this.f185154c.y(ad.b(this.f185168q).inflate(R.layout.bl, (ViewGroup) new LinearLayout(this.f185168q), false));
        ImageView imageView = (ImageView) this.f185154c.j().findViewById(R.id.actionbar_up_indicator_btn);
        if (imageView != null) {
            imageView.setImageResource(((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() ? R.raw.icons_multi_task_star_line_regular : R.raw.icons_outlined_multitask);
            imageView.getDrawable().setColorFilter(this.f185168q.getResources().getColor(R.color.FG_0), PorterDuff.Mode.SRC_ATOP);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.26
            public AnonymousClass26() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/HomeUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                com.tencent.mm.plugin.multitask.m0 m0VarMa = ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).ma();
                Boolean bool = Boolean.FALSE;
                m0VarMa.j(bool, bool);
                ((MultiTaskUIC) ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(HomeUI.this.f185168q)).c4(true, 2);
                ie0.a.h(this, "com/tencent/mm/ui/HomeUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if ((v55.c1.f378898a.g(new RepairerConfigGlobalBounceLogSwitch()) == 1) && (textView = (TextView) this.f185154c.j().findViewById(android.R.id.text1)) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.27
                public AnonymousClass27() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/HomeUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    new p55.w(HomeUI.this.f185168q).show();
                    ie0.a.h(this, "com/tencent/mm/ui/HomeUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        androidx.appcompat.app.b bVar = this.f185154c;
        MMFragmentActivity mMFragmentActivity = this.f185168q;
        bVar.w(gk.e(mMFragmentActivity, R.color.j7, mMFragmentActivity.getResources().getColor(R.color.BW_0_Alpha_0_9)));
        v(true);
        this.f185154c.j().findViewById(R.id.hb).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.HomeUI.28
            public AnonymousClass28() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/HomeUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HomeUI homeUI = HomeUI.this;
                if (jElapsedRealtime - homeUI.R < 300) {
                    Iterator it = homeUI.S.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
                homeUI.R = SystemClock.elapsedRealtime();
                ie0.a.h(this, "com/tencent/mm/ui/HomeUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final void m() {
        int i16 = this.f185171t.f185352e;
        if (i16 == 0) {
            ((MainUI) getMainTabUI().g()).getClass();
        }
        Intent intentPutExtra = new Intent().putExtra("from_tab_index", i16).putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bx).putExtra("MMActivity.OverrideExitAnimation", R.anim.by);
        q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
        MMFragmentActivity mMFragmentActivity = this.f185168q;
        ((o10.u) qVar).getClass();
        es2.n.p(mMFragmentActivity, ".ui.FTSMainUI", intentPutExtra);
    }

    public final void n() {
        if (this.f185162k == null || !rg0.j1.a()) {
            return;
        }
        if (this.f185162k.c()) {
            this.f185162k.a();
        } else {
            this.f185162k.d();
        }
    }

    public final void o(Boolean bool, Boolean bool2) {
    }

    public final void p(int i16) {
        androidx.appcompat.app.b bVar = this.f185154c;
        if (bVar != null) {
            long j16 = i16;
            if (this.U != j16) {
                if (i16 != 0) {
                    bVar.w(new ColorDrawable(i16));
                    View viewJ = this.f185154c.j();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewJ, arrayList.toArray(), "com/tencent/mm/ui/HomeUI", "setActionBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewJ, "com/tencent/mm/ui/HomeUI", "setActionBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    bVar.w(null);
                    View viewJ2 = this.f185154c.j();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewJ2, arrayList2.toArray(), "com/tencent/mm/ui/HomeUI", "setActionBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewJ2, "com/tencent/mm/ui/HomeUI", "setActionBarColor", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.U = j16;
            }
        }
        View view = this.f185155d;
        if (view != null) {
            long j17 = i16;
            if (this.V != j17) {
                if (i16 != 0) {
                    view.setBackgroundColor(i16);
                } else {
                    view.setBackground(null);
                }
                this.V = j17;
            }
        }
    }

    public final void q() {
        MMFragmentActivity mMFragmentActivity = this.f185168q;
        if (mMFragmentActivity != null) {
            try {
                mMFragmentActivity.moveTaskToBack(true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.HomeUI", e16, "", new Object[0]);
            }
        }
        if (rg0.j1.a()) {
            rg0.j1.e().k(new Runnable(this) { // from class: com.tencent.mm.ui.HomeUI.32
                public AnonymousClass32(HomeUI this) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.storage.r2 r2VarQ;
                    if (!rg0.j1.a() || (r2VarQ = nt0.n8.b().q()) == null) {
                        return;
                    }
                    r2VarQ.i(true);
                }
            }, 500L);
        }
        if (com.tencent.mm.app.u4.f51212c == null) {
            com.tencent.mm.app.u4.f51212c = new com.tencent.mm.app.u4();
        }
        com.tencent.mm.app.u4 u4Var = com.tencent.mm.app.u4.f51212c;
        u4Var.f51213a = false;
        com.tencent.mm.sdk.platformtools.q3 q3Var = u4Var.f51214b;
        q3Var.removeMessages(-1999);
        q3Var.removeMessages(-2999);
        q3Var.sendEmptyMessageDelayed(-1999, 3000L);
        q3Var.sendEmptyMessageDelayed(-2999, 30000L);
    }

    public void r() {
        boolean z16 = this.f185168q.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("settings_landscape_mode", false);
        boolean zM3 = ((MultiTaskUIC) ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this.f185168q)).M3();
        if (!z16 || zM3) {
            vd.c(0);
            this.f185168q.setRequestedOrientation(1);
        } else {
            vd.c(1);
            this.f185168q.setRequestedOrientation(-1);
        }
    }

    public final void s(boolean z16) {
        if (this.f185162k == null || this.f185176y == null || this.f185175x == null) {
            return;
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.HomeUI", "want update more menu new tips, but mmcore not ready", null);
            return;
        }
        this.f185162k.f195718v.a(z16);
        PlusActionView plusActionView = this.f185175x;
        HomeUI homeUI = HomeUI.this;
        if (!com.tencent.mm.plugin.newtips.model.i.l(homeUI.f185162k.f195718v.f197842a > 0, plusActionView)) {
            if (homeUI.f185162k.f195718v.f197842a > 0) {
                View view = homeUI.A;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/HomeUI$PlusActionView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/HomeUI$PlusActionView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = homeUI.A;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/HomeUI$PlusActionView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/HomeUI$PlusActionView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.newtips.model.i.b(plusActionView, com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, homeUI.f185162k.f195718v.f197842a > 0);
        }
        UpdateMainActionBarViewEvent updateMainActionBarViewEvent = new UpdateMainActionBarViewEvent();
        xz xzVar = updateMainActionBarViewEvent.f52260g;
        xzVar.f214610a = 2;
        xzVar.f214612c = this.f185162k.f195718v.f197842a > 0;
        updateMainActionBarViewEvent.e();
    }

    public void t(FitSystemWindowLayoutView fitSystemWindowLayoutView, int i16, Rect rect, ViewGroup viewGroup) {
        this.f185168q.getWindow().getDecorView().getBottom();
        this.f185168q.getSupportActionBar().j().getBottom();
        fitSystemWindowLayoutView.setActionBarContainer(viewGroup);
        fitSystemWindowLayoutView.fitSystemWindows(rect);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(int r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            eo.m.e()
            com.tencent.mm.ui.LauncherUI r0 = com.tencent.mm.ui.LauncherUI.getInstance()
            if (r0 == 0) goto L3e
            com.tencent.mm.ui.MainTabUI r1 = r0.V6()
            if (r1 == 0) goto L3e
            com.tencent.mm.ui.MainTabUI r0 = r0.V6()
            boolean r0 = r0.j()
            if (r0 != 0) goto L31
            java.lang.Class<w50.i> r0 = w50.i.class
            bv4.m r0 = bv4.n0.c(r0)
            w50.i r0 = (w50.i) r0
            com.tencent.mm.ui.MMFragmentActivity r1 = r4.f185168q
            w50.j r0 = (w50.j) r0
            r93.c r0 = r0.da(r1)
            com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC r0 = (com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC) r0
            boolean r0 = r0.M3()
            if (r0 == 0) goto L3e
        L31:
            com.tencent.mm.ui.MMFragmentActivity r5 = r4.f185168q
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2131102423(0x7f060ad7, float:1.7817284E38)
            int r5 = r5.getColor(r0)
        L3e:
            int r0 = r4.Q
            int r0 = r0 - r5
            int r0 = java.lang.Math.abs(r0)
            r1 = 50000(0xc350, float:7.0065E-41)
            if (r0 < r1) goto L65
            com.tencent.mm.ui.MMFragmentActivity r0 = r4.f185168q     // Catch: java.lang.NullPointerException -> L54
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.NullPointerException -> L54
            r0.setStatusBarColor(r5)     // Catch: java.lang.NullPointerException -> L54
            goto L65
        L54:
            r0 = move-exception
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "MicroMsg.LauncherUI.HomeUI"
            java.lang.String r3 = "updateStatusBar %s"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r1)
        L65:
            r4.Q = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.HomeUI.u(int):void");
    }

    public final void v(boolean z16) throws Resources.NotFoundException {
        MenuItem menuItem;
        MenuItem menuItem2;
        if (this.f185163l) {
            MainTabUI mainTabUI = this.f185171t;
            int i16 = mainTabUI.f185352e;
            String strK = k(R.string.wp);
            if (i16 == 0) {
                if (mainTabUI.i() > 0) {
                    if (!this.f185174w) {
                        strK = ((Object) strK) + " ";
                    }
                    strK = ((Object) strK) + "(" + mainTabUI.i() + ")";
                }
                UpdateMainActionBarViewEvent updateMainActionBarViewEvent = new UpdateMainActionBarViewEvent();
                xz xzVar = updateMainActionBarViewEvent.f52260g;
                xzVar.f214610a = 1;
                xzVar.f214611b = strK.toString();
                updateMainActionBarViewEvent.e();
            } else if (i16 == 1) {
                strK = k(R.string.gpx);
            } else if (i16 == 2) {
                strK = k(R.string.gpv);
            } else if (i16 == 3) {
                strK = k(R.string.gqv);
            }
            if (i16 == 3) {
                int color = this.f185168q.getResources().getColor(R.color.a9e);
                u(color);
                boolean z17 = (!s44.r1.f() ? false : ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ba(tf1.a.a())) || oj.C();
                View decorView = this.f185168q.getWindow().getDecorView();
                int systemUiVisibility = decorView.getSystemUiVisibility();
                int i17 = z17 ? systemUiVisibility & (-8193) : systemUiVisibility | 8192;
                if (systemUiVisibility != i17) {
                    decorView.setSystemUiVisibility(i17);
                }
                p(color);
                this.H = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "updateSettingTitle", null);
            } else {
                int color2 = this.f185168q.getResources().getColor(R.color.a07);
                u(color2);
                boolean z18 = this.f185158g;
                View decorView2 = this.f185168q.getWindow().getDecorView();
                int systemUiVisibility2 = decorView2.getSystemUiVisibility();
                int i18 = z18 ? systemUiVisibility2 & (-8193) : systemUiVisibility2 | 8192;
                if (systemUiVisibility2 != i18) {
                    decorView2.setSystemUiVisibility(i18);
                }
                p(color2);
                this.H = true;
                if ((this.f185164m == 2 && this.f185165n == 2) && (menuItem2 = this.F) != null && !menuItem2.isVisible()) {
                    this.F.setVisible(true);
                    g();
                }
                if ((this.f185164m == 2 && this.f185165n == 2) && (menuItem = this.G) != null && !menuItem.isVisible()) {
                    this.G.setVisible(true);
                    g();
                }
            }
            this.f185154c.G(0.0f);
            this.f185154c.p();
            this.f185156e = (TextView) this.f185154c.j().findViewById(android.R.id.text1);
            WeImageView weImageView = (WeImageView) this.f185154c.j().findViewById(R.id.h0y);
            this.f185157f = weImageView;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            TextView textView = this.f185156e;
            if (textView != null) {
                textView.setText(strK);
                if (z16) {
                    dw4.c cVar = dw4.b.f216875a;
                    strK.getClass();
                    cVar.getClass();
                }
                if (i16 == 0) {
                    ((q44.k) bv4.n0.c(q44.k.class)).aa(new di5.a() { // from class: com.tencent.mm.ui.HomeUI$$c
                        @Override // di5.a
                        public final Object invoke() {
                            Boolean bool = HomeUI.Z;
                            HomeUI homeUI = this.f185180d;
                            homeUI.getClass();
                            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Pa(homeUI.f185156e, tf1.a.a(), s44.c.PLANET, s44.d.OUTLINED);
                            return null;
                        }
                    });
                } else {
                    ((q44.k) bv4.n0.c(q44.k.class)).aa(new di5.a() { // from class: com.tencent.mm.ui.HomeUI$$d
                        @Override // di5.a
                        public final Object invoke() {
                            HomeUI homeUI = this.f185181d;
                            Boolean bool = HomeUI.Z;
                            homeUI.getClass();
                            ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
                            TextView textView2 = homeUI.f185156e;
                            String _key = tf1.a.a();
                            ((ia0.f1) k0Var).getClass();
                            if (textView2 != null) {
                                if (!(_key == null || wk5.n0.K(_key))) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "clearTextStatus: " + _key, null);
                                    t54.c0 c0Var = t54.c0.f361611a;
                                    kotlin.jvm.internal.o.g(_key, "_key");
                                    Map map = t54.c0.f361612b;
                                    synchronized (map) {
                                        t54.r rVar = (t54.r) ((LinkedHashMap) map).get(Integer.valueOf(textView2.hashCode()));
                                        if (rVar != null && kotlin.jvm.internal.o.b(_key, rVar.f361650a)) {
                                            map.remove(Integer.valueOf(textView2.hashCode()));
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "cancelListener ".concat(_key), null);
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                    });
                }
                boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                WeImageView weImageView2 = this.f185157f;
                if (weImageView2 != null && zIsTeenMode && i16 == 0) {
                    weImageView2.setImageResource(R.raw.icons_outlined_umbrella);
                    this.f185157f.setVisibility(0);
                }
                boolean z19 = js4.d.b() && js4.d.g() && !js4.d.h();
                WeImageView weImageView3 = this.f185157f;
                if (weImageView3 != null && !zIsTeenMode && z19 && i16 == 0) {
                    weImageView3.setImageResource(R.raw.icons_outlined_volume_mute);
                    this.f185157f.setVisibility(0);
                }
                if (this.f185164m == 3 && this.f185165n == 3) {
                    this.f185156e.setVisibility(8);
                } else {
                    this.f185156e.setVisibility(0);
                }
                if (f.a()) {
                    f.b(this.f185156e, R.dimen.b);
                    View viewFindViewById = this.f185154c.j().findViewById(R.id.o3d);
                    if (viewFindViewById instanceof TextView) {
                        f.b((TextView) viewFindViewById, R.dimen.b);
                    }
                } else {
                    float f16 = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.b);
                    if (this.f185156e.getTextSize() != f16) {
                        this.f185156e.setTextSize(0, f16);
                    }
                }
                int color3 = this.f185168q.getResources().getColor(R.color.by);
                if (this.f185158g && this.f185156e.getCurrentTextColor() != color3) {
                    this.f185156e.setTextColor(color3);
                }
                oj.o0(this.f185156e.getPaint(), 0.8f);
            }
            h(true);
        }
    }

    public static class FitSystemWindowLayoutView extends FrameLayout {

        /* renamed from: d */
        public int f185220d;

        /* renamed from: e */
        public final Rect f185221e;

        /* renamed from: f */
        public ViewGroup f185222f;

        public FitSystemWindowLayoutView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f185221e = new Rect();
            this.f185222f = null;
        }

        @Override // android.view.View
        public boolean fitSystemWindows(Rect rect) {
            Object c4Var;
            boolean zFitSystemWindows;
            Object[] objArr = new Object[4];
            boolean z16 = false;
            objArr[0] = rect.toString();
            objArr[1] = Integer.valueOf(this.f185220d);
            objArr[2] = Integer.valueOf(hashCode());
            if (rect.height() == 0) {
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                c4Var = new com.tencent.mm.sdk.platformtools.c4();
            } else {
                c4Var = StateEvent.ActionValue.STAGE_PASS;
            }
            objArr[3] = c4Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "fitSystemWindows beg %s, cacheInsetsTop:%d, hashCode:%d stack:%s", objArr);
            int i16 = rect.top;
            if (i16 > 0) {
                this.f185220d = i16;
            }
            ViewGroup viewGroup = this.f185222f;
            if (viewGroup != null && (viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f185222f.getLayoutParams();
                int i17 = marginLayoutParams.bottomMargin;
                int i18 = marginLayoutParams.rightMargin;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "try to setFitSystemWindowsBottomRightPadding: %d %d", Integer.valueOf(i17), Integer.valueOf(i18));
                ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.tbm);
                if (viewGroup2 == null) {
                    int i19 = 0;
                    while (true) {
                        if (i19 >= getChildCount()) {
                            break;
                        }
                        View childAt = getChildAt(i19);
                        if (childAt instanceof TestTimeForChatting) {
                            TestTimeForChatting testTimeForChatting = (TestTimeForChatting) childAt;
                            if (Float.compare(i17, is4.a.b(testTimeForChatting.getContext(), 48) * 2.0f) > 0 || i17 < 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TestTimeForChatting", "ERROR bottom padding %d", Integer.valueOf(i17));
                                testTimeForChatting.f197014f = 0;
                            } else {
                                testTimeForChatting.f197014f = i17;
                            }
                            if (Float.compare(i18, is4.a.b(testTimeForChatting.getContext(), 48) * 2.0f) > 0 || i18 < 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TestTimeForChatting", "ERROR right padding %d", Integer.valueOf(i17));
                                testTimeForChatting.f197015g = 0;
                            } else {
                                testTimeForChatting.f197015g = i18;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "setFitSystemWindowsUseActionBarContainer: %d %d OK", Integer.valueOf(i17), Integer.valueOf(i18));
                        } else {
                            i19++;
                        }
                    }
                } else {
                    int i26 = 0;
                    while (true) {
                        if (i26 >= viewGroup2.getChildCount()) {
                            break;
                        }
                        View childAt2 = viewGroup2.getChildAt(i26);
                        if (childAt2 instanceof TestTimeForChatting) {
                            ChattingUILayout chattingUILayout = (ChattingUILayout) childAt2.findViewById(R.id.bkb);
                            if (chattingUILayout != null) {
                                if (Float.compare(i17, is4.a.b(chattingUILayout.getContext(), 48) * 2.0f) > 0 || i17 < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUILayout", "ERROR bottom padding %d", Integer.valueOf(i17));
                                    chattingUILayout.f179827n = 0;
                                } else {
                                    chattingUILayout.f179827n = i17;
                                }
                                if (Float.compare(i18, is4.a.b(chattingUILayout.getContext(), 48) * 2.0f) > 0 || i18 < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUILayout", "ERROR right padding %d", Integer.valueOf(i17));
                                    chattingUILayout.f179828o = 0;
                                } else {
                                    chattingUILayout.f179828o = i18;
                                }
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "[chattingFragmentView]setFitSystemWindowsUseActionBarContainer: %d %d OK", Integer.valueOf(i17), Integer.valueOf(i18));
                        } else {
                            i26++;
                        }
                    }
                }
                oj.f196301a.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            Rect rect2 = this.f185221e;
            rect2.set(rect);
            if (eo.h.c(14)) {
                ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id.tbm);
                if (viewGroup3 == null) {
                    for (int i27 = 0; i27 < getChildCount(); i27++) {
                        View childAt3 = getChildAt(i27);
                        if (childAt3 instanceof TestTimeForChatting) {
                            childAt3.setFitsSystemWindows(true);
                            zFitSystemWindows = ((TestTimeForChatting) childAt3).fitSystemWindows(rect);
                            childAt3.setFitsSystemWindows(false);
                            z16 = zFitSystemWindows;
                            break;
                        }
                    }
                } else {
                    int i28 = 0;
                    while (true) {
                        if (i28 >= viewGroup3.getChildCount()) {
                            break;
                        }
                        View childAt4 = viewGroup3.getChildAt(i28);
                        if (childAt4 instanceof TestTimeForChatting) {
                            ChattingUILayout chattingUILayout2 = (ChattingUILayout) childAt4.findViewById(R.id.bkb);
                            if (chattingUILayout2 != null) {
                                chattingUILayout2.setFitsSystemWindows(true);
                                zFitSystemWindows = chattingUILayout2.fitSystemWindows(rect);
                                chattingUILayout2.setFitsSystemWindows(false);
                            }
                        } else {
                            i28++;
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "ashu::fitSystemWindows child ret %B, ApiLevel %d", Boolean.valueOf(z16), Integer.valueOf(Build.VERSION.SDK_INT));
            return super.fitSystemWindows(rect2);
        }

        public int getCacheInsetsTop() {
            return this.f185220d;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i16, int i17) {
            try {
                super.onMeasure(i16, i17);
            } catch (ClassCastException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.HomeUI", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "my layout params %s %s", getLayoutParams(), getLayoutParams().getClass());
                int childCount = getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = getChildAt(i18);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "my child %s %s layout params %s %s", Integer.valueOf(i18), childAt, childAt.getLayoutParams(), childAt.getLayoutParams().getClass());
                }
                for (int i19 = 0; i19 < childCount; i19++) {
                    View childAt2 = getChildAt(i19);
                    if ((childAt2 instanceof ImageView) && childAt2.getId() == R.id.l3_ && childAt2.getLayoutParams() != null && (childAt2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && !(childAt2.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                        childAt2.setLayoutParams(new FrameLayout.LayoutParams(childAt2.getLayoutParams()));
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.HomeUI", "my child %s %s layout params %s %s", Integer.valueOf(i19), childAt2, childAt2.getLayoutParams(), childAt2.getLayoutParams().getClass());
                }
                super.onMeasure(i16, i17);
            }
        }

        public void setActionBarContainer(ViewGroup viewGroup) {
            this.f185222f = viewGroup;
        }

        public FitSystemWindowLayoutView(Context context) {
            super(context);
            this.f185221e = new Rect();
            this.f185222f = null;
        }
    }
}
