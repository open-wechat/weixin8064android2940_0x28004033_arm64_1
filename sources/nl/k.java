package nl;

import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class k extends Enum {
    public static final k A;
    public static final k B;
    public static final k C;
    public static final k D;
    public static final k E;
    public static final k F;
    public static final k G;
    public static final k H;
    public static final k I;

    /* renamed from: J */
    public static final k f312556J;
    public static final k K;
    public static final k L;
    public static final k M;
    public static final k N;
    public static final k P;
    public static final k Q;
    public static final k R;
    public static final k S;
    public static final k T;
    public static final k U;
    public static final k V;
    public static final k W;
    public static final k X;
    public static final k Y;
    public static final k Z;

    /* renamed from: f */
    public static final k f312557f;

    /* renamed from: g */
    public static final k f312558g;

    /* renamed from: h */
    public static final k f312559h;

    /* renamed from: i */
    public static final k f312560i;

    /* renamed from: l1 */
    public static final k f312561l1;

    /* renamed from: m */
    public static final k f312562m;

    /* renamed from: n */
    public static final k f312563n;

    /* renamed from: o */
    public static final k f312564o;

    /* renamed from: p */
    public static final k f312565p;

    /* renamed from: p0 */
    public static final k f312566p0;

    /* renamed from: p1 */
    public static final k f312567p1;

    /* renamed from: q */
    public static final k f312568q;

    /* renamed from: q1 */
    public static final k f312569q1;

    /* renamed from: r */
    public static final k f312570r;

    /* renamed from: r1 */
    public static final k f312571r1;

    /* renamed from: s */
    public static final k f312572s;

    /* renamed from: s1 */
    public static final k f312573s1;

    /* renamed from: t */
    public static final k f312574t;

    /* renamed from: t1 */
    public static final k f312575t1;

    /* renamed from: u */
    public static final k f312576u;

    /* renamed from: u1 */
    public static final k f312577u1;

    /* renamed from: v */
    public static final k f312578v;

    /* renamed from: v1 */
    public static final k f312579v1;

    /* renamed from: w */
    public static final k f312580w;

    /* renamed from: w1 */
    public static final k f312581w1;

    /* renamed from: x */
    public static final k f312582x;

    /* renamed from: x0 */
    public static final k f312583x0;

    /* renamed from: x1 */
    public static final k f312584x1;

    /* renamed from: y */
    public static final k f312585y;

    /* renamed from: y0 */
    public static final k f312586y0;

    /* renamed from: y1 */
    public static final k f312587y1;

    /* renamed from: z */
    public static final k f312588z;

    /* renamed from: z1 */
    public static final /* synthetic */ k[] f312589z1;

    /* renamed from: d */
    public final String f312590d;

    /* renamed from: e */
    public final String f312591e;

    static {
        k kVar = new k("BatteryCanaryWithProcScope", 0, "clicfg_battery_canary_scope_proc", "0");
        f312557f = kVar;
        k kVar2 = new k("ReportViaPush", 1, "clicfg_battery_report_via_push", "0");
        f312558g = kVar2;
        k kVar3 = new k("AudioPowerInspect", 2, "clicfg_battery_audio_power_inspect", "1");
        f312559h = kVar3;
        k kVar4 = new k("AccPowerChargeRatio", 3, "clicfg_battery_power_charge_ratio", PayuSecureEncrypt.ENCRYPT_VERSION_HASH);
        f312560i = kVar4;
        k kVar5 = new k("AccPowerHeathStatsUsefulOnly", 4, "clicfg_battery_power_useful_only", "1");
        f312562m = kVar5;
        k kVar6 = new k("BatteryCpuAlertEnable", 5, "clicfg_battery_cpu_alert_enable", "1");
        f312563n = kVar6;
        k kVar7 = new k("BatteryOverHeatEnable", 6, "clicfg_battery_over_heat_enable", "1");
        k kVar8 = new k("CollectUiCallStack", 7, "clicfg_batt_collect_ui_callstack", "1");
        f312564o = kVar8;
        k kVar9 = new k("CallStackSampplerEnable", 8, "clicfg_batt_callstack_smapler_enable", "1");
        f312565p = kVar9;
        k kVar10 = new k("CallStackSampplerDump", 9, "clicfg_batt_callstack_smapler_dump", "1");
        f312568q = kVar10;
        k kVar11 = new k("ProcessTrackerEnable", 10, "clicfg_batt_process_tracker_enable", "0");
        f312570r = kVar11;
        k kVar12 = new k("BinderTrackerEnable", 11, "clicfg_batt_binder_tracker_enable", "0");
        f312572s = kVar12;
        k kVar13 = new k("PoolTaskTrackerEnable", 12, "clicfg_batt_task_tracker_enable", "0");
        f312574t = kVar13;
        k kVar14 = new k("NetworkTrackerEnable", 13, "clicfg_batt_network_tracker_enable", "0");
        f312576u = kVar14;
        k kVar15 = new k("NetSceneTrackerEnable", 14, "clicfg_batt_cgi_tracker_enable", "0");
        f312578v = kVar15;
        k kVar16 = new k("NetSceneQueueTrackerEnable", 15, "clicfg_batt_cgi_queue_tracker_enable", "0");
        f312580w = kVar16;
        k kVar17 = new k("NetSceneProfilerEnable", 16, "clicfg_batt_cgi_profiler_enable", "0");
        f312582x = kVar17;
        k kVar18 = new k("AdpfTransferCalcWx", 17, "clicfg_batt_adpf_transfer_calcwx", "0");
        f312585y = kVar18;
        k kVar19 = new k("AdpfForegroundRestrict", 18, "clicfg_batt_adpf_fg_restrict", "1");
        k kVar20 = new k("BatteryChargeApiMode", 19, "clicfg_batt_charge_api_mode", "1");
        f312588z = kVar20;
        k kVar21 = new k("TheadProfilerPoolMerge", 20, "clicfg_batt_threads_pool_merge", "1");
        A = kVar21;
        k kVar22 = new k("ProcRecycleDefEnable", 21, "clicfg_batt_proc_life_def_enable", "0");
        B = kVar22;
        q.a().getClass();
        k kVar23 = new k("ProcRecycleForceDisable", 22, "clicfg_batt_proc_life_force_disable", "0");
        C = kVar23;
        k kVar24 = new k("ProcRecycleBgEnable", 23, "clicfg_batt_proc_life_post_recycle", "1");
        D = kVar24;
        k kVar25 = new k("ProcRecycleContinuousEnable", 24, "clicfg_batt_proc_life_continuous_recycle", "1");
        E = kVar25;
        k kVar26 = new k("ProcRecycleDeepBgEnable", 25, "clicfg_batt_proc_life_deepbg_recycle", "1");
        F = kVar26;
        k kVar27 = new k("ProcRecycleDeepBgPostMin", 26, "clicfg_batt_proc_life_deepbg_postmin", q.a().f312549d);
        G = kVar27;
        k kVar28 = new k("ProcRecyclePeriodicalMaxMin", 27, "clicfg_batt_proc_life_periodical_maxmin", PayuSecureEncrypt.ENCRYPT_VERSION_HASH);
        H = kVar28;
        q.a().getClass();
        k kVar29 = new k("ProcRecycleStartUpLower", 28, "clicfg_batt_proc_life_startup_lower", "0");
        I = kVar29;
        k kVar30 = new k("ProcRecycleStartUpUpper", 29, "clicfg_batt_proc_life_startup_upper", q.a().f312550e);
        f312556J = kVar30;
        k kVar31 = new k("ProcRecycleModelBanned", 30, "clicfg_batt_proc_life_model_ban", "PGU110");
        K = kVar31;
        k kVar32 = new k("ProcRecycleRuleHeavy", 31, "clicfg_batt_proc_life_rule_heavy", q.a().f312551f);
        L = kVar32;
        q.a().getClass();
        k kVar33 = new k("ProcRecycleRuleChange1AddRetry", 32, "clicfg_batt_proc_life_rule_1_retry", "1");
        M = kVar33;
        k kVar34 = new k("ProcRecycleRuleChange2Periodical", 33, "clicfg_batt_proc_life_rule_2_periodical", q.a().f312552g);
        N = kVar34;
        k kVar35 = new k("ProcCpuTimeCollectSec", 34, "clicfg_batt_proc_life_collect_cpu_second", "0");
        P = kVar35;
        k kVar36 = new k("AddMsgLocker", 35, "clicfg_batt_add_msg_locker_enable", "1");
        Q = kVar36;
        k kVar37 = new k("PushToMain", 36, "clicfg_batt_push_to_main_enable", "1");
        R = kVar37;
        k kVar38 = new k("PushToMainDisorderFixUp", 37, "clicfg_batt_push_to_main_disorder_fixup", "0");
        S = kVar38;
        k kVar39 = new k("PushToMainWakeLockReentrantGuard", 38, "clicfg_batt_push_to_main_wakelock_reentrant_guard", "1");
        T = kVar39;
        k kVar40 = new k("PushToMainWakeLockIpcGuard", 39, "clicfg_batt_push_to_main_wakelock_ipc_guard", "0");
        U = kVar40;
        k kVar41 = new k("MsgNotifyWordingFixUp", 40, "clicfg_batt_msg_notify_word_fixup", "1");
        V = kVar41;
        k kVar42 = new k("AutoLightPushPostMin", 41, "clicfg_batt_auto_light_push_postmin", "-1");
        W = kVar42;
        k kVar43 = new k("AutoLightPushPostMinNotify", 42, "clicfg_batt_auto_light_push_notify", "1");
        X = kVar43;
        k kVar44 = new k("AutoLightPushAsBypass", 43, "clicfg_batt_auto_light_push_as_bypass", "1");
        Y = kVar44;
        k kVar45 = new k("HibernateCheckPeriodMin", 44, "clicfg_batt_hinbernate_check_period_min", PayuSecureEncrypt.ENCRYPT_VERSION_HASH);
        Z = kVar45;
        k kVar46 = new k("MarsConfigABTest", 45, "clicfg_batt_mars_cfg_abtest", "0");
        f312566p0 = kVar46;
        k kVar47 = new k("CompatWifiInfoHookEnable", 46, "clicfg_batt_wifi_info_hook", "1");
        f312583x0 = kVar47;
        k kVar48 = new k("CompatCaptureLogcat", 47, "clicfg_compat_capture_logcat_enable", "0");
        k kVar49 = new k("CompatCameraErrAlert", 48, "clicfg_compat_camera_err_alert", "1");
        f312586y0 = kVar49;
        k kVar50 = new k("CompatCameraErrRetry", 49, "clicfg_compat_camera_err_retry", "1");
        f312561l1 = kVar50;
        k kVar51 = new k("CompatMmkvTrimOnOverSize", 50, "clicfg_compat_mmkv_excceed_trim", "0");
        f312567p1 = kVar51;
        k kVar52 = new k("CompatFileManagerProviderGrantRead", 51, "clicfg_compat_filemanager_provider_grant_read", "1");
        f312569q1 = kVar52;
        k kVar53 = new k("CompatSdcardErrorTipsEnable", 52, "clicfg_compat_sdcard_error_tips_enable", "1");
        f312571r1 = kVar53;
        k kVar54 = new k("CompatFcmTokenRefreshing", 53, "clicfg_compat_fcm_token_refresh", "1");
        f312573s1 = kVar54;
        k kVar55 = new k("CompatPizzaWorkerAdapting", 54, "clicfg_compat_pizza_worker_adapting", "1");
        f312575t1 = kVar55;
        k kVar56 = new k("CompatPizzaWorkerOutOfNetSceneQueue", 55, "clicfg_compat_pizza_worker_out_nsq", "0");
        f312577u1 = kVar56;
        k kVar57 = new k("CompatNetsceneQueueBiggerSize", 56, "clicfg_compat_nsq_bigger_size", "1");
        f312579v1 = kVar57;
        k kVar58 = new k("CompatNetsceneQueueSpecificeBuckets", 57, "clicfg_compat_nsq_specific_buckets", "50");
        f312581w1 = kVar58;
        k kVar59 = new k("CompatSignalHookTtlHours", 58, "clicfg_compat_signal_hook_ttl_hours", "1");
        f312584x1 = kVar59;
        k kVar60 = new k("VoipClearAppTask", 59, "clicfg_batt_voip_clear_apptask_enable", "1");
        f312587y1 = kVar60;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9, kVar10, kVar11, kVar12, kVar13, kVar14, kVar15, kVar16, kVar17, kVar18, kVar19, kVar20, kVar21, kVar22, kVar23, kVar24, kVar25, kVar26, kVar27, kVar28, kVar29, kVar30, kVar31, kVar32, kVar33, kVar34, kVar35, kVar36, kVar37, kVar38, kVar39, kVar40, kVar41, kVar42, kVar43, kVar44, kVar45, kVar46, kVar47, kVar48, kVar49, kVar50, kVar51, kVar52, kVar53, kVar54, kVar55, kVar56, kVar57, kVar58, kVar59, kVar60, new k("Raw", 60, "", "0")};
        f312589z1 = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, String str2, String str3) {
        super(str, i16);
        this.f312590d = str2;
        this.f312591e = str3;
    }

    public static /* synthetic */ boolean j(k kVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBool");
        }
        if ((i16 & 1) != 0) {
            str = kVar.f312591e;
        }
        return kVar.i(str);
    }

    public static /* synthetic */ long l(k kVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDigit");
        }
        if ((i16 & 1) != 0) {
            str = kVar.f312591e;
        }
        return kVar.k(str);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f312589z1.clone();
    }

    public final String a(String key, String defVal) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defVal, "defVal");
        if (!(key.length() == 0)) {
            if (!(defVal.length() == 0)) {
                qy1.d dVarG = qy1.d.g();
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale, "getDefault(...)");
                String lowerCase = key.toLowerCase(locale);
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                return dVarG.j(lowerCase, defVal, true, true);
            }
        }
        throw new IllegalStateException("Illegal args: " + key + " - " + defVal);
    }

    public final boolean h() {
        return j(this, null, 1, null);
    }

    public final boolean i(String defVal) {
        kotlin.jvm.internal.o.g(defVal, "defVal");
        return kotlin.jvm.internal.o.b(a(this.f312590d, defVal), "1");
    }

    public final long k(String defVal) {
        Long lH;
        kotlin.jvm.internal.o.g(defVal, "defVal");
        String strA = a(this.f312590d, defVal);
        if (strA == null || (lH = wk5.h0.h(strA)) == null) {
            return 0L;
        }
        return lH.longValue();
    }
}
