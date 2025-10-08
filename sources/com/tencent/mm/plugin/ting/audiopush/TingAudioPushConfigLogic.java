package com.tencent.mm.plugin.ting.audiopush;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Base64;
import bi1.a0;
import bv4.m;
import bv4.n0;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.autogen.mmdata.rpt.TingAudioPushLogStruct;
import com.tencent.mm.repairer.config.ting.audiopush.RepairerConfigTingAudioPushNoMinInterval;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import f74.k8;
import gf5.a20;
import gf5.ax;
import gf5.d1;
import gf5.e1;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.vc0;
import h70.j;
import i74.a;
import i74.b;
import i74.c;
import i74.c0;
import i74.d0;
import i74.e;
import i74.f;
import iw1.e0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jt.r0;
import jt.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.sync.d;
import kotlinx.coroutines.sync.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import vj.i9;
import wt.z;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/ting/audiopush/TingAudioPushConfigLogic;", "", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingAudioPushConfigLogic extends BroadcastReceiver {
    public static final /* synthetic */ int N = 0;
    public final g A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public r0 F;
    public Integer G;
    public final g H;
    public d1 I;

    /* renamed from: J */
    public final d f164642J;
    public final x0 K;
    public final List L;
    public final List M;

    /* renamed from: a */
    public final String f164643a = "MicroMsg.TingAudioPush.ConfigLogic";

    /* renamed from: b */
    public final String f164644b = "ting_listen_audio_push_last_get_time";

    /* renamed from: c */
    public final String f164645c = "ting_listen_outdoor_audio_push_last_get_time";

    /* renamed from: d */
    public final String f164646d = "ting_listen_audio_push_config";

    /* renamed from: e */
    public final long f164647e = 20;

    /* renamed from: f */
    public final long f164648f = 21;

    /* renamed from: g */
    public final long f164649g = 22;

    /* renamed from: h */
    public final long f164650h = 23;

    /* renamed from: i */
    public final long f164651i = 30;

    /* renamed from: j */
    public final long f164652j = 31;

    /* renamed from: k */
    public final long f164653k = 32;

    /* renamed from: l */
    public final long f164654l = 33;

    /* renamed from: m */
    public final long f164655m = 41;

    /* renamed from: n */
    public final long f164656n = 42;

    /* renamed from: o */
    public final long f164657o = 45;

    /* renamed from: p */
    public final long f164658p = 46;

    /* renamed from: q */
    public final long f164659q = 90;

    /* renamed from: r */
    public final long f164660r = 91;

    /* renamed from: s */
    public final long f164661s = 92;

    /* renamed from: t */
    public final g f164662t;

    /* renamed from: u */
    public final c0 f164663u;

    /* renamed from: v */
    public long f164664v;

    /* renamed from: w */
    public long f164665w;

    /* renamed from: x */
    public boolean f164666x;

    /* renamed from: y */
    public final g f164667y;

    /* renamed from: z */
    public final g f164668z;

    public TingAudioPushConfigLogic() {
        g gVarA = h.a(c.f268080d);
        this.f164662t = gVarA;
        this.f164663u = new c0();
        this.f164667y = h.a(i74.d.f268090d);
        this.f164668z = h.a(e.f268091d);
        this.A = h.a(f.f268092d);
        this.H = h.a(b.f268078d);
        this.f164642J = l.a(false, 1, null);
        this.K = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        Context applicationContext = a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new a(this));
        }
        this.F = ((jk.g) ((s0) n0.c(s0.class))).fa();
        Object value = ((n) gVarA).getValue();
        o.f(value, "getValue(...)");
        this.E = w4.c((Context) value);
        this.L = ph5.c0.i("android.net.wifi.WIFI_STATE_CHANGED", "android.net.wifi.STATE_CHANGE", "android.net.conn.CONNECTIVITY_CHANGE");
        this.M = ph5.c0.i("android.media.ACTION_SCO_AUDIO_STATE_UPDATED", "android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED", "android.bluetooth.adapter.action.STATE_CHANGED", "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED", "android.bluetooth.device.action.ACL_DISCONNECTED", "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", "android.bluetooth.headset.action.SHORTCUT_ACTION", "android.bluetooth.adapter.action.LOCAL_NAME_CHANGED", "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", "android.bluetooth.adapter.action.DISCOVERY_FINISHED", "android.intent.action.HEADSET_PLUG");
    }

    public final void a(e1 e1Var) {
        int i16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.c0.clicfg_ting_audio_push_view_jump_square, 0) == 1 ? 1 : 0;
        a20 a20Var = new a20();
        a20Var.f238113u = e1Var.v();
        boolean[] zArr = a20Var.N;
        zArr[15] = true;
        a20Var.f238103h = e1Var.f239471n[3] ? e1Var.f239466f : com.tencent.mm.protobuf.g.f181695b;
        zArr[5] = true;
        nb0 nb0Var = new nb0();
        nb0Var.f242724h = a20Var;
        nb0Var.D[5] = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("focusListId", "3008");
        byte[] byteArray = nb0Var.toByteArray();
        if (byteArray == null) {
            byteArray = new byte[0];
        }
        linkedHashMap.put("focusListContext", byteArray);
        linkedHashMap.put("audioReadParamsNative", Boolean.TRUE);
        linkedHashMap.put("inAudio", 1);
        linkedHashMap.put("player_expand", Integer.valueOf(i16 ^ 1));
        a0 a0Var = (a0) ((vt.b) ((z) n0.c(z.class))).fa();
        a0Var.getClass();
        a0Var.C = linkedHashMap;
    }

    public final boolean b(boolean z16) {
        if (!c()) {
            return false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingAudioPushNoMinInterval()) == 1) {
                this.f164666x = true;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (z16 ? this.f164665w : this.f164664v);
        long j16 = 300000;
        long j17 = this.f164648f;
        String str2 = this.f164643a;
        if (jCurrentTimeMillis < j16 && !this.f164666x) {
            m2.j(str2, "guardLastReqTimeMs: guardLastReqTimeMs outdoor " + z16, null);
            TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
            tingAudioPushLogStruct.f58380d = j17;
            tingAudioPushLogStruct.k();
            return false;
        }
        String str3 = z16 ? this.f164645c : this.f164644b;
        d1 from = this.I;
        if (from == null) {
            try {
                String strE = y84.a.f432916a.e(this.f164646d, "");
                if (strE == null || strE.length() == 0) {
                    m2.j(str2, "getSavedAudioPushConfigs fail, empty!", null);
                } else {
                    byte[] bArrDecode = Base64.decode(strE, 2);
                    if (bArrDecode != null) {
                        from = new d1().parseFrom(bArrDecode);
                    } else {
                        m2.s(str2, "Base64.decode fail, data == null!", null);
                    }
                }
            } catch (Exception e16) {
                m2.n(str2, e16, "getSavedAudioPushConfigs exception", new Object[0]);
            }
            from = null;
        }
        this.I = from;
        if (from == null) {
            return true;
        }
        long j18 = z16 ? from.f239149e : from.f239148d;
        long j19 = 1000;
        long jAbs = Math.abs((System.currentTimeMillis() / j19) - y84.a.f432916a.c(str3, 0));
        long j26 = j18 / j19;
        if (this.f164666x) {
            m2.j(str2, "testWithoutMinInterval, lastReqInterval = 0 outdoor " + z16, null);
            j26 = 0;
        }
        m2.j(str2, "lastReqInterval:" + jAbs + ", savedConfig.interval_second:" + j26 + " outdoor " + z16, null);
        if (jAbs >= j26) {
            return true;
        }
        m2.j(str2, "getConfigAndPush fail, lastReqInterval < configIntervalSec outdoor " + z16, null);
        TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
        tingAudioPushLogStruct2.f58380d = j17;
        tingAudioPushLogStruct2.k();
        return false;
    }

    public final boolean c() {
        if (Build.VERSION.SDK_INT < 26 || !((Boolean) ((n) this.f164667y).getValue()).booleanValue()) {
            return false;
        }
        boolean z16 = this.C;
        String str = this.f164643a;
        if (z16 || this.B || this.D) {
            m2.j(str, "isFeatureAvailable false, scene blocked, isInShareScene:" + this.C + ", isInPayScene:" + this.B + ", isInTingApp:" + this.D, null);
            return false;
        }
        g gVar = this.A;
        if (((Boolean) ((n) gVar).getValue()).booleanValue()) {
            m2.j(str, "isFeatureAvailable false, isTeenMode:" + ((Boolean) ((n) gVar).getValue()).booleanValue(), null);
            return false;
        }
        ProcessUIStartedStateOwner processUIStartedStateOwner = ProcessUIStartedStateOwner.INSTANCE;
        if (!processUIStartedStateOwner.isForeground()) {
            m2.j(str, "isFeatureAvailable false, isForeground:" + processUIStartedStateOwner.isForeground(), null);
            return false;
        }
        TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
        tingAudioPushLogStruct.f58380d = this.f164647e;
        tingAudioPushLogStruct.k();
        if (!((g70.f) ((j) n0.c(j.class))).ya(a3.f181960a)) {
            m2.j(str, "isFloatPermissionGranted false", null);
            TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
            tingAudioPushLogStruct2.f58380d = this.f164660r;
            tingAudioPushLogStruct2.k();
            return false;
        }
        if ((w1.j() & 2147483648L) == 0) {
            return true;
        }
        m2.j(str, "MM_STATUS_LISTEN_AUDIO_CONFIG_CLOSE closed!", null);
        TingAudioPushLogStruct tingAudioPushLogStruct3 = new TingAudioPushLogStruct();
        tingAudioPushLogStruct3.f58380d = this.f164661s;
        tingAudioPushLogStruct3.k();
        return false;
    }

    public final boolean d() {
        return ((Boolean) ((n) this.f164668z).getValue()).booleanValue();
    }

    public final void e(Integer num) {
        r0 r0VarFa = ((jk.g) ((s0) n0.c(s0.class))).fa();
        r0 r0Var = this.F;
        Integer num2 = this.G;
        this.F = r0VarFa;
        if (num != null) {
            this.G = Integer.valueOf(num.intValue());
        }
        StringBuilder sb6 = new StringBuilder("audioPushStatusChange onConnectedDeviceMayChange may changed: current: ");
        sb6.append(r0VarFa.f284105b);
        sb6.append(" , ");
        sb6.append(num);
        sb6.append(", last: ");
        sb6.append(r0Var != null ? r0Var.f284105b : null);
        sb6.append(", ");
        sb6.append(num2);
        m2.j(this.f164643a, sb6.toString(), null);
        boolean z16 = false;
        if (r0Var != null && r0VarFa.f284104a == r0Var.f284104a) {
            z16 = true;
        }
        if (z16 && (o.b(num, num2) || num == null)) {
            return;
        }
        f(num);
    }

    public final void f(Integer num) {
        String strC = w4.c(a3.f181960a);
        ax axVar = new ax();
        boolean[] zArr = axVar.f238400f;
        int i16 = 0;
        int i17 = 2;
        if (num != null) {
            axVar.f238399e = num.intValue();
            zArr[2] = true;
        } else {
            int i18 = ((jk.g) ((s0) n0.c(s0.class))).fa().f284104a;
            if (i18 == 1 || i18 == 2) {
                axVar.f238399e = 0;
                zArr[2] = true;
            }
        }
        if (strC != null) {
            int iHashCode = strC.hashCode();
            if (iHashCode != 1621) {
                if (iHashCode != 1652) {
                    if (iHashCode != 1683) {
                        if (iHashCode != 1714) {
                            if (iHashCode == 2664213 && strC.equals("WIFI")) {
                                i16 = 1;
                            }
                        } else if (strC.equals("5G")) {
                            i16 = 5;
                        }
                    } else if (strC.equals("4G")) {
                        i16 = 4;
                    }
                } else if (strC.equals("3G")) {
                    i16 = 3;
                }
            } else if (strC.equals("2G")) {
                i16 = 2;
            }
        }
        axVar.f238398d = i16;
        zArr[1] = true;
        String str = "audioPushStatusChange real hasChanged " + strC + ' ' + axVar.f238399e;
        String str2 = this.f164643a;
        m2.j(str2, str, null);
        if (b(true) && d()) {
            y84.a.f432916a.i(this.f164645c, (int) (System.currentTimeMillis() / 1000));
            this.f164665w = System.currentTimeMillis();
            if (this.I == null) {
                TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
                tingAudioPushLogStruct.f58380d = this.f164649g;
                tingAudioPushLogStruct.k();
            } else {
                TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
                tingAudioPushLogStruct2.f58380d = this.f164650h;
                tingAudioPushLogStruct2.k();
                i17 = 4;
            }
            m2.j(str2, "audioPushStatusChange networkStatusChangeGetConfigAndPush " + i17 + ", " + axVar.f238398d + ", " + axVar.f238399e, null);
            new d0(i17, axVar).j().K(new i74.j(this, true));
        }
    }

    public final void g(e1 e1Var, boolean z16) {
        m2.j(this.f164643a, "onPlayCategory, id:" + e1Var.b().c(), null);
        vc0 vc0Var = vc0.TingScene_UnDefined;
        x74.e eVar = new x74.e(null, 0, 2101, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388601, null);
        kb0 kb0Var = new kb0();
        kb0Var.j(e1Var.c());
        kb0Var.g(e1Var.c().getListenId());
        if (z16) {
            a(e1Var);
        }
        m mVarC = n0.c(i9.class);
        o.f(mVarC, "getService(...)");
        i9.f6((i9) mVarC, kb0Var, null, e1Var.b(), null, eVar, 10, null);
    }

    public final void h(e1 e1Var, boolean z16) {
        m2.j(this.f164643a, "onPlayListenItem, id:" + e1Var.c().getListenId(), null);
        kb0 kb0Var = new kb0();
        kb0Var.j(e1Var.c());
        kb0Var.g(e1Var.c().getListenId());
        x74.e eVar = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
        vc0 vc0Var = vc0.TingScene_UnDefined;
        eVar.f421297c = 2101;
        if (z16) {
            a(e1Var);
        }
        i9 i9Var = (i9) n0.c(i9.class);
        String strB = kb0Var.b();
        o.f(strB, "getClientId(...)");
        ((k8) i9Var).ob(strB, kb0Var, eVar);
    }

    public final void i(e1 e1Var, long j16) {
        TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
        tingAudioPushLogStruct.f58380d = j16;
        tingAudioPushLogStruct.f58381e = tingAudioPushLogStruct.b("PushType", e1Var.f239471n[1] ? e1Var.f239464d : "", true);
        tingAudioPushLogStruct.f58383g = tingAudioPushLogStruct.b("PushTitle", e1Var.b().f(), true);
        jx jxVarB = e1Var.b();
        tingAudioPushLogStruct.f58384h = tingAudioPushLogStruct.b("PushDesc", jxVarB.f241457y1[36] ? jxVarB.Q : "", true);
        tingAudioPushLogStruct.f58382f = tingAudioPushLogStruct.b("UniqueId", e1Var.v(), true);
        tingAudioPushLogStruct.k();
    }

    public final Map j(e1 e1Var) {
        HashMap map = new HashMap();
        map.put("currscene", 2101);
        String strC = e1Var.b().c();
        o.f(strC, "getCategoryId(...)");
        map.put("actioncategoryid", strC);
        String listenId = e1Var.c().getListenId();
        o.f(listenId, "getListenId(...)");
        map.put("actionlistenid", listenId);
        String str = e1Var.f239471n[1] ? e1Var.f239464d : "";
        o.f(str, "getConfigType(...)");
        map.put("config_type", str);
        map.put(oa.b.CONTENT_TYPE, Integer.valueOf(e1Var.f239469i));
        return map;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        kotlinx.coroutines.l.d(this.K, null, null, new i74.g(this, intent, null), 3, null);
    }
}
