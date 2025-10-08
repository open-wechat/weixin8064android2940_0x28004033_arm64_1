package ai;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.accessibility.core.provider.TypeModifier;
import java.lang.ref.PhantomReference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class q0 extends Enum {

    /* renamed from: d */
    public static final /* synthetic */ q0[] f3596d;
    q0 EF0;

    static {
        m mVar = new m("ACTIVITY_CLIENT_RECORD__NEXT_IDLE", 0);
        final String str = "SPAN_CONTROLLER";
        final int i16 = 1;
        q0 q0Var = new q0(str, i16) { // from class: ai.x
            @Override // ai.q0
            public boolean a(int i17, String str2) {
                return i17 <= 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.widget.Editor$EasyEditSpanController", "this$0");
                s0Var.f3601e.getClass();
                s0Var.c("android.widget.Editor$SpanController", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str2 = "MEDIA_SESSION_LEGACY_HELPER__SINSTANCE";
        final int i17 = 2;
        q0 q0Var2 = new q0(str2, i17) { // from class: ai.i0
            @Override // ai.q0
            public boolean a(int i18, String str3) {
                return i18 == 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.media.session.MediaSessionLegacyHelper", "sInstance");
                s0Var.f3601e.getClass();
            }
        };
        final String str3 = "TEXT_LINE__SCACHED";
        final int i18 = 3;
        q0 q0Var3 = new q0(str3, i18) { // from class: ai.k0
            @Override // ai.q0
            public boolean a(int i19, String str4) {
                return i19 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.text.TextLine", "sCached");
                s0Var.f3601e.getClass();
            }
        };
        final String str4 = "BLOCKING_QUEUE";
        final int i19 = 4;
        q0 q0Var4 = new q0(str4, i19) { // from class: ai.l0
            @Override // ai.q0
            public boolean a(int i26, String str5) {
                return i26 <= 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.os.Message", "obj");
                s0Var.f3601e.getClass();
                s0Var.c("android.os.Message", "next");
                s0Var.f3601e.getClass();
                s0Var.c("android.os.Message", "target");
                s0Var.f3601e.getClass();
            }
        };
        final String str5 = "INPUT_METHOD_MANAGER__SERVED_VIEW";
        final int i26 = 5;
        q0 q0Var5 = new q0(str5, i26) { // from class: ai.m0
            @Override // ai.q0
            public boolean a(int i27, String str6) {
                return i27 >= 15 && i27 <= 26;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.view.inputmethod.InputMethodManager", "mNextServedView");
                s0Var.f3601e.getClass();
                s0Var.c("android.view.inputmethod.InputMethodManager", "mServedView");
                s0Var.f3601e.getClass();
                s0Var.c("android.view.inputmethod.InputMethodManager", "mServedInputConnection");
                s0Var.f3601e.getClass();
            }
        };
        final String str6 = "INPUT_METHOD_MANAGER__ROOT_VIEW";
        final int i27 = 6;
        q0 q0Var6 = new q0(str6, i27) { // from class: ai.n0
            @Override // ai.q0
            public boolean a(int i28, String str7) {
                return i28 >= 15 && i28 <= 23;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.view.inputmethod.InputMethodManager", "mCurRootView");
                s0Var.f3601e.getClass();
            }
        };
        final String str7 = "LAYOUT_TRANSITION";
        final int i28 = 7;
        q0 q0Var7 = new q0(str7, i28) { // from class: ai.o0
            @Override // ai.q0
            public boolean a(int i29, String str8) {
                return i29 >= 14 && i29 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.animation.LayoutTransition$1", "val$parent");
                s0Var.f3601e.getClass();
            }
        };
        final String str8 = "SPELL_CHECKER_SESSION";
        final int i29 = 8;
        q0 q0Var8 = new q0(str8, i29) { // from class: ai.p0
            @Override // ai.q0
            public boolean a(int i36, String str9) {
                return (i36 >= 16 && i36 <= 22) || i36 >= 24;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.view.textservice.SpellCheckerSession$1", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str9 = "ACTIVITY_CHOOSE_MODEL";
        final int i36 = 9;
        q0 q0Var9 = new q0(str9, i36) { // from class: ai.c
            @Override // ai.q0
            public boolean a(int i37, String str10) {
                return i37 > 14 && i37 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.support.v7.internal.widget.ActivityChooserModel", "mActivityChoserModelPolicy");
                s0Var.f3601e.getClass();
                s0Var.c("android.widget.ActivityChooserModel", "mActivityChoserModelPolicy");
                s0Var.f3601e.getClass();
            }
        };
        final String str10 = "SPEECH_RECOGNIZER";
        final int i37 = 10;
        q0 q0Var10 = new q0(str10, i37) { // from class: ai.d
            @Override // ai.q0
            public boolean a(int i38, String str11) {
                return i38 < 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.speech.SpeechRecognizer$InternalListener", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str11 = "ACCOUNT_MANAGER";
        final int i38 = 11;
        q0 q0Var11 = new q0(str11, i38) { // from class: ai.e
            @Override // ai.q0
            public boolean a(int i39, String str12) {
                return i39 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.accounts.AccountManager$AmsTask$Response", "this$1");
                s0Var.f3601e.getClass();
            }
        };
        final String str12 = "MEDIA_SCANNER_CONNECTION";
        final int i39 = 12;
        q0 q0Var12 = new q0(str12, i39) { // from class: ai.f
            @Override // ai.q0
            public boolean a(int i46, String str13) {
                return i46 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.media.MediaScannerConnection", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str13 = "USER_MANAGER__SINSTANCE";
        final int i46 = 13;
        q0 q0Var13 = new q0(str13, i46) { // from class: ai.g
            @Override // ai.q0
            public boolean a(int i47, String str14) {
                return i47 >= 16 && i47 <= 23;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.os.UserManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str14 = "APP_WIDGET_HOST_CALLBACKS";
        final int i47 = 14;
        q0 q0Var14 = new q0(str14, i47) { // from class: ai.h
            @Override // ai.q0
            public boolean a(int i48, String str15) {
                return i48 < 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.appwidget.AppWidgetHost$Callbacks", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str15 = "AUDIO_MANAGER";
        final int i48 = 15;
        q0 q0Var15 = new q0(str15, i48) { // from class: ai.i
            @Override // ai.q0
            public boolean a(int i49, String str16) {
                return i49 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.media.AudioManager$1", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str16 = "EDITTEXT_BLINK_MESSAGEQUEUE";
        final int i49 = 16;
        q0 q0Var16 = new q0(str16, i49) { // from class: ai.j
            @Override // ai.q0
            public boolean a(int i56, String str17) {
                return i56 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.widget.Editor$Blink", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str17 = "CONNECTIVITY_MANAGER__SINSTANCE";
        final int i56 = 17;
        q0 q0Var17 = new q0(str17, i56) { // from class: ai.k
            @Override // ai.q0
            public boolean a(int i57, String str18) {
                return i57 <= 23;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.net.ConnectivityManager", "sInstance");
                s0Var.f3601e.getClass();
            }
        };
        final String str18 = "INSTRUMENTATION_RECOMMEND_ACTIVITY";
        final int i57 = 18;
        q0 q0Var18 = new q0(str18, i57) { // from class: ai.l
            @Override // ai.q0
            public boolean a(int i58, String str19) {
                return "Meizu".equals(str19) && i58 >= 21 && i58 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.app.Instrumentation", "mRecommendActivity");
                s0Var.f3601e.getClass();
            }
        };
        final String str19 = "DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER";
        final int i58 = 19;
        q0 q0Var19 = new q0(str19, i58) { // from class: ai.n
            @Override // ai.q0
            public boolean a(int i59, String str20) {
                return "motorola".equals(str20) && i59 >= 19 && i59 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.app.admin.DevicePolicyManager$SettingsObserver", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str20 = "SPEN_GESTURE_MANAGER";
        final int i59 = 20;
        q0 q0Var20 = new q0(str20, i59) { // from class: ai.o
            @Override // ai.q0
            public boolean a(int i66, String str21) {
                return "samsung".equals(str21) && i66 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("com.samsung.android.smartclip.SpenGestureManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str21 = "GESTURE_BOOST_MANAGER";
        final int i66 = 21;
        q0 q0Var21 = new q0(str21, i66) { // from class: ai.p
            @Override // ai.q0
            public boolean a(int i67, String str22) {
                return "HUAWEI".equals(str22) && i67 >= 24 && i67 <= 26;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.gestureboost.GestureBoostManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str22 = "CLIPBOARD_UI_MANAGER__SINSTANCE";
        final int i67 = 22;
        q0 q0Var22 = new q0(str22, i67) { // from class: ai.q
            @Override // ai.q0
            public boolean a(int i68, String str23) {
                return "samsung".equals(str23) && i68 >= 19 && i68 <= 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.sec.clipboard.ClipboardUIManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str23 = "SEM_CLIPBOARD_MANAGER__MCONTEXT";
        final int i68 = 23;
        q0 q0Var23 = new q0(str23, i68) { // from class: ai.r
            @Override // ai.q0
            public boolean a(int i69, String str24) {
                return "samsung".equals(str24) && i69 >= 19 && i69 <= 24;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("com.samsung.android.content.clipboard.SemClipboardManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str24 = "SEM_EMERGENCY_MANAGER__MCONTEXT";
        final int i69 = 24;
        q0 q0Var24 = new q0(str24, i69) { // from class: ai.s
            @Override // ai.q0
            public boolean a(int i76, String str25) {
                return "samsung".equals(str25) && i76 >= 19 && i76 <= 24;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("com.samsung.android.emergencymode.SemEmergencyManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str25 = "BUBBLE_POPUP_HELPER__SHELPER";
        final int i76 = 25;
        q0 q0Var25 = new q0(str25, i76) { // from class: ai.t
            @Override // ai.q0
            public boolean a(int i77, String str26) {
                return "LGE".equals(str26) && i77 >= 19 && i77 <= 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.widget.BubblePopupHelper", "sHelper");
                s0Var.f3601e.getClass();
            }
        };
        final String str26 = "LGCONTEXT__MCONTEXT";
        final int i77 = 26;
        q0 q0Var26 = new q0(str26, i77) { // from class: ai.u
            @Override // ai.q0
            public boolean a(int i78, String str27) {
                return "LGE".equals(str27) && i78 == 21;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("com.lge.systemservice.core.LGContext", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str27 = "AW_RESOURCE__SRESOURCES";
        final int i78 = 27;
        q0 q0Var27 = new q0(str27, i78) { // from class: ai.v
            @Override // ai.q0
            public boolean a(int i79, String str28) {
                return "samsung".equals(str28) && i79 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                ((s0) r0Var).d("com.android.org.chromium.android_webview.AwResource", "sResources");
            }
        };
        final String str28 = "MAPPER_CLIENT";
        final int i79 = 28;
        q0 q0Var28 = new q0(str28, i79) { // from class: ai.w
            @Override // ai.q0
            public boolean a(int i86, String str29) {
                return "NVIDIA".equals(str29) && i86 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("com.nvidia.ControllerMapper.MapperClient$ServiceClient", "this$0");
                s0Var.f3601e.getClass();
            }
        };
        final String str29 = "TEXT_VIEW__MLAST_HOVERED_VIEW";
        final int i86 = 29;
        q0 q0Var29 = new q0(str29, i86) { // from class: ai.y
            @Override // ai.q0
            public boolean a(int i87, String str30) {
                return "samsung".equals(str30) && i87 >= 19 && i87 <= 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d(TypeModifier.TEXTVIEW_CLASS, "mLastHoveredView");
                s0Var.f3601e.getClass();
            }
        };
        final String str30 = "PERSONA_MANAGER";
        final int i87 = 30;
        q0 q0Var30 = new q0(str30, i87) { // from class: ai.z
            @Override // ai.q0
            public boolean a(int i88, String str31) {
                return "samsung".equals(str31) && i88 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.os.PersonaManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str31 = "RESOURCES__MCONTEXT";
        final int i88 = 31;
        q0 q0Var31 = new q0(str31, i88) { // from class: ai.a0
            @Override // ai.q0
            public boolean a(int i89, String str32) {
                return "samsung".equals(str32) && i89 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.content.res.Resources", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str32 = "VIEW_CONFIGURATION__MCONTEXT";
        final int i89 = 32;
        q0 q0Var32 = new q0(str32, i89) { // from class: ai.b0
            @Override // ai.q0
            public boolean a(int i96, String str33) {
                return "samsung".equals(str33) && i96 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.view.ViewConfiguration", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str33 = "SYSTEM_SENSOR_MANAGER_LENOVO";
        final int i96 = 33;
        q0 q0Var33 = new q0(str33, i96) { // from class: ai.c0
            @Override // ai.q0
            public boolean a(int i97, String str34) {
                return "LENOVO".equals(str34) && i97 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.hardware.SystemSensorManager", "mAppContextImpl");
                s0Var.f3601e.getClass();
            }
        };
        final String str34 = "AUDIO_MANAGER__MCONTEXT_STATIC";
        final int i97 = 34;
        q0 q0Var34 = new q0(str34, i97) { // from class: ai.d0
            @Override // ai.q0
            public boolean a(int i98, String str35) {
                return "samsung".equals(str35) && i98 == 19;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.media.AudioManager", "mContext_static");
                s0Var.f3601e.getClass();
            }
        };
        final String str35 = "ACTIVITY_MANAGER_MCONTEXT";
        final int i98 = 35;
        q0 q0Var35 = new q0(str35, i98) { // from class: ai.e0
            @Override // ai.q0
            public boolean a(int i99, String str36) {
                return "samsung".equals(str36) && i99 == 22;
            }

            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.d("android.app.ActivityManager", "mContext");
                s0Var.f3601e.getClass();
            }
        };
        final String str36 = "SOFT_REFERENCES";
        final int i99 = 36;
        q0 q0Var36 = new q0(str36, i99) { // from class: ai.f0
            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.b(WeakReference.class.getName());
                s0Var.a();
                s0Var.b(SoftReference.class.getName());
                s0Var.a();
                s0Var.b(PhantomReference.class.getName());
                s0Var.a();
                s0Var.b("java.lang.ref.Finalizer");
                s0Var.a();
                s0Var.b("java.lang.ref.FinalizerReference");
                s0Var.a();
            }
        };
        final String str37 = "FINALIZER_WATCHDOG_DAEMON";
        final int i100 = 37;
        q0 q0Var37 = new q0(str37, i100) { // from class: ai.g0
            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.getClass();
                t0 t0Var = new t0("any threads named ".concat("FinalizerWatchdogDaemon"));
                s0Var.f3601e = t0Var;
                s0Var.f3599c.put("FinalizerWatchdogDaemon", t0Var);
                s0Var.a();
            }
        };
        final String str38 = "MAIN";
        final int i101 = 38;
        q0 q0Var38 = new q0(str38, i101) { // from class: ai.h0
            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.getClass();
                t0 t0Var = new t0("any threads named ".concat(FlattProperty.PROC_MM));
                s0Var.f3601e = t0Var;
                s0Var.f3599c.put(FlattProperty.PROC_MM, t0Var);
                s0Var.a();
            }
        };
        final String str39 = "EVENT_RECEIVER__MMESSAGE_QUEUE";
        final int i102 = 39;
        f3596d = new q0[]{mVar, q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6, q0Var7, q0Var8, q0Var9, q0Var10, q0Var11, q0Var12, q0Var13, q0Var14, q0Var15, q0Var16, q0Var17, q0Var18, q0Var19, q0Var20, q0Var21, q0Var22, q0Var23, q0Var24, q0Var25, q0Var26, q0Var27, q0Var28, q0Var29, q0Var30, q0Var31, q0Var32, q0Var33, q0Var34, q0Var35, q0Var36, q0Var37, q0Var38, new q0(str39, i102) { // from class: ai.j0
            @Override // ai.q0
            public void b(r0 r0Var) {
                s0 s0Var = (s0) r0Var;
                s0Var.c("android.view.Choreographer$FrameDisplayEventReceiver", "mMessageQueue");
                s0Var.a();
            }
        }};
    }

    public q0(String str, int i16, m mVar) {
        super(str, i16);
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f3596d.clone();
    }

    public boolean a(int i16, String str) {
        return true;
    }

    public abstract void b(r0 r0Var);
}
