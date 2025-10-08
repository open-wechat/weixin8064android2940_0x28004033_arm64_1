package m44;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTeenModeChangeEvent;
import com.tencent.mm.plugin.teenmode.ui.AuthorizationDetailUI;
import com.tencent.mm.plugin.teenmode.ui.AuthorizationRequestUI;
import com.tencent.mm.plugin.teenmode.ui.BindGuardianMsgUI;
import com.tencent.mm.plugin.teenmode.ui.SettingsSysTeenModeIntro;
import com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeIntro;
import com.tencent.mm.plugin.teenmode.ui.y5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import nt0.kc;
import pp2.f5;
import r53.i3;
import tw4.u7;
import wq4.nh5;
import wq4.pw2;
import wq4.tq3;
import wq4.uq3;

@cv4.b
/* loaded from: classes7.dex */
public class t1 extends bv4.w implements l44.a0 {

    /* renamed from: h */
    public String f302564h;

    /* renamed from: d */
    public int f302560d = 0;

    /* renamed from: e */
    public final Set f302561e = new CopyOnWriteArraySet();

    /* renamed from: f */
    public boolean f302562f = false;

    /* renamed from: g */
    public boolean f302563g = false;

    /* renamed from: i */
    public int f302565i = 1;

    /* renamed from: m */
    public final Map f302566m = new HashMap();

    /* renamed from: n */
    public final HashMap f302567n = new HashMap();

    public static void aa(Activity activity, int i16, int i17, String bizKey, String str, String str2, String str3, boolean z16, l44.z zVar) {
        Intent intent = new Intent(activity, (Class<?>) AuthorizationRequestUI.class);
        da(i17, bizKey, str, str2, str3, intent, z16);
        oh5.g gVar = c.f302471a;
        kotlin.jvm.internal.o.g(bizKey, "bizKey");
        if (zVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AuthorizationReqCallbackMgr", "addCallback bizType:" + i17 + " bizKey:" + bizKey, null);
            ((Map) ((oh5.n) c.f302471a).getValue()).put(i17 + '#' + bizKey, zVar);
        }
        if (i16 > 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "doJumpToSendAuthorizationReqUI", "(Landroid/app/Activity;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/tencent/mm/plugin/teenmode/api/ITeenModeService$AuthorizationReqResultCallback;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "doJumpToSendAuthorizationReqUI", "(Landroid/app/Activity;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/tencent/mm/plugin/teenmode/api/ITeenModeService$AuthorizationReqResultCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "doJumpToSendAuthorizationReqUI", "(Landroid/app/Activity;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/tencent/mm/plugin/teenmode/api/ITeenModeService$AuthorizationReqResultCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void da(int i16, String str, String str2, String str3, String str4, Intent intent, boolean z16) {
        intent.putExtra("intent_extra_type", i16);
        intent.putExtra("intent_extra_key", str);
        intent.putExtra("intent_extra_title", str2);
        intent.putExtra("intent_extra_digest", str3);
        intent.putExtra("intent_extra_content", str4);
        intent.putExtra("intent_extra_can_auth", z16);
    }

    @Override // l44.a0
    public boolean A2() {
        boolean zN1 = x8.n1(Boolean.valueOf(rg0.j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_SYSTEM_STATE_BOOLEAN_SYNC, false)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "isSysTeenMode:" + zN1, null);
        return zN1;
    }

    @Override // l44.a0
    public boolean Aa() {
        return !Boolean.valueOf(nt0.b2.X()).booleanValue();
    }

    @Override // l44.a0
    public void B7(Context context, String str, String str2, String str3, long j16, int i16, boolean z16) {
        if (!z16 || !nt0.b2.X()) {
            ga(context, str, str2, str3, j16, i16);
            return;
        }
        e2 e2Var = new e2(this, context, str, str2, str3, j16, i16);
        f2 f2Var = new f2(this, context, str, str2, str3, j16, i16);
        tq3 tq3Var = new tq3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 19502;
        lVar.f66576c = "/cgi-bin/micromsg-bin/isadultage";
        lVar.f66574a = tq3Var;
        lVar.f66575b = new uq3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().s(new g2(this, e2Var, f2Var));
    }

    @Override // l44.a0
    public void Bc(l44.g0 g0Var) {
        if (g0Var != null) {
            ((CopyOnWriteArraySet) this.f302561e).remove(g0Var);
        }
    }

    @Override // l44.a0
    public void Cc(l44.g0 g0Var) {
        if (g0Var != null) {
            ((CopyOnWriteArraySet) this.f302561e).add(g0Var);
        }
    }

    @Override // l44.a0
    public int D3() {
        int iR = rg0.j1.u().d().r(y2.USERINFO_SETTING_TEEN_MODE_BIZ_ACCT_RANGE_INT_SYNC, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "getBizAcctOption, option:%s", Integer.valueOf(iR));
        return iR;
    }

    @Override // l44.a0
    public int De() {
        if (!isTeenMode()) {
            return 1;
        }
        if (Aa()) {
            return rg0.j1.u().d().r(y2.USERINFO_SETTING_TEEN_MODE_EMOTICON_RANGE_INT_SYNC, 0);
        }
        return 2;
    }

    @Override // l44.a0
    public void Ee(boolean z16) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strJ;
        boolean zG;
        if (!rg0.j1.a() || nt0.b2.X() || !o44.x.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "trySyncTeenMode skip", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "onSysContentChange skip enableSysTeenModeXLab:" + o44.x.d(), null);
            return;
        }
        if (x8.q1((Integer) rg0.j1.u().d().l(15, null)) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "trySyncTeenMode no init skip", null);
            return;
        }
        requireAccountInitialized();
        boolean zFa = fa();
        boolean zA2 = A2();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "sysTeenModeState: %s, curSysTeenModeState: %s", Boolean.valueOf(zFa), Boolean.valueOf(zA2));
        boolean z17 = true;
        if (zFa != zA2 || this.f302562f) {
            this.f302562f = false;
            rg0.j1.u().d().x(y2.USERINFO_SETTING_TEEN_MODE_SYSTEM_STATE_BOOLEAN_SYNC, Boolean.valueOf(zFa));
            boolean zIsTeenMode = isTeenMode();
            if (rg0.j1.a()) {
                strJ = rg0.j1.b().j();
                kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
            } else {
                strJ = "default";
            }
            r4 r4VarH = r4.H("MicroMsg.TeenModeStatusManager_".concat(strJ));
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            r4VarH.putBoolean("MMKVKey_ManuallyClose", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeStatusManager", "resetManuallyClose:false", null);
            if (zFa == zIsTeenMode) {
                fe();
            } else if (zFa) {
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                y2 y2Var = y2.USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC;
                if (!r2VarD.o(y2Var, false)) {
                    com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                    Boolean bool = Boolean.TRUE;
                    r2VarD2.x(y2Var, bool);
                    rg0.j1.u().d().x(y2.USERINFO_SETTING_TEEN_MODE_AGE_NEED_NOTICE_STATE_BOOLEAN_SYNC, bool);
                    rg0.j1.u().d().x(y2.USERINFO_SETTING_TEEN_MODE_ENABLE_BY_SYS_BOOLEAN_SYNC, bool);
                    ((t1) bv4.n0.c(t1.class)).d4();
                    l44.a0.getService().m(35);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC set", null);
                    if (z16 && x8.q1((Integer) rg0.j1.u().d().l(15, null)) != 0) {
                        this.f302563g = true;
                        ((rd5.t0) rd5.t0.f344539d).B(new z1(this));
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "startActivity SettingsSysTeenModeIntro 1", null);
                y5 y5Var = new y5();
                y5Var.u(false);
                String strL = com.tencent.mm.app.x.l();
                if ((strL == null || strL.contains("LauncherUI") || strL.contains("WechatSplashActivity")) ? false : true) {
                    Intent intent = new Intent();
                    intent.setClassName(getContext(), "com.tencent.mm.ui.LauncherUI");
                    intent.addFlags(67108864);
                    kn4.a aVar = new kn4.a();
                    aVar.p("com.tencent.mm.plugin.teenmode.ui.SettingsSysTeenModeIntro");
                    aVar.s("IntentKey_TeenModeIntroData");
                    aVar.r(y5Var.toXml());
                    m45.d.c(intent, aVar);
                    Context context = getContext();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "trySyncTeenMode", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "trySyncTeenMode", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    Intent intentAddFlags = new Intent(a3.f181960a, (Class<?>) SettingsSysTeenModeIntro.class).addFlags(268435456);
                    intentAddFlags.putExtra("IntentKey_TeenModeIntroData", y5Var.toXml());
                    Context context2 = getContext();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intentAddFlags);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "trySyncTeenMode", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context2, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "trySyncTeenMode", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        } else {
            fe();
        }
        requireAccountInitialized();
        try {
            if (this.f302563g) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "tryShowNotice skip! hasTryKill", null);
                return;
            }
            if (!com.tencent.mm.app.x.INSTANCE.f51246n) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "tryShowNotice skip! isAppForeground = false", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "tryShowNotice", null);
            com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
            y2 y2Var2 = y2.USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC;
            boolean zN1 = x8.n1(Boolean.valueOf(r2VarD3.o(y2Var2, false)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "tryShowNotice: " + zN1, null);
            if (zN1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "age change set need notice", null);
                com.tencent.mm.storage.r2 r2VarD4 = rg0.j1.u().d();
                Boolean bool2 = Boolean.FALSE;
                r2VarD4.x(y2Var2, bool2);
                com.tencent.mm.storage.r2 r2VarD5 = rg0.j1.u().d();
                y2 y2Var3 = y2.USERINFO_SETTING_TEEN_MODE_AGE_NEED_NOTICE_STATE_BOOLEAN_SYNC;
                if (r2VarD5.o(y2Var3, false)) {
                    o44.x xVar = o44.x.f316524a;
                    zG = xVar.g(a3.f181960a);
                    xVar.h(a3.f181960a);
                    rg0.j1.u().d().x(y2Var3, bool2);
                } else {
                    zG = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "age notice showNotice isNeedShowAgeNotice: %s", Boolean.valueOf(zG));
                y5 y5Var2 = new y5();
                y5Var2.u(true);
                y5Var2.t(zG);
                String strL2 = com.tencent.mm.app.x.l();
                if (strL2 == null || strL2.contains("LauncherUI") || strL2.contains("WechatSplashActivity")) {
                    z17 = false;
                }
                if (!z17) {
                    Intent intentAddFlags2 = new Intent(a3.f181960a, (Class<?>) SettingsSysTeenModeIntro.class).addFlags(268435456);
                    intentAddFlags2.putExtra("IntentKey_TeenModeIntroData", y5Var2.toXml());
                    Context context3 = a3.f181960a;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intentAddFlags2);
                    Collections.reverse(arrayList3);
                    ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "tryShowNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context3.startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(context3, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "tryShowNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                Intent intent2 = new Intent();
                intent2.setClassName(getContext(), "com.tencent.mm.ui.LauncherUI");
                intent2.addFlags(67108864);
                kn4.a aVar2 = new kn4.a();
                aVar2.p("com.tencent.mm.plugin.teenmode.ui.SettingsSysTeenModeIntro");
                aVar2.s("IntentKey_TeenModeIntroData");
                aVar2.r(y5Var2.toXml());
                m45.d.c(intent2, aVar2);
                Context context4 = getContext();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(intent2);
                Collections.reverse(arrayList4);
                ie0.a.d(context4, arrayList4.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "tryShowNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context4.startActivity((Intent) arrayList4.get(0));
                ie0.a.f(context4, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "tryShowNotice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeService", e16.getMessage(), null);
        }
    }

    @Override // l44.a0
    public boolean F1(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar, DialogInterface.OnDismissListener onDismissListener) {
        if (i16 == 1) {
            return ma(activity, 0, i17, str, onDismissListener);
        }
        if (i16 == 2) {
            return O5(activity, i17, str, str2, str3, str4, bArr, hVar);
        }
        return false;
    }

    @Override // l44.a0
    public d3 Hd() {
        Cursor cursorJ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().J(1073741824, false);
        d3 d3Var = null;
        while (cursorJ.moveToNext()) {
            d3Var = new d3();
            d3Var.convertFrom(cursorJ);
        }
        cursorJ.close();
        return d3Var;
    }

    @Override // l44.a0
    public boolean Id(int i16, String str) {
        l44.e0 e0VarX0 = n44.j.f308728a.a().x0(i16, str, 0L);
        return !h9(i16).b(e0VarX0.field_time, kc.a()) && nt0.w1.s().equals(e0VarX0.field_wardUserName);
    }

    @Override // l44.a0
    public void K2(Context context) {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        ((l44.a0) bv4.n0.c(l44.a0.class)).db(1);
        ((l44.a0) bv4.n0.c(l44.a0.class)).m(1);
        this.f302564h = null;
        this.f302565i = 1;
        if (zIsTeenMode) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).L4(context);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SettingsTeenModeIntro.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "enterTeenModeMainUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "enterTeenModeMainUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // l44.a0
    public void Kb(Activity activity, int i16, String str, String str2, String str3, String str4) {
        aa(activity, 0, i16, str, str2, str3, str4, true, null);
    }

    @Override // l44.a0
    public void L4(Context context) {
        if (!(context instanceof MMFragmentActivity)) {
            new c1().j().s(new b2(this, tw4.e1.P(context, "", context.getString(R.string.ggd), true, false, null), context));
        } else {
            MMFragmentActivity context2 = (MMFragmentActivity) context;
            kotlin.jvm.internal.o.g(context2, "context");
            kotlinx.coroutines.l.d(us4.m.b(context2), null, null, new o44.u(context2, null, null), 3, null);
        }
    }

    @Override // l44.a0
    public void Nf(Context context, String str, String str2, long j16, long j17, String str3, String str4, Boolean bool) {
        Intent intent = new Intent(context, (Class<?>) AuthorizationDetailUI.class);
        intent.putExtra("intent_extra_msg_content", str3);
        intent.putExtra("intent_extra_cdn_img_path", str4);
        intent.putExtra("intent_extra_guardian_username", str);
        intent.putExtra("intent_extra_ward_username", str2);
        intent.putExtra("intent_extra_request_time", j16);
        intent.putExtra("intent_extra_msg_svrid", j17);
        intent.putExtra("intent_extra_need_anim", bool);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToAuthorizationMsgUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToAuthorizationMsgUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // l44.a0
    public boolean O5(Context context, int i16, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar) {
        d3 d3VarHd = Hd();
        if (d3VarHd == null) {
            return false;
        }
        f5 f5Var = (f5) bv4.n0.c(f5.class);
        ((w6) f5Var).vg(context, d3VarHd.h1(), context.getString(R.string.jqi) + str2, true, context.getString(R.string.ya), new v1(this, str2, str3, i16, str, str4, d3VarHd, bArr, context, hVar), null);
        return true;
    }

    @Override // l44.a0
    public int Ob() {
        return rg0.j1.u().d().r(y2.USERINFO_SETTING_TEEN_MODE_MINI_PROGRAM_RANGE_INT_SYNC, 0);
    }

    @Override // l44.a0
    public void R4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "disableTeenMode", null);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_SETTING_TEEN_MODE_STATE_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        r2VarD.x(y2Var, bool);
        rg0.j1.u().d().x(y2.USERINFO_SETTING_TEEN_MODE_ENABLE_BY_SYS_BOOLEAN_SYNC, bool);
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        ((l44.a0) bv4.n0.c(l44.a0.class)).m(4);
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 59;
        pw2Var.f407715e = 2;
        if (this.f302564h != null) {
            nh5 nh5Var = new nh5();
            pw2Var.f407716f = nh5Var;
            nh5Var.d(this.f302564h.getBytes());
        }
        pw2Var.f407717g = this.f302565i;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
    }

    @Override // l44.a0
    public l44.c Ud(int i16) {
        Map map = this.f302566m;
        l44.c cVar = (l44.c) ((HashMap) map).get(Integer.valueOf(i16));
        if (cVar != null) {
            return cVar;
        }
        l44.b0[] b0VarArr = {null};
        zq.g.a(l44.b0.class, Integer.valueOf(i16), new w1(this, b0VarArr));
        l44.b0 b0Var = b0VarArr[0];
        if (b0Var != null) {
            return b0Var;
        }
        l44.c cVar2 = (l44.c) ((HashMap) map).get(Integer.MAX_VALUE);
        if (cVar2 != null) {
            return cVar2;
        }
        l44.b0[] b0VarArr2 = {null};
        zq.g.a(l44.b0.class, Integer.MAX_VALUE, new x1(this, b0VarArr2));
        return b0VarArr2[0];
    }

    @Override // l44.a0
    public void V2(int i16, l44.d dVar) {
        this.f302567n.put(Integer.valueOf(i16), dVar);
    }

    @Override // l44.a0
    public void Vb(int i16, l44.c cVar) {
        ((HashMap) this.f302566m).put(Integer.valueOf(i16), cVar);
    }

    @Override // l44.a0
    public void Wa(String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strJ;
        if (!rg0.j1.a() || nt0.b2.X() || !o44.x.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "onSysContentChange skip account:" + rg0.j1.a(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "onSysContentChange skip enableSysTeenModeXLab:" + o44.x.d(), null);
            return;
        }
        if (str.equals(Settings.Secure.getUriFor("minors_mode_enabled").getPath())) {
            boolean zFa = fa();
            boolean zA2 = A2();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "startWatchingMinorsModeState sys teen mode onchange, newState: %s oldState:%s", Boolean.valueOf(zFa), Boolean.valueOf(zA2));
            if (zFa != zA2 && zFa != ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                if (zFa && !x8.n1(Boolean.valueOf(rg0.j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC, false)))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC set startWatchingMinorsModeState", null);
                    if (x8.q1((Integer) rg0.j1.u().d().l(15, null)) != 0) {
                        this.f302563g = true;
                        ((rd5.t0) rd5.t0.f344539d).B(new z1(this));
                    }
                } else if (com.tencent.mm.app.x.INSTANCE.f51246n) {
                    Ee(false);
                }
            }
            this.f302562f = true;
            if (rg0.j1.a()) {
                strJ = rg0.j1.b().j();
                kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
            } else {
                strJ = "default";
            }
            r4 r4VarH = r4.H("MicroMsg.TeenModeStatusManager_".concat(strJ));
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            r4VarH.putBoolean("MMKVKey_ManuallyClose", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeStatusManager", "resetManuallyClose:false", null);
        }
    }

    @Override // l44.a0
    public int X7() {
        return rg0.j1.u().d().r(y2.USERINFO_SETTING_TEEN_MODE_FINDER_RANGE_INT_SYNC, 2);
    }

    @Override // l44.a0
    public void b8(Context context) {
        Context context2 = a3.f181960a;
        u7.i(context2, context2.getString(R.string.jt2), R.raw.icons_outlined_umbrella);
    }

    @Override // l44.a0
    public void d4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "enableTeenMode", null);
        rg0.j1.u().d().x(y2.USERINFO_SETTING_TEEN_MODE_STATE_BOOLEAN_SYNC, Boolean.TRUE);
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        FinderTeenModeChangeEvent finderTeenModeChangeEvent = new FinderTeenModeChangeEvent();
        finderTeenModeChangeEvent.f51677g.f213412a = 1;
        finderTeenModeChangeEvent.e();
        ((l44.a0) bv4.n0.c(l44.a0.class)).m(5);
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 59;
        pw2Var.f407715e = 1;
        if (((t1) bv4.n0.c(t1.class)).f302564h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "enableTeenMode: set ticket", null);
            nh5 nh5Var = new nh5();
            pw2Var.f407716f = nh5Var;
            nh5Var.d(((t1) bv4.n0.c(t1.class)).f302564h.getBytes());
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeService", "enableTeenMode: ticket null", null);
        }
        pw2Var.f407717g = ((t1) bv4.n0.c(t1.class)).f302565i;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
    }

    @Override // l44.a0
    public void db(int i16) {
        this.f302560d = i16;
    }

    public boolean fa() {
        boolean z16 = false;
        try {
            if (Settings.Secure.getInt(a3.f181960a.getContentResolver(), "minors_mode", 0) == 1) {
                if (Settings.Secure.getInt(a3.f181960a.getContentResolver(), "minors_mode_enabled", 0) == 1) {
                    z16 = true;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeService", "getSysTeenMode end", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeService", "Setting not found: " + e16.getMessage(), null);
        }
        return z16;
    }

    @Override // l44.a0
    public void fe() {
        if (!isTeenMode() || !A2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "checkShowOnlyAgeChange skip! not in teenmode", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "checkShowOnlyAgeChange", null);
        if (x8.n1(Boolean.valueOf(rg0.j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_AGE_NEED_NOTICE_STATE_BOOLEAN_SYNC, false)))) {
            return;
        }
        Context context = a3.f181960a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "age change checkSysAge", null);
        o44.x xVar = o44.x.f316524a;
        if (xVar.g(context) && A2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "age notice IS_ONLY_SYS_AGE_CHANGE", null);
            xVar.h(context);
            Intent intentAddFlags = new Intent(context, (Class<?>) SettingsSysTeenModeIntro.class).addFlags(268435456);
            y5 y5Var = new y5();
            y5Var.s(true);
            intentAddFlags.putExtra("IntentKey_TeenModeIntroData", y5Var.toXml());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentAddFlags);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "checkSysAge", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "checkSysAge", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // l44.a0
    public void g2(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, boolean z16, l44.z zVar) {
        aa(activity, i16, i17, str, str2, str3, str4, z16, zVar);
    }

    public final void ga(Context context, String str, String str2, String str3, long j16, int i16) {
        Intent intent = new Intent(context, (Class<?>) BindGuardianMsgUI.class);
        intent.putExtra("intent_extra_bind_guardian_username", str);
        intent.putExtra("intent_extra_bind_ward_username", str2);
        intent.putExtra("intent_extra_bind_ticket", str3);
        intent.putExtra("intent_extra_request_time", j16);
        intent.putExtra("intent_extra_msg_type", i16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToBindGuardianUIByOrigin", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToBindGuardianUIByOrigin", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final Context getContext() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        return (weakReferenceK == null || weakReferenceK.get() == null) ? a3.f181960a : (Context) weakReferenceK.get();
    }

    @Override // l44.a0
    public l44.d h9(int i16) {
        l44.d dVar = (l44.d) this.f302567n.get(Integer.valueOf(i16));
        if (dVar != null) {
            return dVar;
        }
        l44.c0[] c0VarArr = {null};
        zq.g.a(l44.c0.class, Integer.valueOf(i16), new y1(this, c0VarArr));
        l44.c0 c0Var = c0VarArr[0];
        return c0Var != null ? c0Var : i.f302511d;
    }

    @Override // l44.a0
    public void he(Context context, int i16, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(context, (Class<?>) AuthorizationRequestUI.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        da(i16, str, str2, str3, str4, intent, true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToSendAuthorizationReqUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService", "jumpToSendAuthorizationReqUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // l44.a0
    public boolean isTeenMode() {
        return rg0.j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_STATE_BOOLEAN_SYNC, false);
    }

    @Override // l44.a0
    public int j3(Context context) {
        try {
            boolean z16 = true;
            if (Settings.Secure.getInt(a3.f181960a.getContentResolver(), "minors_mode", 0) != 1) {
                z16 = false;
            }
            if (z16) {
                return Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
            }
            return 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeService", "Setting not found: " + e16.getMessage(), null);
            return 0;
        }
    }

    @Override // l44.a0
    public void m(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "report: " + i16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20917, Integer.valueOf(i16), Integer.valueOf(this.f302560d));
    }

    public boolean ma(Activity activity, int i16, int i17, String str, DialogInterface.OnDismissListener onDismissListener) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return false;
        }
        new c1().j().s(new d2(this, tw4.e1.P(activity, "", "", true, false, null), onDismissListener, activity, i17, str, i16));
        return true;
    }

    @Override // l44.a0
    public void n9(Context context, String str) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
        r1Var.g(str);
        r1Var.n(context.getString(R.string.vi));
        r1Var.l(new a2(this));
        r1Var.o();
    }

    @Override // l44.a0
    public void o7() {
        Set set = this.f302561e;
        ((CopyOnWriteArraySet) set).size();
        Iterator it = ((CopyOnWriteArraySet) set).iterator();
        while (it.hasNext()) {
            ((l44.g0) it.next()).onDataChanged();
        }
        zq.g.b(l44.d0.class, new c2(this));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ((rd5.t0) rd5.t0.f344539d).j(new Runnable() { // from class: m44.t1$$a
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
                this.f302568d.Ee(false);
            }
        }, 1000L);
    }

    @Override // l44.a0
    public HashMap v7() {
        HashMap map = new HashMap();
        map.put(1, a3.j(R.string.jts));
        if (Hd() != null) {
            map.put(2, a3.j(R.string.jqs));
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l44.a0
    public boolean wc() throws NumberFormatException {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_show_wechat_teenmode_entrance, vs4.c.a() ? 1 : 0) == 0) {
            String str = (String) rg0.j1.u().d().l(274436, null);
            if ((!x8.K0(str) && str.toUpperCase().equals("CN")) == false) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "isHideTeenModeEntrance, not in china, hide entrance.", null);
                return true;
            }
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ShowTeenagerMode");
        if (x8.K0(strD)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "isHideTeenModeEntrance, ShowTeenagerMode is null", null);
            return false;
        }
        int i16 = Integer.parseInt(strD);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "isHideTeenModeEntrance, val is %s", Integer.valueOf(i16));
        return strD != null && 1 == i16;
    }

    @Override // l44.a0
    public boolean xc() {
        if (isTeenMode()) {
            return rg0.j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_ENABLE_BY_SYS_BOOLEAN_SYNC, false);
        }
        return false;
    }

    @Override // l44.a0
    public boolean yd(String str) {
        d3 d3Var;
        Cursor cursorJ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().J(536870912, false);
        while (true) {
            if (!cursorJ.moveToNext()) {
                d3Var = null;
                break;
            }
            d3Var = new d3();
            d3Var.convertFrom(cursorJ);
            if (d3Var.h1().equalsIgnoreCase(str)) {
                break;
            }
        }
        cursorJ.close();
        return d3Var != null;
    }

    @Override // l44.a0
    public void zb(Activity activity, int i16) {
        ma(activity, i16, 0, null, null);
    }
}
