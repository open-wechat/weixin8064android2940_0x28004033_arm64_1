package ep1;

import android.media.MediaPlayer;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CollectRcvVoiceEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayF2FVoicePushReportStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.j3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import wq4.lt;

/* loaded from: classes10.dex */
public class l1 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.j1, com.tencent.mm.plugin.collect.model.voice.k {

    /* renamed from: q */
    public static final com.tencent.mm.protobuf.g f222789q = com.tencent.mm.protobuf.g.c("\u5143");

    /* renamed from: r */
    public static final HandlerThread f222790r;

    /* renamed from: d */
    public MediaPlayer f222791d;

    /* renamed from: e */
    public MediaPlayer f222792e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f222793f;

    /* renamed from: g */
    public boolean f222794g;

    /* renamed from: h */
    public int f222795h;

    /* renamed from: i */
    public int f222796i;

    /* renamed from: m */
    public long f222797m;

    /* renamed from: n */
    public WeakReference f222798n;

    /* renamed from: o */
    public WCPayF2FVoicePushReportStruct f222799o;

    /* renamed from: p */
    public final Map f222800p;

    static {
        int i16 = wd5.i.f391268b;
        f222790r = wd5.f.a("syncCreatePlayer", 5);
    }

    public l1() {
        super(0);
        this.f222793f = new ConcurrentLinkedQueue();
        this.f222794g = false;
        this.f222800p = new HashMap();
    }

    public static void b(l1 l1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "reset user vol: %s", Integer.valueOf(l1Var.f222795h));
        ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).y(3, l1Var.f222795h, 0);
    }

    public static MediaPlayer f() {
        Looper looperMyLooper = Looper.myLooper();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "[syncCreatePlayer] %s", looperMyLooper);
        if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
            HandlerThread handlerThread = f222790r;
            if (looperMyLooper != handlerThread.getLooper()) {
                if (!handlerThread.isAlive()) {
                    handlerThread.start();
                }
                q3 q3Var = new q3(handlerThread.getLooper());
                Object obj = new Object();
                MediaPlayer[] mediaPlayerArr = {null};
                synchronized (obj) {
                    q3Var.post(new e1(mediaPlayerArr, obj));
                    try {
                        obj.wait();
                    } catch (InterruptedException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.F2fRcvVoiceListener", e16, "", new Object[0]);
                    }
                }
                return mediaPlayerArr[0];
            }
        }
        return new sn.g();
    }

    public static boolean o() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "delete files", null);
        return w6.g(p(), true);
    }

    public static String p() {
        return vj0.b.D() + "wallet/voice/";
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CollectRcvVoiceEvent collectRcvVoiceEvent = (CollectRcvVoiceEvent) iEvent;
        j3 j3Var = collectRcvVoiceEvent.f51417g;
        String str = j3Var.f213233b;
        String str2 = j3Var.f213238g;
        Integer numValueOf = Integer.valueOf(j3Var.f213237f);
        j3 j3Var2 = collectRcvVoiceEvent.f51417g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "feeType: %s, voiceContent: %s, source: %s, tradeNo: %s, expireVoiceTimestamp: %s F2fRcvVoiceOffLineLogic.OFF_LINE: %s needFailover\uff1a%s, business_type : %s, fromByp : %s", str, str2, numValueOf, j3Var2.f213234c, j3Var2.f213239h, Boolean.valueOf(com.tencent.mm.plugin.collect.model.voice.m.f90764i), Boolean.valueOf(j3Var2.f213240i), Integer.valueOf(j3Var2.f213242k), Integer.valueOf(j3Var2.f213241j));
        long j16 = j3Var2.f213236e;
        if (j16 > 60000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "delay over 1min: %s, tradeNo: %s", Long.valueOf(j16), j3Var2.f213234c);
            if (j16 <= 120000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 3L, 1L, false);
            } else if (j16 <= 300000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 4L, 1L, false);
            } else if (j16 <= 600000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 5L, 1L, false);
            } else if (j16 <= 1800000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 6L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 7L, 1L, false);
            }
        }
        long jU = !x8.K0(j3Var2.f213239h) ? x8.U(j3Var2.f213239h, 0L) : 0L;
        if (!x8.B0(jU, 0L) ? kc.a() / 1000 > jU : j16 > 600000) {
            n(collectRcvVoiceEvent, true, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "offline Synthesize delay > 10min or CurrentServerTime > expireVoiceTimestamp", null);
            if (!com.tencent.mm.plugin.collect.model.voice.m.f90764i || x8.K0(j3Var2.f213238g)) {
                v(3, j3Var2.f213234c, q(j3Var2.f213235d), j3Var2.f213238g, j3Var2.f213232a, com.tencent.mm.plugin.collect.model.voice.m.d().e(), 10, r(collectRcvVoiceEvent));
            } else {
                v(6, j3Var2.f213234c, q(j3Var2.f213235d), j3Var2.f213238g, j3Var2.f213232a, com.tencent.mm.plugin.collect.model.voice.m.d().e(), 10, r(collectRcvVoiceEvent));
            }
        }
        return false;
    }

    public final int l() {
        return ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).i() ? 1 : 0;
    }

    public final void n(CollectRcvVoiceEvent collectRcvVoiceEvent, boolean z16, boolean z17) {
        boolean z18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "callbackImp() tradeNo:%s useOffline:%s", collectRcvVoiceEvent.f51417g.f213234c, Boolean.valueOf(z16));
        j3 j3Var = collectRcvVoiceEvent.f51417g;
        long j16 = j3Var.f213236e;
        if (!j3Var.f213235d.equals("wx_f2f")) {
            if (!collectRcvVoiceEvent.f51417g.f213235d.equals("wx_md")) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.F2fRcvVoiceListener", "unknown type: %s", collectRcvVoiceEvent.f51417g.f213235d);
                return;
            }
            if (z16 && com.tencent.mm.plugin.collect.model.voice.m.f90764i && !x8.K0(collectRcvVoiceEvent.f51417g.f213238g)) {
                ((HashMap) this.f222800p).put(collectRcvVoiceEvent.f51417g.f213234c, collectRcvVoiceEvent);
                com.tencent.mm.plugin.collect.model.voice.m.d().l(collectRcvVoiceEvent);
                return;
            }
            j3 j3Var2 = collectRcvVoiceEvent.f51417g;
            u1 u1Var = new u1(j3Var2.f213232a, 0, null, f222789q, j3Var2.f213234c);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(u1Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "on recv, fee: %s, voice open: %B", Integer.valueOf(collectRcvVoiceEvent.f51417g.f213232a), Boolean.valueOf(bp1.f.ga().sa()));
        if (!z17) {
            String str = collectRcvVoiceEvent.f51417g.f213234c;
            synchronized (this) {
                z18 = true;
                if (x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.F2fRcvVoiceListener", "illegal no: %s, not do play", str);
                } else {
                    List listS = s();
                    Iterator it = s().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            listS.add(str);
                            if (listS.size() > 10) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "over max size, do remove", null);
                                int size = listS.size();
                                listS = listS.subList(size - 10, size);
                            }
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_F2F_RCV_VOICE_PLAYED_LIST_STRING_SYNC, x8.c1(listS, ","));
                            z18 = false;
                        } else if (((String) it.next()).equals(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "has played tradeno: %s", str);
                            break;
                        }
                    }
                }
            }
            if (z18) {
                return;
            }
        }
        if (collectRcvVoiceEvent.f51417g.f213237f == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 8L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 9L, 1L, false);
        }
        if (z16 && !com.tencent.mm.plugin.collect.model.voice.m.f90764i && !x8.K0(collectRcvVoiceEvent.f51417g.f213238g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "init tts", null);
            com.tencent.mm.plugin.collect.model.voice.m.d().k(false);
        }
        if (z16 && com.tencent.mm.plugin.collect.model.voice.m.f90764i && !x8.K0(collectRcvVoiceEvent.f51417g.f213238g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "useOffline", null);
            ((HashMap) this.f222800p).put(collectRcvVoiceEvent.f51417g.f213234c, collectRcvVoiceEvent);
            com.tencent.mm.plugin.collect.model.voice.m.d().l(collectRcvVoiceEvent);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "useOnline", null);
        j3 j3Var3 = collectRcvVoiceEvent.f51417g;
        o1 o1Var = new o1(j3Var3.f213232a, 0, null, f222789q, j3Var3.f213234c, j3Var3.f213237f, j16);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(o1Var);
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        int i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (!(n1Var instanceof o1)) {
            if (n1Var instanceof u1) {
                u1 u1Var = (u1) n1Var;
                if (i16 != 0 || i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fRcvVoiceListener", "net error: %s", u1Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14404, 3, u1Var.f222864g, 3, "", 2);
                    return;
                }
                if (u1Var.f222862e.f396772d != 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14404, 3, u1Var.f222864g, 2, "", 2);
                    return;
                }
                z7 z7VarA = z7.a(p());
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
                com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (!(z2VarO2.a() ? z2VarO2.f199952a.t(z2VarO2.f199953b) : false)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "mk dir fail", null);
                        return;
                    }
                }
                String str4 = p() + UUID.randomUUID().toString() + ".tmp";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "fileName: %s", str4);
                if (!x(str4, u1Var.f222862e.f396774f.f181696a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "save file fail", null);
                    return;
                }
                k1 k1Var = new k1(this, null);
                k1Var.f222780a = str4;
                int i19 = u1Var.f222862e.f396775g;
                k1Var.f222781b = 2;
                this.f222793f.add(k1Var);
                y();
                return;
            }
            return;
        }
        o1 o1Var = (o1) n1Var;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fRcvVoiceListener", "net error: %s", o1Var);
            u(1, o1Var.f222816g);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(o1Var.f222817h == 1 ? 3 : 2);
            Long lValueOf = Long.valueOf(o1Var.f222819m);
            Integer numValueOf2 = Integer.valueOf(l());
            String str5 = o1Var.f222816g;
            g0Var.c(15763, str5, 2, numValueOf, lValueOf, numValueOf2);
            g0Var.c(14404, 3, str5, 3, "", 1);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "overtime: %s retcode: %s", Integer.valueOf(o1Var.f222815f.f404388h), Integer.valueOf(o1Var.f222815f.f404384d));
        lt ltVar = o1Var.f222815f;
        int i26 = ltVar.f404388h;
        String str6 = o1Var.f222816g;
        if (i26 == 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.F2fRcvVoiceListener", "skip over 10min: %s", Long.valueOf(o1Var.f222818i));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14404, 3, str6, 1, "", 1);
            return;
        }
        int i27 = ltVar.f404384d;
        int i28 = o1Var.f222817h;
        if (i27 == 0) {
            com.tencent.mm.protobuf.g gVar = ltVar.f404386f;
            if (gVar != null) {
                w(1, gVar.f181696a, ltVar.f404387g, str6, i26, false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15763, str6, 1, Integer.valueOf(i28 == 1 ? 3 : 2), Long.valueOf(o1Var.f222819m), Integer.valueOf(l()));
                return;
            } else {
                str2 = str6;
                i18 = 1;
            }
        } else {
            str2 = str6;
            i18 = 1;
        }
        if (i27 > 100) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "retcode > 100, still play default sound", null);
            u(i18, str2);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(14404, 3, str2, 2, "", Integer.valueOf(i18));
            g0Var2.c(15763, str2, 2, Integer.valueOf(i28 == i18 ? 3 : 2), Long.valueOf(o1Var.f222819m), Integer.valueOf(l()));
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i27);
        objArr[i18] = o1Var.f222815f.f404386f == null ? "null" : "not null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play default sound only %s %s", objArr);
        u(i18, str2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15763, str2, 2, Integer.valueOf(i28 == i18 ? 3 : 2), Long.valueOf(o1Var.f222819m), Integer.valueOf(l()));
    }

    public final int q(String str) {
        if (str.equals("wx_f2f")) {
            return 1;
        }
        return str.equals("wx_md") ? 2 : 0;
    }

    public final int r(CollectRcvVoiceEvent collectRcvVoiceEvent) {
        j3 j3Var = collectRcvVoiceEvent.f51417g;
        if (j3Var.f213242k == 0) {
            if (j3Var.f213241j == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "businesstype 0, frombyp 1, return 3", null);
                return 3;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "businesstype 0, frombyp 0, return 0", null);
            return 0;
        }
        if (j3Var.f213241j == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "businesstype not 0, frombyp 1, return 2", null);
            return 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "businesstype not 0, frombyp 0, return 1", null);
        return 1;
    }

    public final List s() {
        WeakReference weakReference = this.f222798n;
        if (weakReference == null || weakReference.get() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "refer is null", null);
            this.f222798n = new WeakReference(new ArrayList(x8.O1((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_F2F_RCV_VOICE_PLAYED_LIST_STRING_SYNC, ""), ",")));
        }
        return (List) this.f222798n.get();
    }

    public final void t(k1 k1Var) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str = k1Var.f222780a;
        b1 b1Var = new b1(this);
        c1 c1Var = new c1(this, k1Var);
        d1 d1Var = new d1(this, k1Var);
        MediaPlayer mediaPlayerF = f();
        mediaPlayerF.setAudioStreamType(3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play start mp:%d path:%s", Integer.valueOf(mediaPlayerF.hashCode()), str);
        try {
            mediaPlayerF.setDataSource(str);
            mediaPlayerF.setLooping(false);
            mediaPlayerF.setOnErrorListener(new h1(mediaPlayerF, c1Var));
            mediaPlayerF.setOnCompletionListener(new i1(str, mediaPlayerF, b1Var));
            mediaPlayerF.prepare();
            mediaPlayerF.start();
            d1Var.a();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(mediaPlayerF.hashCode());
            boolean z16 = true;
            objArr[1] = Boolean.valueOf(Looper.myLooper() != null);
            if (Looper.getMainLooper() == null) {
                z16 = false;
            }
            objArr[2] = Boolean.valueOf(z16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play start mp finish [%d], myLooper[%b] mainLooper[%b]", objArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fRcvVoiceListener", "play failed path:%s e:%s", str, e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.F2fRcvVoiceListener", e16, "", new Object[0]);
            mediaPlayerF.release();
            mediaPlayerF = null;
        }
        this.f222792e = mediaPlayerF;
    }

    public final void u(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play default sound only", null);
        k1 k1Var = new k1(this, null);
        k1Var.f222781b = i16;
        k1Var.f222782c = str;
        this.f222793f.add(k1Var);
        y();
    }

    public final void v(int i16, String str, int i17, String str2, int i18, String str3, int i19, int i26) {
        WCPayF2FVoicePushReportStruct wCPayF2FVoicePushReportStruct = new WCPayF2FVoicePushReportStruct();
        this.f222799o = wCPayF2FVoicePushReportStruct;
        wCPayF2FVoicePushReportStruct.f59159d = i16;
        wCPayF2FVoicePushReportStruct.f59160e = wCPayF2FVoicePushReportStruct.b("BiilNo", str, true);
        if (!(i19 == 0)) {
            this.f222799o.f59161f = i19;
        }
        this.f222799o.f59162g = i17;
        if (str2.contains(",")) {
            str2 = str2.replaceAll(",", "").trim();
        }
        WCPayF2FVoicePushReportStruct wCPayF2FVoicePushReportStruct2 = this.f222799o;
        wCPayF2FVoicePushReportStruct2.f59163h = wCPayF2FVoicePushReportStruct2.b("content", str2, true);
        WCPayF2FVoicePushReportStruct wCPayF2FVoicePushReportStruct3 = this.f222799o;
        wCPayF2FVoicePushReportStruct3.f59164i = i18;
        if (i16 == 6) {
            wCPayF2FVoicePushReportStruct3.f59165j = wCPayF2FVoicePushReportStruct3.b("packId", str3, true);
        }
        WCPayF2FVoicePushReportStruct wCPayF2FVoicePushReportStruct4 = this.f222799o;
        wCPayF2FVoicePushReportStruct4.f59166k = i26;
        wCPayF2FVoicePushReportStruct4.k();
    }

    public final void w(int i16, byte[] bArr, int i17, String str, int i18, boolean z16) {
        z7 z7VarA = z7.a(p());
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (!(z2VarO2.a() ? z2VarO2.f199952a.t(z2VarO2.f199953b) : false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "mk dir fail", null);
                return;
            }
        }
        String str3 = p() + UUID.randomUUID().toString() + ".tmp";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "fileName: %s", str3);
        if (!x(str3, bArr)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "save file fail", null);
            return;
        }
        k1 k1Var = new k1(this, null);
        k1Var.f222780a = str3;
        k1Var.f222781b = i16;
        k1Var.f222782c = str;
        k1Var.f222783d = z16;
        this.f222793f.add(k1Var);
        y();
    }

    public final boolean x(String str, byte[] bArr) {
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            return w6.T(str, bArr, 0, bArr.length) == 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "sd card not available", null);
        return false;
    }

    public final synchronized void y() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_f2f_voice_overtime, 10000L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "voiceOvertime: %s", Long.valueOf(jBa));
        if (this.f222794g) {
            long j16 = this.f222797m;
            if (jCurrentTimeMillis - j16 > jBa) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "last has outdate: %s", Long.valueOf(j16));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1143L, 42L, 1L, false);
                this.f222794g = false;
            }
        }
        if (this.f222794g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "is playing, return", null);
            return;
        }
        this.f222794g = true;
        this.f222797m = System.currentTimeMillis();
        k1 k1Var = (k1) this.f222793f.poll();
        int iF = ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).f(3);
        this.f222795h = ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).g(3);
        this.f222796i = Math.round(iF * 0.5f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "curVol: %s, maxVol: %s, minVol: %s", Integer.valueOf(this.f222795h), Integer.valueOf(iF), Integer.valueOf(this.f222796i));
        boolean zIsStreamMute = ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).c().isStreamMute(3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "isMute: %s", Boolean.valueOf(zIsStreamMute));
        if (this.f222795h == 0 || zIsStreamMute) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "music channel is mute", null);
            int i16 = k1Var != null ? k1Var.f222781b : 1;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = 3;
            objArr[1] = k1Var != null ? k1Var.f222782c : "";
            objArr[2] = 5;
            objArr[3] = "";
            objArr[4] = Integer.valueOf(i16);
            g0Var.c(14404, objArr);
        }
        int i17 = this.f222795h;
        if (i17 > 0 && i17 < this.f222796i && !zIsStreamMute) {
            ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).y(3, this.f222796i, 0);
        }
        if (k1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "holder.offLine = %s", Boolean.valueOf(k1Var.f222783d));
            if (k1Var.f222783d) {
                t(k1Var);
                if (this.f222794g && this.f222792e == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "isPlaying && moneyPlayer == null", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "has played", null);
                }
            } else {
                int i18 = k1Var.f222781b;
                if (x8.K0(k1Var.f222780a)) {
                    this.f222791d = j1.a(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.b_u, new z0(this, k1Var), new a1(this, k1Var));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 2L, 1L, false);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play prefix voice: %d", Integer.valueOf(i18));
                    MediaPlayer mediaPlayerA = j1.a(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.b_u, new w0(this, k1Var), new x0(this, k1Var));
                    this.f222791d = mediaPlayerA;
                    if (mediaPlayerA != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "prefix duration: %s", Integer.valueOf(mediaPlayerA.getDuration()));
                        x3.i(new y0(this), r0 + 1000);
                    }
                }
            }
        } else {
            this.f222794g = false;
        }
    }
}
