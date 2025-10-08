package tl3;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import nt0.w1;
import r53.i3;
import rg0.j1;
import wk5.n0;
import wk5.p0;

/* loaded from: classes9.dex */
public final class i0 {

    /* renamed from: a */
    public static final i0 f365530a;

    /* renamed from: b */
    public static String f365531b = "";

    /* renamed from: c */
    public static r4 f365532c;

    /* renamed from: d */
    public static r4 f365533d;

    /* renamed from: e */
    public static r4 f365534e;

    /* renamed from: f */
    public static final r4 f365535f;

    /* renamed from: g */
    public static final x0 f365536g;

    /* renamed from: h */
    public static q2 f365537h;

    /* renamed from: i */
    public static String f365538i;

    /* renamed from: j */
    public static final HashSet f365539j;

    /* renamed from: k */
    public static volatile boolean f365540k;

    static {
        i0 i0Var = new i0();
        f365530a = i0Var;
        f365532c = r4.H(i0Var.c("mmkv_ringtone_manager"));
        f365533d = r4.H(i0Var.c("mmkv_exclusive_manager"));
        f365534e = r4.H(i0Var.c("mmkv_ringtone_params"));
        f365535f = r4.H(i0Var.c("mmkv_ringtone_new_calling_info"));
        f365536g = y0.i(y0.a(p1.f293216c), r3.a(null, 1, null));
        f365538i = "";
        f365539j = new HashSet();
    }

    public static final cm3.i d(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        String string = f365530a.e().getString(username, "");
        if (string == null || n0.K(string)) {
            return null;
        }
        return new cm3.a(null, null, 0L, 7, null).a(string).f25253d;
    }

    public static final cm3.i f() {
        String string = f365530a.e().getString(w1.s(), "");
        cm3.k kVar = cm3.l.E;
        return (string == null || n0.K(string)) ? kVar.b() : kVar.f(string);
    }

    public static final List g() {
        ArrayList arrayList;
        i0 i0Var = f365530a;
        String[] strArrB = i0Var.e().b();
        if (strArrB != null) {
            arrayList = new ArrayList();
            for (String str : strArrB) {
                if (!kotlin.jvm.internal.o.b(str, w1.s())) {
                    arrayList.add(str);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String string = i0Var.e().getString((String) it.next(), null);
                if (string != null) {
                    cm3.a aVarA = new cm3.a(null, null, 0L, 7, null).a(string);
                    String str2 = aVarA.f25254e;
                    if (str2 == null || n0.K(str2)) {
                        m2.e("MicroMsg.RingtoneManager", "getVoipExclusiveList find invalid empty username!!!", null);
                    } else {
                        arrayList2.add(aVarA);
                    }
                }
            }
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return arrayList2;
    }

    public static final String h(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        String str = j(toUser).f25287l;
        m2.j("MicroMsg.RingtoneManager", "getVoipRingtoneChannelInUse toUser:" + toUser + " channelId:" + str, null);
        return str;
    }

    public static final cm3.i i(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (kotlin.jvm.internal.o.b(toUser, w1.s())) {
            toUser = "";
        }
        String strC = f365530a.c("voip_ringtone_channel_".concat(toUser));
        n();
        r4 mmkv = f365532c;
        kotlin.jvm.internal.o.f(mmkv, "mmkv");
        String string = mmkv.getString(strC, null);
        if (string == null) {
            return null;
        }
        return cm3.l.E.f(string);
    }

    public static final cm3.i j(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        f365538i = toUser;
        cm3.i iVarI = i(toUser);
        if (iVarI != null) {
            iVarI.f25288m = cm3.g.f25274i;
        } else {
            iVarI = null;
        }
        if (!(iVarI != null && iVarI.a())) {
            iVarI = null;
        }
        cm3.i iVarI2 = i("");
        if (iVarI2 != null) {
            iVarI2.f25288m = cm3.g.f25273h;
        } else {
            iVarI2 = null;
        }
        cm3.i iVar = iVarI2 != null && iVarI2.a() ? iVarI2 : null;
        cm3.i iVarB = cm3.l.E.b();
        String strA = po4.b.a();
        kotlin.jvm.internal.o.f(strA, "getVoipChannelId(...)");
        iVarB.f25287l = strA;
        iVarB.f25288m = cm3.g.f25272g;
        return iVarI == null ? iVar == null ? iVarB : iVar : iVarI;
    }

    public static final void k(String toUser, cm3.i iVar) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("MicroMsg.RingtoneManager", "resetVoipRingtoneInfo toUser:".concat(toUser), null);
        if (kotlin.jvm.internal.o.b(toUser, w1.s())) {
            toUser = "";
        }
        cm3.i iVarI = i(toUser);
        String strH = h(toUser);
        if (iVar == null) {
            w6.h(iVarI != null ? iVarI.h() : null);
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_notification_channel_id_reuse, false);
        if ((iVarI != null ? iVarI.f25287l : null) != null && zNa && iVar != null) {
            String str3 = iVarI.f25287l;
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            iVar.f25287l = str3;
        }
        String strC = f365530a.c("voip_ringtone_channel_".concat(toUser));
        if (iVar != null) {
            String str4 = strC + System.currentTimeMillis();
            kotlin.jvm.internal.o.g(str4, "<set-?>");
            iVar.f25287l = str4;
            iVar.f25294s = System.currentTimeMillis();
            n();
            r4 mmkv = f365532c;
            kotlin.jvm.internal.o.f(mmkv, "mmkv");
            mmkv.putString(strC, iVar.n());
        } else {
            n();
            r4 mmkv2 = f365532c;
            kotlin.jvm.internal.o.f(mmkv2, "mmkv");
            mmkv2.remove(strC);
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 26) {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(6).setContentType(2).build();
            l60.j jVar = (l60.j) bv4.n0.c(l60.j.class);
            if (iVarI == null || (str = iVarI.f25287l) == null) {
                str = "";
            }
            if (iVar == null || (str2 = iVar.f25287l) == null) {
                str2 = "";
            }
            String strH2 = iVar != null ? iVar.h() : "";
            ((k60.e) jVar).getClass();
            m2.j("MicroMsg.PluginNotification", "resetVoipRingtoneChannel toUser:" + toUser + " originChannelId:" + str + " newChannelId:" + str2 + " ringtonePath:" + strH2, null);
            if (i16 >= 26) {
                Context context = a3.f181960a;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel(strH);
                    boolean zShouldVibrate = notificationChannel != null ? notificationChannel.shouldVibrate() : true;
                    if (notificationManager.getNotificationChannel(str) != null) {
                        notificationManager.deleteNotificationChannel(str);
                    }
                    d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true);
                    String string = context.getString(R.string.hc7);
                    String string2 = context.getString(R.string.hc6);
                    if (d3VarN != null && d3VarN.k2() != null) {
                        string = context.getString(R.string.hc5, d3VarN.k2());
                        string2 = context.getString(R.string.hc4, d3VarN.k2());
                    }
                    if (strH2.isEmpty()) {
                        return;
                    }
                    NotificationChannel notificationChannel2 = new NotificationChannel(str2, string, 4);
                    notificationChannel2.setDescription(string2);
                    notificationChannel2.enableLights(true);
                    notificationChannel2.setLightColor(-16711936);
                    notificationChannel2.enableVibration(zShouldVibrate);
                    notificationChannel2.setLockscreenVisibility(0);
                    Uri uriB = i1.b(context, r6.j(new File(strH2)));
                    a3.f181960a.grantUriPermission("com.android.systemui", uriB, 1);
                    notificationChannel2.setSound(uriB, audioAttributesBuild);
                    notificationManager.createNotificationChannel(notificationChannel2);
                }
            }
        }
    }

    public static final void l(String username, cm3.i iVar, long j16) {
        kotlin.jvm.internal.o.g(username, "username");
        i0 i0Var = f365530a;
        if (iVar == null) {
            if (!kotlin.jvm.internal.o.b(username, w1.s())) {
                f365539j.remove(username);
            }
            i0Var.e().remove(username);
        } else {
            if (kotlin.jvm.internal.o.b(username, w1.s())) {
                i0Var.e().putString(w1.s(), iVar.n());
                return;
            }
            r4 r4VarE = i0Var.e();
            lf0.g gVar = new lf0.g();
            gVar.h("info", iVar.n());
            gVar.h(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, username);
            gVar.p("order", j16);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            r4VarE.putString(username, string);
        }
    }

    public static /* synthetic */ void m(String str, cm3.i iVar, long j16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            j16 = Database.DictDefaultMatchValue;
        }
        l(str, iVar, j16);
    }

    public static final synchronized void n() {
        if (f365540k) {
            return;
        }
        try {
            if (j1.b().n()) {
                f365538i = "";
                String strA = z2.a(j1.b().j());
                kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
                f365531b = p0.y0(strA, 16);
                i0 i0Var = f365530a;
                f365532c = r4.H(i0Var.c("mmkv_ringtone_manager"));
                f365534e = r4.H(i0Var.c("mmkv_ringtone_params"));
                f365533d = r4.H(i0Var.c("mmkv_exclusive_manager"));
                f365540k = true;
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.RingtoneManager", th6, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r21, cm3.i r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl3.i0.a(java.lang.String, cm3.i, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b(cm3.i ringtone) {
        kotlin.jvm.internal.o.g(ringtone, "ringtone");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Object systemService = a3.f181960a.getSystemService("notification");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationChannel notificationChannel = ((NotificationManager) systemService).getNotificationChannel(ringtone.f25287l);
                if (notificationChannel == null) {
                    return false;
                }
                Uri sound = notificationChannel.getSound();
                String path = sound.getPath();
                if (!kotlin.jvm.internal.o.b(path != null ? p0.z0(path, 36) : null, p0.z0(ringtone.h(), 36))) {
                    String path2 = sound.getPath();
                    if (!(path2 != null && wk5.i0.l(path2, "phonering.mp3", false))) {
                        m2.j("MicroMsg.RingtoneManager", "find user modify channel! sound path:" + sound.getPath() + ", ringtone path:" + ringtone.h(), null);
                        return true;
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.RingtoneManager", "checkIfChannelModifiedByUser error:" + e16.getLocalizedMessage(), null);
            }
        }
        return false;
    }

    public final String c(String str) {
        return f365531b + '#' + str;
    }

    public final r4 e() {
        n();
        r4 exclusiveMMKv = f365533d;
        kotlin.jvm.internal.o.f(exclusiveMMKv, "exclusiveMMKv");
        return exclusiveMMKv;
    }
}
