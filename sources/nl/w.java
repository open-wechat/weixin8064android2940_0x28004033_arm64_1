package nl;

import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import rd5.t0;
import wq4.b20;
import wq4.b4;
import yy0.j1;

/* loaded from: classes11.dex */
public abstract class w {

    /* renamed from: a */
    public static boolean f312609a;

    /* renamed from: b */
    public static boolean f312610b;

    /* renamed from: c */
    public static long f312611c;

    /* renamed from: d */
    public static final y f312612d = new y("push-notify");

    /* renamed from: e */
    public static final y f312613e = new y("receive-notify");

    /* renamed from: f */
    public static final y f312614f = new y("net-scene");

    /* renamed from: g */
    public static final y f312615g = new y("net-sync");

    /* renamed from: h */
    public static final y f312616h = new y("net-minSync");

    /* renamed from: i */
    public static final y f312617i = new y("net-syncCmd");

    /* renamed from: j */
    public static final y f312618j = new y("msg-type");

    /* renamed from: k */
    public static final y f312619k = new y("msg-appType");

    /* renamed from: l */
    public static final y f312620l = new y("msg-xmlType");

    /* renamed from: m */
    public static final y f312621m = new y("msg-action");

    /* renamed from: n */
    public static final y f312622n = new y("msg-mute");

    /* renamed from: o */
    public static final y f312623o = new y("msg-empty");

    /* renamed from: p */
    public static final y f312624p = new y("msg-notify");

    /* renamed from: q */
    public static final y f312625q = new y("msg-notifyClick");

    /* renamed from: r */
    public static f4.a f312626r = new w$$b();

    /* renamed from: s */
    public static f4.a f312627s = new w$$b();

    /* renamed from: t */
    public static f4.a f312628t = new w$$c();

    /* renamed from: u */
    public static final o0.a f312629u = new w$$d();

    public static void a() {
        if (a3.q()) {
            f312612d.a();
            f312613e.a();
            f312614f.a();
            f312615g.a();
            f312616h.a();
            f312617i.a();
            f312618j.a();
            f312619k.a();
            f312620l.a();
            f312621m.a();
            f312622n.a();
            f312623o.a();
            f312624p.a();
            f312625q.a();
        }
    }

    public static long b(y yVar, long j16, Map map, int i16) {
        synchronized (yVar) {
            Map map2 = yVar.f312636b;
            long j17 = 0;
            if (map2.isEmpty()) {
                return 0L;
            }
            w$$e w__e = new w$$e();
            ArrayList arrayList = new ArrayList(map2.entrySet());
            Collections.sort(arrayList, w__e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            String str = yVar.f312635a;
            int i17 = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String strValueOf = String.valueOf(entry2.getKey());
                int iIntValue = ((Integer) entry2.getValue()).intValue();
                j17 += iIntValue;
                i17++;
                if (i16 <= 0 || i17 < i16) {
                    map.put(str + "-" + i17 + "-key", strValueOf);
                    map.put(str + "-" + i17 + "-val", Integer.valueOf(iIntValue));
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str);
                    sb6.append("-@-");
                    sb6.append(strValueOf);
                    map.put(sb6.toString(), Integer.valueOf(iIntValue));
                }
            }
            double dP = bh.i.p((j17 * 1.0d) / j16, 2);
            map.put(str + "-count", Long.valueOf(j17));
            map.put(str + "-countAvg", Double.valueOf(dP));
            return j17;
        }
    }

    public static void c() {
        m2.j("MicroMsg.NotifyPowerInspector", "#load", null);
        r4 r4VarH = r4.H("notify-inspect.bin");
        StringBuilder sb6 = new StringBuilder();
        y yVar = f312612d;
        sb6.append(yVar.f312635a);
        sb6.append("-count");
        yVar.f312637c = r4VarH.getLong(sb6.toString(), 0L);
        yVar.f312640f = r4VarH.getLong(yVar.f312635a + "-during", 0L);
        StringBuilder sb7 = new StringBuilder();
        y yVar2 = f312614f;
        sb7.append(yVar2.f312635a);
        sb7.append("-count");
        yVar2.f312637c = r4VarH.getLong(sb7.toString(), 0L);
        yVar2.f312640f = r4VarH.getLong(yVar2.f312635a + "-during", 0L);
        StringBuilder sb8 = new StringBuilder();
        y yVar3 = f312618j;
        sb8.append(yVar3.f312635a);
        sb8.append("-count");
        yVar3.f312637c = r4VarH.getLong(sb8.toString(), 0L);
        yVar3.f312640f = r4VarH.getLong(yVar3.f312635a + "-during", 0L);
        f312611c = r4VarH.getLong("light-push-during", 0L);
    }

    public static void d(String str, String str2) {
        if (f312609a) {
            m2.j(str, str2, null);
        }
    }

    public static void e(String str) {
        d("MicroMsg.NotifyPowerInspector", "noteAddMsgAction: act=" + str);
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            y yVar = f312621m;
            if (yVar.b() || !f312610b) {
                yVar.c(str);
            }
        }
    }

    public static void f(String str) {
        d("MicroMsg.NotifyPowerInspector", "noteAddMsgActionMute: reason=" + str);
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            e("mute");
            y yVar = f312622n;
            if (yVar.b() || !f312610b) {
                yVar.c(str);
            }
        }
    }

    public static void g(Intent intent, String str) {
        d("MicroMsg.NotifyPowerInspector", "noteAddMsgNotifySend: from=" + str);
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            e("sendNotify");
            intent.putExtra("MainUI_User_Last_Msg_BgNotify_From", str);
        }
    }

    public static void h(String str, final b20 b20Var) {
        d("MicroMsg.NotifyPowerInspector", "netSynCmd: cmd=" + b20Var.f395256d + ", from=" + str);
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            y yVar = f312617i;
            if (yVar.b() || !f312610b) {
                yVar.c(String.valueOf(b20Var.f395256d));
            }
            if (b20Var.f395256d == 5) {
                ((t0) t0.f344539d).g(new Runnable() { // from class: nl.w$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            b4 b4Var = (b4) new b4().parseFrom(j1.d(b20Var.f395257e));
                            int i16 = b4Var.f395286g;
                            w.d("MicroMsg.NotifyPowerInspector", "noteAddMsgType: type=" + i16);
                            y yVar2 = w.f312618j;
                            if (yVar2.b() || !w.f312610b) {
                                yVar2.c(String.valueOf(i16));
                            }
                            if (b4Var.f395286g == 49) {
                                String hexString = Integer.toHexString(((Integer) ((w$$d) w.f312629u).apply(b4Var)).intValue() & (-50));
                                w.d("MicroMsg.NotifyPowerInspector", "noteAddAppMsgType: type=" + hexString);
                                y yVar3 = w.f312619k;
                                if (yVar3.b() || !w.f312610b) {
                                    yVar3.c(hexString);
                                }
                            }
                        } catch (Throwable th6) {
                            m2.s("MicroMsg.NotifyPowerInspector", "parse cmd fail: " + th6.getMessage(), null);
                        }
                    }
                });
            }
        }
    }

    public static void i(int i16) {
        d("MicroMsg.NotifyPowerInspector", "receiveNotify: func=" + i16);
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            y yVar = f312613e;
            if (yVar.b() || !f312610b) {
                yVar.c(String.valueOf(i16));
            }
        }
    }

    public static void j(long j16, boolean z16) {
        boolean z17;
        long j17;
        long j18;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        y yVar = f312612d;
        long jB = b(yVar, j16, linkedHashMap, 5);
        long jB2 = b(f312613e, j16, linkedHashMap, 5);
        y yVar2 = f312614f;
        long jB3 = b(yVar2, j16, linkedHashMap, 5);
        long jB4 = b(f312615g, j16, linkedHashMap, 5);
        long jB5 = b(f312616h, j16, linkedHashMap, 5);
        long jB6 = b(f312617i, j16, linkedHashMap, 5);
        y yVar3 = f312618j;
        long jB7 = b(yVar3, j16, linkedHashMap, 5);
        long jB8 = b(f312619k, j16, linkedHashMap, 5);
        long jB9 = b(f312620l, j16, linkedHashMap, 5);
        long jB10 = b(f312621m, j16, linkedHashMap, 0);
        long jB11 = b(f312622n, j16, linkedHashMap, 0);
        long jB12 = b(f312623o, j16, linkedHashMap, 5);
        long jB13 = b(f312624p, j16, linkedHashMap, 5);
        long jB14 = b(f312625q, j16, linkedHashMap, 5);
        double d16 = j16;
        double d17 = (jB * 1.0d) / d16;
        if (d17 >= 15.0d) {
            m2.j("MicroMsg.NotifyPowerInspector", "#overHeat", null);
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17 || f312609a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j19 = jCurrentTimeMillis - (j16 * 60000);
            boolean z18 = z17;
            long jMax = 0;
            long j26 = r4.G().getLong("notify_power_light_push_on_ms", 0L);
            long j27 = r4.G().getLong("notify_power_light_push_off_ms", 0L);
            if (j27 > j26 || j26 <= 0) {
                j17 = jB2;
                j18 = j27;
            } else {
                j17 = jB2;
                j18 = jCurrentTimeMillis;
            }
            if (j26 > 0 && j26 < j18 && j19 <= j18 && jCurrentTimeMillis >= j26) {
                long jMax2 = Math.max(j19, j26);
                long jMin = Math.min(jCurrentTimeMillis, j18);
                if (jMin > jMax2) {
                    long j28 = jMin - jMax2;
                    if (j28 > 10000) {
                        jMax = Math.max(1L, j28 / 60000);
                    }
                }
            }
            String str = z16 ? "reportBgNotifyPoll" : "reportBgNotify";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(": minute=");
            sb6.append(j16);
            sb6.append(", lightPushMn=");
            sb6.append(jMax);
            sb6.append(", pushNotifyCount=");
            sb6.append(jB);
            sb6.append(", receiveNotifyCount=");
            long j29 = j17;
            sb6.append(j29);
            sb6.append(", netSceneCount=");
            sb6.append(jB3);
            sb6.append(", netSyncCount=");
            sb6.append(jB4);
            sb6.append(", netMinSyncCount=");
            sb6.append(jB5);
            sb6.append(", netSyncCmdCount=");
            sb6.append(jB6);
            sb6.append(", addMsgTypeCount=");
            sb6.append(jB7);
            sb6.append(", addAppMsgTypeCount=");
            sb6.append(jB8);
            sb6.append(", addXmlMsgTypeCount=");
            sb6.append(jB9);
            sb6.append(", addMsgActionCount=");
            sb6.append(jB10);
            sb6.append(", addMsgMuteCount=");
            sb6.append(jB11);
            sb6.append(", addMsgEmptyCount=");
            sb6.append(jB12);
            sb6.append(", addMsgNotifyCount=");
            sb6.append(jB13);
            sb6.append(", addMsgNotifyClickCount=");
            sb6.append(jB14);
            sb6.append(", addictedNotifyDuringMs=");
            sb6.append(yVar.f312639e);
            sb6.append(", addictedNetDuringMs=");
            sb6.append(yVar2.f312639e);
            sb6.append(", addictedMsgDuringMs=");
            sb6.append(yVar3.f312639e);
            d("MicroMsg.NotifyPowerInspector", sb6.toString());
            linkedHashMap.put("trace-more", Boolean.valueOf(f312609a));
            linkedHashMap.put("trace-addicted", Boolean.valueOf(f312610b));
            linkedHashMap.put("minute", Long.valueOf(j16));
            linkedHashMap.put("minute-lightPush", Long.valueOf(jMax));
            linkedHashMap.put("msg-addictNtf-during", Long.valueOf(yVar.f312639e));
            linkedHashMap.put("msg-addictNtf-duringAvg", Double.valueOf(bh.i.p((yVar.f312639e * 1.0d) / d16, 2)));
            linkedHashMap.put("msg-addictNet-during", Long.valueOf(yVar2.f312639e));
            linkedHashMap.put("msg-addictNet-duringAvg", Double.valueOf(bh.i.p((yVar2.f312639e * 1.0d) / d16, 2)));
            linkedHashMap.put("msg-addictMsg-during", Long.valueOf(yVar3.f312639e));
            linkedHashMap.put("msg-addictMsg-duringAvg", Double.valueOf(bh.i.p((yVar3.f312639e * 1.0d) / d16, 2)));
            zn.a.a(1, (z16 ? "NotifySyncCounterPoll" : "NotifySyncCounter").concat(z18 ? "Exception" : ""), null, linkedHashMap, String.valueOf(bh.i.p(d17, 2)), String.valueOf(bh.i.p((j29 * 1.0d) / d16, 2)), String.valueOf(bh.i.p((jB4 * 1.0d) / d16, 2)), String.valueOf(bh.i.p((jB5 * 1.0d) / d16, 2)));
        }
    }

    public static void k(f4.a aVar) {
        f312628t = aVar;
    }

    public static void l(f4.a aVar) {
        f312627s = aVar;
    }

    public static void m(f4.a aVar) {
        f312626r = aVar;
    }
}
