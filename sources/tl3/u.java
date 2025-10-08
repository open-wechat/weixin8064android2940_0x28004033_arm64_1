package tl3;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSelectUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ph5.p0;
import pp2.f5;
import rg0.j1;
import wk5.n0;

@cv4.b
/* loaded from: classes9.dex */
public final class u extends bv4.w implements j {

    /* renamed from: f */
    public static final s f365573f = new s(null);

    /* renamed from: d */
    public final oh5.g f365574d = oh5.h.a(t.f365572d);

    /* renamed from: e */
    public gm3.a f365575e;

    public void Ba(boolean z16) {
        fm3.v vVarDa = da();
        if (vVarDa != null) {
            vVarDa.f(z16);
        }
    }

    public boolean Ca(boolean z16) {
        fm3.v vVarDa;
        String strA = nf1.f.f310832h.a();
        if ((kotlin.jvm.internal.o.b(strA, "vibrate") || kotlin.jvm.internal.o.b(strA, "normal")) && (vVarDa = da()) != null) {
            m2.j("MicroMsg.RingtoneServiceHelper", "updateVibrateInfo", null);
            vVarDa.f231868r = true;
        }
        return true;
    }

    public boolean Fa(String name, boolean z16) {
        fm3.v vVarDa;
        kotlin.jvm.internal.o.g(name, "name");
        String strA = nf1.f.f310832h.a();
        if ((kotlin.jvm.internal.o.b(strA, "vibrate") || kotlin.jvm.internal.o.b(strA, "normal")) && (vVarDa = da()) != null) {
            m2.j("MicroMsg.RingtoneServiceHelper", "updateRingtoneInfo name:" + name + ", isOutCall:" + z16 + ", seekStartMs:" + vVarDa.f231856f, null);
            vVarDa.f231851a = vVarDa.f231854d;
            vVarDa.f231854d = null;
            vVarDa.f231857g = z16;
            vVarDa.f231860j = -1.0f;
            q2 q2Var = vVarDa.f231861k;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            vVarDa.f231861k = kotlinx.coroutines.l.d(vVarDa.f231862l, null, null, new fm3.s(vVarDa, name, z16, null), 3, null);
        }
        return true;
    }

    public void Ia(String str, boolean z16, long j16) {
        fm3.v vVarDa = da();
        if (vVarDa != null) {
            m2.j("MicroMsg.RingtoneServiceHelper", "updateRingtoneInfo name:" + str + ", isOutCall:" + z16 + ", seekStartMs:" + j16, null);
            vVarDa.f231851a = vVarDa.f231854d;
            vVarDa.f231854d = null;
            vVarDa.f231856f = j16;
            vVarDa.f231857g = z16;
            vVarDa.f231860j = -1.0f;
            q2 q2Var = vVarDa.f231861k;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            vVarDa.f231861k = kotlinx.coroutines.l.d(vVarDa.f231862l, null, null, new fm3.u(vVarDa, str, z16, null), 3, null);
        }
    }

    public ul3.a aa() throws IllegalAccessException, IllegalArgumentException {
        int iC;
        fm3.v vVarDa = da();
        if (vVarDa == null) {
            return null;
        }
        vVarDa.f231871u = System.currentTimeMillis() - vVarDa.f231869s;
        nf1.e eVar = nf1.f.f310832h;
        if (eVar.b().j()) {
            iC = eVar.c();
        } else {
            cm3.c cVar = vVarDa.f231855e;
            iC = cVar != null ? cVar.f25263b : 0;
        }
        ul3.a aVar = new ul3.a(vVarDa.f231875y == cm3.g.f25274i, vVarDa.f231871u, vVarDa.f231870t, String.valueOf(vVarDa.B), vVarDa.f231876z, vVarDa.f231872v, vVarDa.E, vVarDa.D, eVar.b().g(iC), iC, vVarDa.A, !kotlin.jvm.internal.o.b(eVar.a(), "normal"), vVarDa.C, vVarDa.f231874x, vVarDa.f231873w);
        vVarDa.f231869s = 0L;
        vVarDa.f231871u = 0L;
        vVarDa.f231872v = true;
        vVarDa.f231873w = "";
        vVarDa.f231875y = cm3.g.f25271f;
        vVarDa.f231876z = "";
        vVarDa.B = 0;
        vVarDa.E = false;
        vVarDa.A = 0;
        return aVar;
    }

    public final fm3.v da() {
        return (fm3.v) ((oh5.n) this.f365574d).getValue();
    }

    public int fa() {
        fm3.v vVarDa = da();
        if (vVarDa == null) {
            return 5;
        }
        cm3.c cVar = vVarDa.f231855e;
        if (cVar != null) {
            return cVar.f25263b;
        }
        fm3.k kVar = vVarDa.f231853c;
        if (kVar != null) {
            return kVar.c();
        }
        return 3;
    }

    public boolean ga() {
        fm3.v vVarDa = da();
        if (vVarDa == null) {
            return true;
        }
        vVarDa.d(cm3.b.f25256d);
        return true;
    }

    public boolean ma(i iVar, Bundle params) {
        String string;
        fm3.v vVarDa;
        kotlin.jvm.internal.o.g(params, "params");
        gm3.a aVar = this.f365575e;
        if (aVar == null || aVar.f254577b != iVar) {
            if (iVar == i.VOIP) {
                this.f365575e = new gm3.d(this);
            } else if (iVar == i.MULTITALK) {
                this.f365575e = new gm3.c(this);
            } else if (iVar == i.WMPF_CALL_IN) {
                this.f365575e = new gm3.e(this);
            } else if (iVar == i.ILINK_VOIP) {
                this.f365575e = new gm3.b(this);
            }
        }
        gm3.a aVar2 = this.f365575e;
        if (aVar2 == null || (string = params.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) == null) {
            return false;
        }
        int iHashCode = string.hashCode();
        nf1.e eVar = nf1.f.f310832h;
        u uVar = aVar2.f254576a;
        switch (iHashCode) {
            case -346633629:
                if (!string.equals("bad_net")) {
                    return false;
                }
                int i16 = params.getInt("streamType");
                if (!eVar.i() && !eVar.j() && (kotlin.jvm.internal.o.b(eVar.a(), "silent") || kotlin.jvm.internal.o.b(eVar.a(), "vibrate"))) {
                    return false;
                }
                try {
                    uVar.ya(cm3.d.f25266e, i16, false);
                    uVar.Ia(null, false, 0L);
                    uVar.Ba(eVar.k());
                    break;
                } catch (Throwable th6) {
                    m2.s("MicroMsg.BaseSceneSetting", "playSound Failed Throwable t = ", th6);
                    return false;
                }
                break;
            case 100571:
                if (!string.equals("end")) {
                    return false;
                }
                int i17 = params.getInt("streamType");
                if (!eVar.i() && !eVar.j() && (kotlin.jvm.internal.o.b(eVar.a(), "silent") || kotlin.jvm.internal.o.b(eVar.a(), "vibrate"))) {
                    return false;
                }
                try {
                    uVar.ya(cm3.d.f25266e, i17, false);
                    uVar.Ia(null, false, 0L);
                    if ((eVar.i() || eVar.j()) && (vVarDa = uVar.da()) != null) {
                        fm3.k kVar = vVarDa.f231853c;
                        if (kVar != null) {
                            kVar.a(0.5f, 0.5f);
                            vVarDa.f231860j = -1.0f;
                        } else {
                            vVarDa.f231860j = 0.5f;
                        }
                    }
                    uVar.Ba(eVar.k());
                    break;
                } catch (Throwable th7) {
                    m2.s("MicroMsg.BaseSceneSetting", "playSound Failed Throwable t = ", th7);
                    return false;
                }
                break;
            case 94756344:
                if (!string.equals("close")) {
                    return false;
                }
                if (aVar2.f254578c) {
                    aVar2.f254579d = true;
                }
                fm3.v vVarDa2 = uVar.da();
                if (vVarDa2 != null) {
                    vVarDa2.d(cm3.b.f25258f);
                    break;
                }
                break;
            case 106440182:
                if (!string.equals("pause")) {
                    return false;
                }
                uVar.ga();
                break;
            case 109757538:
                if (!string.equals("start")) {
                    return false;
                }
                aVar2.f254578c = true;
                boolean zA = aVar2.a(params.getString(d4.COL_USERNAME), params.getInt("isVideoCall"), params.getBoolean("isOutCall"), params.getLong("seekStartMs"), params.containsKey("isSpeakOn") ? Boolean.valueOf(params.getBoolean("isSpeakOn")) : null);
                aVar2.f254578c = false;
                if (aVar2.f254579d) {
                    aVar2.f254579d = false;
                    fm3.v vVarDa3 = uVar.da();
                    if (vVarDa3 != null) {
                        vVarDa3.d(cm3.b.f25258f);
                    }
                }
                return zA;
            default:
                return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        ?? arrayList;
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        i0 i0Var = i0.f365530a;
        if (j1.b().n()) {
            i0.n();
            if (Build.VERSION.SDK_INT >= 26) {
                i0 i0Var2 = i0.f365530a;
                m2.j("MicroMsg.RingtoneManager", "deleteNonMyVoipChannel", null);
                try {
                    if (j1.b().n()) {
                        Object systemService = a3.f181960a.getSystemService("notification");
                        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                        NotificationManager notificationManager = (NotificationManager) systemService;
                        String[] strArrB = i0Var2.e().b();
                        if (strArrB != null) {
                            arrayList = new ArrayList();
                            for (String str : strArrB) {
                                kotlin.jvm.internal.o.d(str);
                                cm3.i iVarI = i0.i(str);
                                String str2 = iVarI != null ? iVarI.f25287l : null;
                                if (str2 != null) {
                                    arrayList.add(str2);
                                }
                            }
                        } else {
                            arrayList = p0.f327427d;
                        }
                        arrayList.toString();
                        for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                            String id6 = notificationChannel.getId();
                            kotlin.jvm.internal.o.f(id6, "getId(...)");
                            if (n0.y(id6, "voip_ringtone_channel_", false) && !arrayList.contains(notificationChannel.getId())) {
                                m2.j("MicroMsg.RingtoneManager", "deleteNonMyVoipChannel id:%s", notificationChannel.getId());
                                notificationManager.deleteNotificationChannel(notificationChannel.getId());
                            }
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.RingtoneManager", "deleteNonMyVoipChannel error: " + e16.getLocalizedMessage(), null);
                }
            }
        }
        ((FinderTeenModeLimitVM) ((yp2.c) d05.u.f207372a.e(f5.class).c(yp2.c.class))).f128534g.add(RingtoneSelectUI.class);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        q2 q2Var = i0.f365537h;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        i0.f365537h = null;
    }

    public void sa(boolean z16) {
        fm3.v vVarDa = da();
        if (vVarDa != null) {
            vVarDa.f231858h = z16;
            fm3.k kVar = vVarDa.f231853c;
            if (kVar != null) {
                kVar.i(z16);
            }
        }
    }

    public void ya(cm3.d soundType, int i16, boolean z16) throws IllegalAccessException, IllegalArgumentException {
        int iC;
        kotlin.jvm.internal.o.g(soundType, "soundType");
        fm3.v vVarDa = da();
        if (vVarDa != null) {
            vVarDa.f231855e = new cm3.c(soundType, i16, z16);
            nf1.e eVar = nf1.f.f310832h;
            if (eVar.b().j()) {
                iC = eVar.c();
            } else {
                cm3.c cVar = vVarDa.f231855e;
                iC = cVar != null ? cVar.f25263b : 0;
            }
            vVarDa.A = eVar.b().g(iC);
        }
    }
}
