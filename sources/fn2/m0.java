package fn2;

import android.content.Context;
import android.media.AudioManager;
import android.os.PowerManager;
import android.os.SystemClock;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mars.mm.ConnectRecord;
import com.tencent.mars.mm.ConnectRecordSerializer;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.FinderVideoPlayLoadingStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderVideoPlayStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCStoryVideoPlayReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f73.a1;
import fk2.f3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sf2.d3;
import wq4.al2;
import wq4.ds0;
import wq4.yt2;
import xm2.i4;
import yg.b3;
import yg.c1;
import yg.c2;
import yg.r1;
import yg.t1;

/* loaded from: classes14.dex */
public class m0 implements b74.r {

    /* renamed from: a */
    public al2 f232143a;

    /* renamed from: b */
    public final ConcurrentLinkedDeque f232144b;

    /* renamed from: c */
    public int f232145c;

    /* renamed from: d */
    public ConcurrentHashMap f232146d;

    /* renamed from: e */
    public final kn2.a f232147e;

    /* renamed from: f */
    public final a0 f232148f;

    /* renamed from: g */
    public boolean f232149g;

    /* renamed from: h */
    public boolean f232150h;

    /* renamed from: i */
    public a1 f232151i;

    /* renamed from: j */
    public final int f232152j;

    /* renamed from: k */
    public ug.c f232153k;

    public m0(al2 contextObj) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f232143a = contextObj;
        this.f232144b = new ConcurrentLinkedDeque();
        this.f232146d = new ConcurrentHashMap();
        this.f232147e = new kn2.a("Finder.Stat.FirstFrame");
        this.f232148f = new a0();
        this.f232149g = true;
        this.f232150h = true;
        this.f232152j = d51.i.CTRL_INDEX;
    }

    public static final float e(m0 m0Var, double d16) {
        m0Var.getClass();
        if (d16 == 0.0d) {
            return 0.0f;
        }
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return Float.parseFloat(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(b74.d r14) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fn2.m0.A(b74.d):void");
    }

    public void B(b74.n data) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("Finder.FinderVideoPlayReporter", "onStopPlay", null);
        ConcurrentHashMap concurrentHashMap = this.f232146d;
        long j16 = data.f12960a;
        d0 d0Var = (d0) concurrentHashMap.get(Long.valueOf(j16));
        if (d0Var != null && d0Var.f231993c == j16 && kotlin.jvm.internal.o.b(d0Var.f231995d, data.f12989c)) {
            long j17 = d0Var.f232009k;
            long j18 = data.f12961b;
            d0Var.f232013m = j18 - j17;
            b74.a aVar = data.f12990d;
            d0Var.H0 = aVar != null ? aVar.a() : null;
            long j19 = d0Var.E;
            if (j19 > 0) {
                d0Var.D += j18 - j19;
                d0Var.E = 0L;
            }
            long j26 = d0Var.G;
            if (j26 > 0) {
                d0Var.F += j18 - j26;
                d0Var.G = 0L;
            }
            long j27 = d0Var.Q;
            if (j27 > 0) {
                d0Var.R += j18 - j27;
                yt2 yt2Var = new yt2();
                yt2Var.set(2, Integer.valueOf((int) (j18 - d0Var.Q)));
                yt2Var.set(1, Integer.valueOf((int) d0Var.f232017o));
                yt2Var.set(0, 0);
                d0Var.f232008j0.add(yt2Var);
                d0Var.Q = 0L;
            }
            Object systemService = a3.f181960a.getSystemService("audio");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            d0Var.f232014m0 = ((AudioManager) systemService).getStreamVolume(3);
            if (d0Var.I == 0 && d0Var.A && d0Var.f232015n < 5) {
                d0Var.B = 1;
            }
            if (d0Var.X) {
                this.f232144b.add(d0Var);
            } else {
                F(d0Var);
            }
            this.f232146d.remove(Long.valueOf(j16));
            m2.j("Finder.FinderVideoPlayReporter", f("onStopPlay", d0Var) + " playTime:" + d0Var.f232013m + " pauseTotalTime:" + d0Var.D + " realPlayTime:" + d0Var.F + " playStatus:" + d0Var.B + " videoPlayCodeId:" + d0Var.f232032v0, null);
        }
    }

    public void C(b74.e data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.A = true;
            d0Var.Q = data.f12961b;
            boolean z16 = data.f12977c;
            d0Var.f232020p0 = z16;
            d0Var.P++;
            if (d0Var.I > 0) {
                if (z16) {
                    d0Var.Z++;
                } else {
                    d0Var.Y++;
                }
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onWaiting", d0Var), null);
            try {
                byte[] bArrH = j1.n().f345592b.f66669d.H(120, 20);
                if (bArrH != null) {
                    LinkedList<ds0> linkedList = new LinkedList();
                    ConnectRecord[] connectRecordArrDeserialize = ConnectRecordSerializer.deserialize(bArrH);
                    if (connectRecordArrDeserialize != null) {
                        Iterator it = ((ArrayList) ph5.v.v(connectRecordArrDeserialize, ConnectRecord.class)).iterator();
                        while (it.hasNext()) {
                            ConnectRecord connectRecord = (ConnectRecord) it.next();
                            ds0 ds0Var = new ds0();
                            ds0Var.set(3, Long.valueOf(connectRecord.costMs));
                            ds0Var.set(1, Boolean.valueOf(connectRecord.connectSucceed));
                            ds0Var.set(2, Long.valueOf(connectRecord.beginTimestampMs));
                            ds0Var.set(0, Integer.valueOf(connectRecord.protoType));
                            linkedList.add(ds0Var);
                        }
                    }
                    if (linkedList.size() > 1) {
                        ph5.g0.t(linkedList, new g0());
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(d0Var.f231989a);
                    sb6.append(' ');
                    ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                    for (ds0 ds0Var2 : linkedList) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("proto:");
                        sb7.append(ds0Var2.getInteger(0) == 1 ? "QUIC" : "TCP");
                        sb7.append(" succeed:");
                        sb7.append(ds0Var2.getBoolean(1));
                        sb7.append(" begin:");
                        sb7.append(ds0Var2.getLong(2));
                        sb7.append(" cost:");
                        sb7.append(ds0Var2.getLong(3));
                        arrayList.add(sb7.toString());
                    }
                    sb6.append(arrayList);
                    m2.j("Finder.FinderVideoPlayReporter", "dumpCgiCostInfo " + sb6.toString(), null);
                }
            } catch (Throwable th6) {
                m2.e("Finder.FinderVideoPlayReporter", d0Var.f231989a + " CGI.REC deserialize " + th6, null);
            }
        }
    }

    public void D(b74.b data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.A = false;
            long j16 = d0Var.Q;
            if (j16 > 0) {
                long j17 = data.f12961b - j16;
                d0Var.R += j17;
                yt2 yt2Var = new yt2();
                yt2Var.set(2, Integer.valueOf((int) j17));
                yt2Var.set(1, Integer.valueOf((int) d0Var.f232017o));
                if (d0Var.f232020p0) {
                    yt2Var.set(0, 1);
                } else if (d0Var.P == 1 && d0Var.Y == 0) {
                    yt2Var.set(0, 2);
                } else {
                    yt2Var.set(0, 0);
                }
                d0Var.f232008j0.add(yt2Var);
                d0Var.Q = 0L;
                m2.j("Finder.FinderVideoPlayReporter", f("onWaitingEnd", d0Var) + " totalWaitingTime:" + d0Var.R, null);
            }
        }
    }

    public final void E(d0 d0Var) {
        if (this.f232149g) {
            m2.j("Finder.FinderVideoPlayReporter", d0Var != null ? f("report17000", d0Var) : null, null);
            if (d0Var != null) {
                f0 f0Var = d0Var.V;
                e0 e0Var = d0Var.W;
                if (f0Var == null || e0Var == null) {
                    return;
                }
                WCStoryVideoPlayReportStruct wCStoryVideoPlayReportStruct = new WCStoryVideoPlayReportStruct();
                long jC = fi5.d.c((d0Var.f232023r * dl2.w.c(dl2.w.f214876a, d0Var.f231995d, false, false, false, 14, null).field_totalSize) / 100.0f);
                wCStoryVideoPlayReportStruct.f59200d = wCStoryVideoPlayReportStruct.b("StoryId", ah0.v.t(d0Var.f231993c), true);
                wCStoryVideoPlayReportStruct.f59201e = this.f232143a.getInteger(5) + 100;
                wCStoryVideoPlayReportStruct.f59202f = d0Var.f232037y;
                wCStoryVideoPlayReportStruct.f59203g = d0Var.f232011l == 0 ? 1L : 0L;
                wCStoryVideoPlayReportStruct.f59204h = d0Var.f232003h;
                wCStoryVideoPlayReportStruct.f59205i = fi5.d.c((r11 * d0Var.f232015n) / 100.0f);
                wCStoryVideoPlayReportStruct.f59206j = d0Var.I;
                wCStoryVideoPlayReportStruct.f59207k = d0Var.f232029u;
                wCStoryVideoPlayReportStruct.f59208l = d0Var.Y;
                wCStoryVideoPlayReportStruct.f59210n = 0L;
                wCStoryVideoPlayReportStruct.f59211o = 0L;
                wCStoryVideoPlayReportStruct.f59212p = e0Var.f232069b;
                wCStoryVideoPlayReportStruct.f59213q = wCStoryVideoPlayReportStruct.b("ErrorDescription", "", true);
                wCStoryVideoPlayReportStruct.f59214r = d0Var.f232026s0;
                wCStoryVideoPlayReportStruct.f59215s = wCStoryVideoPlayReportStruct.b("VideoFormat", String.valueOf(f0Var.f232097b), true);
                wCStoryVideoPlayReportStruct.Z = wCStoryVideoPlayReportStruct.b("VideoFlag", f0Var.f232098c, true);
                wCStoryVideoPlayReportStruct.f59216t = e0Var.f232070c;
                wCStoryVideoPlayReportStruct.f59217u = e0Var.f232071d;
                wCStoryVideoPlayReportStruct.f59218v = e0Var.f232073f;
                wCStoryVideoPlayReportStruct.f59219w = e0Var.f232072e;
                wCStoryVideoPlayReportStruct.f59220x = e0Var.f232069b;
                wCStoryVideoPlayReportStruct.f59221y = e0Var.f232074g;
                wCStoryVideoPlayReportStruct.f59222z = e0Var.f232075h;
                wCStoryVideoPlayReportStruct.A = e0Var.f232076i;
                wCStoryVideoPlayReportStruct.B = e0Var.f232077j;
                wCStoryVideoPlayReportStruct.C = e0Var.f232078k ? 1L : 0L;
                wCStoryVideoPlayReportStruct.D = e0Var.f232079l;
                wCStoryVideoPlayReportStruct.E = e0Var.f232080m;
                wCStoryVideoPlayReportStruct.F = e0Var.f232081n;
                wCStoryVideoPlayReportStruct.G = e0Var.f232082o;
                wCStoryVideoPlayReportStruct.H = e0Var.f232083p;
                wCStoryVideoPlayReportStruct.I = e0Var.f232084q ? 1L : 0L;
                wCStoryVideoPlayReportStruct.f59196J = e0Var.f232085r;
                wCStoryVideoPlayReportStruct.K = e0Var.f232086s;
                wCStoryVideoPlayReportStruct.L = e0Var.f232087t;
                wCStoryVideoPlayReportStruct.M = wCStoryVideoPlayReportStruct.b("Iplist", e0Var.f232088u, true);
                wCStoryVideoPlayReportStruct.N = wCStoryVideoPlayReportStruct.b("XClientIp", e0Var.f232089v, true);
                wCStoryVideoPlayReportStruct.O = e0Var.f232090w ? 1L : 0L;
                wCStoryVideoPlayReportStruct.P = f0Var.f232099d;
                wCStoryVideoPlayReportStruct.Q = 0L;
                wCStoryVideoPlayReportStruct.R = d0Var.f232035x;
                wCStoryVideoPlayReportStruct.S = d0Var.f232009k;
                wCStoryVideoPlayReportStruct.T = jC;
                wCStoryVideoPlayReportStruct.U = 0L;
                wCStoryVideoPlayReportStruct.V = e0Var.f232091x;
                wCStoryVideoPlayReportStruct.W = e0Var.f232092y;
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                wCStoryVideoPlayReportStruct.X = 64L;
                wCStoryVideoPlayReportStruct.Y = e0Var.C;
                int i16 = d0Var.P;
                if (i16 == 0) {
                    wCStoryVideoPlayReportStruct.f59209m = 0L;
                } else {
                    wCStoryVideoPlayReportStruct.f59209m = d0Var.R / i16;
                }
                wCStoryVideoPlayReportStruct.k();
                ((f3) n0.c(f3.class)).Dg(wCStoryVideoPlayReportStruct);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:372:0x0720 A[Catch: Exception -> 0x0730, TryCatch #0 {Exception -> 0x0730, blocks: (B:363:0x0705, B:366:0x070f, B:371:0x071a, B:373:0x0725, B:372:0x0720), top: B:434:0x0705 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(fn2.d0 r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fn2.m0.F(fn2.d0):void");
    }

    public final void G(d0 d0Var) throws JSONException {
        if (d0Var.O > 1000 || d0Var.Y > 0 || d0Var.Z > 0) {
            al2 contextObj = this.f232143a;
            this.f232148f.getClass();
            kotlin.jvm.internal.o.g(contextObj, "contextObj");
            FinderVideoPlayLoadingStruct finderVideoPlayLoadingStruct = new FinderVideoPlayLoadingStruct();
            finderVideoPlayLoadingStruct.f55176d = finderVideoPlayLoadingStruct.b("FeedId", ah0.v.t(d0Var.f231993c), true);
            finderVideoPlayLoadingStruct.f55177e = contextObj.getInteger(5);
            finderVideoPlayLoadingStruct.f55178f = d0Var.f232011l;
            finderVideoPlayLoadingStruct.f55179g = d0Var.f232017o / 1000;
            finderVideoPlayLoadingStruct.f55180h = d0Var.f232023r;
            finderVideoPlayLoadingStruct.f55181i = finderVideoPlayLoadingStruct.b("SvrBypass", d0Var.L0, true);
            finderVideoPlayLoadingStruct.f55182j = d0Var.O;
            finderVideoPlayLoadingStruct.f55183k = (int) d0Var.Y;
            JSONArray jSONArray = new JSONArray();
            for (yt2 yt2Var : d0Var.f232008j0) {
                if (yt2Var.getInteger(0) == 1) {
                    finderVideoPlayLoadingStruct.f55185m++;
                    finderVideoPlayLoadingStruct.f55186n += yt2Var.getInteger(2);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("waitMs", yt2Var.getInteger(2));
                    jSONObject.put("percent", yt2Var.getInteger(1));
                    jSONObject.put("type", yt2Var.getInteger(0));
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
            finderVideoPlayLoadingStruct.f55184l = Math.max(0L, d0Var.R - finderVideoPlayLoadingStruct.f55186n);
            String string = jSONArray.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderVideoPlayLoadingStruct.f55187o = finderVideoPlayLoadingStruct.b("waittingDetail", wk5.i0.r(string, ",", ";", false), true);
            m2.j("FinderVideoPlayLoading", "report waitingCountInSeeking:" + d0Var.Z + ' ' + finderVideoPlayLoadingStruct.n(), null);
            finderVideoPlayLoadingStruct.l();
        }
    }

    public final void H(FinderVideoPlayStruct finderVideoPlayStruct, d0 d0Var) {
        if (this.f232150h) {
            ArrayList arrayList = new ArrayList(8);
            long j16 = finderVideoPlayStruct.K;
            int i16 = this.f232152j;
            if (j16 > 0) {
                IDKey iDKey = new IDKey();
                iDKey.SetID(i16);
                iDKey.SetKey(0);
                iDKey.SetValue(finderVideoPlayStruct.K);
                arrayList.add(iDKey);
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.K > 0) {
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(i16);
                iDKey2.SetKey(1);
                iDKey2.SetValue(finderVideoPlayStruct.K);
                arrayList.add(iDKey2);
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.f55201h > 0) {
                IDKey iDKey3 = new IDKey();
                iDKey3.SetID(i16);
                iDKey3.SetKey(2);
                iDKey3.SetValue(1L);
                arrayList.add(iDKey3);
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.C > 0) {
                IDKey iDKey4 = new IDKey();
                iDKey4.SetID(i16);
                iDKey4.SetKey(3);
                iDKey4.SetValue(finderVideoPlayStruct.C);
                arrayList.add(iDKey4);
                long j17 = finderVideoPlayStruct.C;
                if (j17 <= 500) {
                    IDKey iDKey5 = new IDKey();
                    iDKey5.SetID(i16);
                    iDKey5.SetKey(5);
                    iDKey5.SetValue(1L);
                    arrayList.add(iDKey5);
                } else if (j17 <= 1000) {
                    IDKey iDKey6 = new IDKey();
                    iDKey6.SetID(i16);
                    iDKey6.SetKey(6);
                    iDKey6.SetValue(1L);
                    arrayList.add(iDKey6);
                } else if (j17 > 1000) {
                    IDKey iDKey7 = new IDKey();
                    iDKey7.SetID(i16);
                    iDKey7.SetKey(7);
                    iDKey7.SetValue(1L);
                    arrayList.add(iDKey7);
                }
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.f55196e0 > 0) {
                IDKey iDKey8 = new IDKey();
                iDKey8.SetID(i16);
                iDKey8.SetKey(4);
                iDKey8.SetValue(finderVideoPlayStruct.f55196e0);
                arrayList.add(iDKey8);
            }
            if (finderVideoPlayStruct.R == 1) {
                IDKey iDKey9 = new IDKey();
                iDKey9.SetID(i16);
                iDKey9.SetValue(1L);
                int i17 = d0Var.T;
                if (i17 == 102) {
                    iDKey9.SetKey(104);
                    arrayList.add(iDKey9);
                } else if (i17 == 101) {
                    iDKey9.SetKey(105);
                    arrayList.add(iDKey9);
                }
            }
            IDKey iDKey10 = new IDKey();
            iDKey10.SetID(i16);
            iDKey10.SetKey(100);
            iDKey10.SetValue(1L);
            arrayList.add(iDKey10);
            if (finderVideoPlayStruct.f55229v > 0) {
                IDKey iDKey11 = new IDKey();
                iDKey11.SetID(i16);
                iDKey11.SetKey(101);
                iDKey11.SetValue(1L);
                arrayList.add(iDKey11);
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.C > 0) {
                IDKey iDKey12 = new IDKey();
                iDKey12.SetID(i16);
                iDKey12.SetKey(102);
                iDKey12.SetValue(1L);
                arrayList.add(iDKey12);
            }
            if (finderVideoPlayStruct.f55229v > 0 && finderVideoPlayStruct.f55196e0 > 0) {
                IDKey iDKey13 = new IDKey();
                iDKey13.SetID(i16);
                iDKey13.SetKey(103);
                iDKey13.SetValue(1L);
                arrayList.add(iDKey13);
            }
            if (!arrayList.isEmpty()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
            }
        }
    }

    public final void I(long j16, FinderVideoPlayStruct finderVideoPlayStruct) {
        boolean zE;
        xg.b bVar;
        StringBuilder sb6 = new StringBuilder("updateApmInfoOnStop, currProfiler=");
        ug.c cVar = this.f232153k;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("Finder.FinderVideoPlayReporter", sb6.toString(), null);
        try {
            JSONObject jSONObject = new JSONObject();
            com.tencent.mm.sdk.platformtools.c0 c0Var = ri2.j.f346354c;
            ri2.h hVar = (ri2.h) c0Var.b(Long.valueOf(j16));
            if (hVar != null) {
                jSONObject.put("feed_id", ah0.v.t(j16));
                jSONObject.put("jank", hVar.f());
                jSONObject.put("big_jank", hVar.c());
                jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, hVar.e());
                jSONObject.put("display_fps", hVar.f346325b);
                jSONObject.put(oa.b.SCORE, 0);
                jSONObject.put("duration_ms", hVar.d());
            }
            c0Var.e(Long.valueOf(j16));
            ug.c cVar2 = this.f232153k;
            if (cVar2 != null) {
                synchronized (cVar2) {
                    try {
                        synchronized (cVar2) {
                            c1 c1Var = cVar2.f372746c;
                            zE = c1Var != null ? c1Var.E() : false;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (zE) {
                    c1 c1VarC = cVar2.c();
                    if (c1VarC != null && (bVar = c1VarC.f436320l) != null) {
                        long j17 = bVar.f423250n;
                        int i16 = bVar.f423241e;
                        if (wg.t.f391875k == null) {
                            synchronized ("Matrix.battery.LifeCycle") {
                                if (wg.t.f391875k == null) {
                                    throw new IllegalStateException("Call #init() first!".toString());
                                }
                            }
                        }
                        wg.t tVar = wg.t.f391875k;
                        kotlin.jvm.internal.o.d(tVar);
                        boolean zC = tVar.c().c();
                        int iS = c1VarC.s();
                        int iA = c1VarC.A();
                        b3 b3VarB = c1VarC.B(vg.f.class);
                        float fE = b3VarB != null ? yh.b0.e((float) b3VarB.f436306h, 2) : 0.0f;
                        jSONObject.put("duringMillis", j17);
                        jSONObject.put("devChargingRate", i16);
                        jSONObject.put("powerSaveMode", zC ? 1 : 0);
                        jSONObject.put("cpuLoad", iS);
                        jSONObject.put("cpuLoadNor", iA);
                        jSONObject.put("gpuLoad", Float.valueOf(fE));
                        c1VarC.C(t1.class, new h0(this, jSONObject));
                        c1VarC.C(c2.class, new i0(this, jSONObject));
                        c1VarC.C(nh.l.class, new j0(this, jSONObject));
                        c1VarC.u(vg.b.class, new k0(jSONObject));
                        b3 b3VarB2 = c1VarC.B(vg.c.class);
                        if (b3VarB2 != null) {
                            float fE2 = e(this, b3VarB2.f436306h);
                            float fE3 = e(this, b3VarB2.f436304f);
                            float fE4 = e(this, b3VarB2.f436305g);
                            jSONObject.put("batteryVoltageAvg", Float.valueOf(fE2));
                            jSONObject.put("batteryVoltageMax", Float.valueOf(fE3));
                            jSONObject.put("batteryVoltageMin", Float.valueOf(fE4));
                        }
                        b3 b3VarB3 = c1VarC.B(r1.class);
                        if (b3VarB3 != null) {
                            float fE5 = e(this, b3VarB3.f436306h);
                            float fE6 = e(this, b3VarB3.f436304f);
                            float fE7 = e(this, b3VarB3.f436305g);
                            jSONObject.put("batteryCurrentAvg", Float.valueOf(fE5));
                            jSONObject.put("batteryCurrentMax", Float.valueOf(fE6));
                            jSONObject.put("batteryCurrentMin", Float.valueOf(fE7));
                        }
                        c1VarC.u(bh.g.class, new l0(this, jSONObject));
                        i4 i4Var = i4.f424949a;
                        Object systemService = a3.f181960a.getSystemService("power");
                        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                        jSONObject.put("lowPowerMode", ((PowerManager) systemService).isPowerSaveMode() ? 1 : 0);
                        Context context = a3.f181960a;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        jSONObject.put("thermalState", dh.m.l(context));
                        jSONObject.put("batteryChargeInfo", i4Var.e());
                        Context context2 = a3.f181960a;
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        jSONObject.put("batteryInfo", dh.m.i(context2));
                        jSONObject.put("cpuUsage", 0);
                        jSONObject.put("deviceCpuUsage", i4Var.f());
                    }
                    cVar2.b();
                } else {
                    m2.s("Finder.FinderVideoPlayReporter", "no yet started, skip it", null);
                }
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderVideoPlayStruct.D0 = finderVideoPlayStruct.b("ampInfo", wk5.i0.r(string, ",", ";", false), true);
        } catch (Throwable th7) {
            m2.e("Finder.FinderVideoPlayReporter", "updateApmInfoOnStop " + th7, null);
        }
    }

    public void J(int i16, String contextId) {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        this.f232143a.set(1, contextId);
        this.f232143a.set(5, Integer.valueOf(i16));
        m2.j("Finder.FinderVideoPlayReporter", "updateReportContext " + i16 + ' ' + contextId, null);
    }

    @Override // b74.r
    public void c(b74.b data, String str) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.X = true;
            m2.j("Finder.FinderVideoPlayReporter", f("onDownloadStart", d0Var), null);
        }
    }

    @Override // b74.r
    public void d(b74.h data, String str) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("Finder.FinderVideoPlayReporter", "onDownloadStop", null);
        ConcurrentHashMap concurrentHashMap = this.f232146d;
        long j16 = data.f12960a;
        d0 d0Var = (d0) concurrentHashMap.get(Long.valueOf(j16));
        dm.g gVar = data.f12982d;
        dm.n nVar = data.f12981c;
        if (d0Var != null && d0Var.X) {
            if (nVar != null && d0Var.V == null) {
                d0Var.V = i(nVar);
            }
            if (gVar != null && d0Var.W == null) {
                d0Var.W = h(gVar);
            }
            d0Var.X = false;
            m2.j("Finder.FinderVideoPlayReporter", f("onDownloadStop", d0Var), null);
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f232144b;
        ArrayList<d0> arrayList = new ArrayList();
        for (Object obj : concurrentLinkedDeque) {
            if (((d0) obj).f231993c == j16) {
                arrayList.add(obj);
            }
        }
        ArrayList<d0> arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (d0 d0Var2 : arrayList) {
            if (nVar != null && d0Var2.V == null) {
                d0Var2.V = i(nVar);
            }
            if (gVar != null && d0Var2.W == null) {
                d0Var2.W = h(gVar);
            }
            arrayList2.add(d0Var2);
        }
        concurrentLinkedDeque.removeAll(arrayList2);
        m2.j("Finder.FinderVideoPlayReporter", "lazyReportDataList " + concurrentLinkedDeque.size() + " reportList " + arrayList2.size(), null);
        for (d0 d0Var3 : arrayList2) {
            F(d0Var3);
            E(d0Var3);
        }
    }

    public final String f(String str, d0 d0Var) {
        return d0Var.f231989a + ' ' + str + " position:" + d0Var.f232011l + " bgPreparedStatus:" + d0Var.B0;
    }

    public final b0 g(List list) {
        if (list.isEmpty()) {
            return new b0(0L, 0L, 0.0f, 0.0f);
        }
        Long l16 = (Long) ph5.n0.m0(list);
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        Long l17 = (Long) ph5.n0.k0(list);
        long jLongValue2 = l17 != null ? l17.longValue() : 0L;
        float fH0 = ph5.n0.H0(list) / list.size();
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf((float) Math.pow(((Number) it.next()).longValue() - fH0, 2)));
        }
        return new b0(jLongValue, jLongValue2, fH0, list.size() > 1 ? ph5.n0.F0(arrayList) / (list.size() - 1) : 0.0f);
    }

    public final e0 h(dm.g gVar) {
        String str = gVar.f214923a;
        if (str == null) {
            str = "";
        }
        e0 e0Var = new e0(str);
        e0Var.f232069b = gVar.field_retCode;
        e0Var.f232070c = gVar.field_fileLength;
        e0Var.f232071d = gVar.field_recvedBytes;
        e0Var.f232072e = gVar.field_endTime;
        e0Var.f232073f = gVar.field_startTime;
        e0Var.f232074g = gVar.field_enQueueTime;
        e0Var.f232075h = gVar.field_moovRequestTimes;
        e0Var.f232076i = gVar.field_moovCost;
        e0Var.f232077j = gVar.field_moovSize;
        e0Var.f232078k = gVar.field_moovCompleted;
        e0Var.f232079l = gVar.field_moovFailReason;
        e0Var.f232080m = gVar.field_firstConnectCost;
        e0Var.f232081n = gVar.field_firstRequestCost;
        e0Var.f232082o = gVar.field_firstRequestSize;
        e0Var.f232083p = gVar.field_firstRequestDownloadSize;
        e0Var.f232084q = gVar.field_firstRequestCompleted;
        e0Var.f232085r = gVar.field_averageSpeed;
        e0Var.f232086s = gVar.field_averageConnectCost;
        e0Var.f232087t = gVar.field_netConnectTimes;
        String strA = gVar.a();
        if (strA != null) {
            e0Var.f232088u = strA;
        }
        String str2 = gVar.field_clientIP;
        if (str2 != null) {
            e0Var.f232089v = str2;
        }
        e0Var.f232090w = gVar.field_isCrossNet;
        e0Var.f232091x = gVar.f214932j;
        e0Var.f232092y = gVar.f214933k;
        String str3 = gVar.f214926d;
        if (str3 != null) {
            e0Var.f232093z = str3;
        }
        e0Var.A = gVar.f214927e;
        e0Var.B = gVar.f214928f;
        e0Var.C = gVar.f214934l;
        String field_videoCdnMsg = gVar.field_videoCdnMsg;
        kotlin.jvm.internal.o.f(field_videoCdnMsg, "field_videoCdnMsg");
        e0Var.D = field_videoCdnMsg;
        String field_videoFlag = gVar.field_videoFlag;
        kotlin.jvm.internal.o.f(field_videoFlag, "field_videoFlag");
        String profile = gVar.f214935m;
        kotlin.jvm.internal.o.f(profile, "profile");
        e0Var.E = wk5.i0.r(profile, ",", ";", false);
        e0Var.F = gVar.field_waitResponseCostTime;
        e0Var.G = gVar.f214932j;
        e0Var.H = gVar.field_receiveCostTime;
        return e0Var;
    }

    public final f0 i(dm.n nVar) {
        String str = nVar.field_mediaId;
        if (str == null) {
            str = "";
        }
        f0 f0Var = new f0(str);
        f0Var.f232097b = nVar.field_requestVideoFormat;
        String videoFlag = nVar.O1;
        kotlin.jvm.internal.o.f(videoFlag, "videoFlag");
        f0Var.f232098c = videoFlag;
        f0Var.f232099d = nVar.N1;
        return f0Var;
    }

    public final c0 j(List list, long j16, long j17, long j18) {
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue < j16) {
                i16++;
            } else {
                if (j16 <= jLongValue && jLongValue < j17) {
                    i17++;
                } else {
                    if (j17 <= jLongValue && jLongValue < j18) {
                        i18++;
                    } else if (jLongValue >= j18) {
                        i19++;
                    }
                }
            }
        }
        return new c0(i16, i17, i18, i19);
    }

    public final void k(d0 d0Var) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        d0Var.f232014m0 = ((AudioManager) systemService).getStreamVolume(3);
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class);
        String str = d0Var.f232001g;
        ((n90.e) oVar).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            d0Var.f232026s0 = bVarC.f152631b;
            d0Var.f232028t0 = bVarC.f152636g;
        }
        if (d0Var.O == 0) {
            d0Var.O = d0Var.M0 ? d0Var.N : Long.max(d0Var.M, d0Var.L);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (d0Var.f232013m == 0) {
            d0Var.f232013m = jUptimeMillis - d0Var.f232009k;
            long j16 = d0Var.E;
            if (j16 > 0) {
                d0Var.D += jUptimeMillis - j16;
                d0Var.E = 0L;
            }
            long j17 = d0Var.G;
            if (j17 > 0) {
                d0Var.F += jUptimeMillis - j17;
                d0Var.G = 0L;
            }
        }
        long j18 = d0Var.Q;
        if (j18 > 0) {
            d0Var.R += jUptimeMillis - j18;
            yt2 yt2Var = new yt2();
            yt2Var.set(2, Integer.valueOf((int) (jUptimeMillis - d0Var.Q)));
            yt2Var.set(1, Integer.valueOf((int) d0Var.f232017o));
            yt2Var.set(0, 0);
            d0Var.f232008j0.add(yt2Var);
            d0Var.Q = 0L;
        }
        if (d0Var.I == 0 && d0Var.A && d0Var.f232015n < 5) {
            d0Var.B = 1;
        }
    }

    public final String l(String str, d0 d0Var) {
        StringBuilder sb6 = new StringBuilder("kernelFirstFrameTimeInfo \n");
        sb6.append(str);
        sb6.append(" \n==> firstLoadTime:");
        sb6.append(d0Var.H);
        sb6.append(" firstFrameTime:");
        sb6.append(d0Var.I);
        sb6.append(" \n==========\n==> max:");
        sb6.append(d0Var.M0 ? d0Var.N : Long.max(d0Var.M, d0Var.L));
        sb6.append(" onStartTime:");
        sb6.append(d0Var.L);
        sb6.append(" userPrepared:");
        sb6.append(d0Var.K);
        sb6.append(" playerPrepared:");
        sb6.append(d0Var.f231988J);
        sb6.append(" firstVideo:");
        sb6.append(d0Var.M);
        sb6.append(" firstAudio:");
        sb6.append(d0Var.N);
        return sb6.toString();
    }

    public void m(b74.f data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.f232025s = data.f12961b - d0Var.f232009k;
            dm.g gVar = data.f12978c;
            if (gVar != null && d0Var.W == null) {
                d0Var.W = h(gVar);
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onDownloadFinish", d0Var), null);
        }
    }

    public void n(b74.g data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            long j16 = data.f12980d;
            int i16 = j16 != 0 ? (int) ((data.f12979c * 100.0f) / j16) : 0;
            if (i16 > d0Var.f232027t) {
                d0Var.f232027t = i16;
            }
        }
    }

    public void o(b74.i data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            if (d0Var.N == 0) {
                d0Var.N = data.f12961b - d0Var.f232009k;
            }
            long j16 = d0Var.N;
            long j17 = d0Var.D;
            if (j16 > j17) {
                d0Var.N = j16 - j17;
            }
            d0Var.M0 = true;
            m2.j("Finder.FinderVideoPlayReporter", f("onFirstAudioFrameRendered", d0Var) + " onFirstAudioFrameRendered:" + d0Var.N + ' ' + l("onFirstAudioFrameRendered", d0Var), null);
        }
    }

    public void p(b74.j data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            if (d0Var.I == 0) {
                long j16 = data.f12961b - d0Var.f232009k;
                d0Var.I = j16;
                long j17 = d0Var.D;
                if (j16 > j17) {
                    d0Var.I = j16 - j17;
                }
                long j18 = d0Var.I;
                kn2.a aVar = this.f232147e;
                aVar.f291728d = j18;
                long j19 = aVar.f291726b + j18;
                aVar.f291726b = j19;
                int i16 = aVar.f291727c + 1;
                aVar.f291727c = i16;
                m2.j(aVar.f291725a, "count:" + aVar.f291727c + " current:" + aVar.f291728d + ",  average:" + ((j19 * 1.0f) / i16), null);
            }
            long j26 = d0Var.H;
            long j27 = data.f12984d;
            if (j26 == 0) {
                d0Var.H = j27;
            }
            if (d0Var.f231988J == 0) {
                d0Var.f231988J = j27;
            }
            d0Var.T = data.f12983c;
            if (d0Var.I > 1000) {
                m2.j("Finder.FinderVideoPlayReporter", f("firstFrameTimeCauseBuffering", d0Var) + " firstFrameTime:" + d0Var.I + " firstLoadTime:" + d0Var.H + " playDecoderType=" + d0Var.T, null);
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onFirstFrameUpdate", d0Var) + " firstFrameTime:" + d0Var.I + " firstLoadTime:" + d0Var.H + " playDecoderType=" + d0Var.T + ' ' + l("onFirstFrameUpdate", d0Var), null);
        }
    }

    public void q(b74.j data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            if (d0Var.M == 0) {
                long j16 = data.f12961b - d0Var.f232009k;
                d0Var.M = j16;
                long j17 = d0Var.D;
                if (j16 > j17) {
                    d0Var.M = j16 - j17;
                }
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onFirstVideoFrameRendered", d0Var) + " firstVideoFrameRendered:" + d0Var.M + ' ' + l("onFirstVideoFrameRendered", d0Var), null);
        }
    }

    public void r(b74.k data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            if (d0Var.f232029u == 0) {
                d0Var.f232029u = (data.f12961b - d0Var.f232009k) - d0Var.D;
            }
            d0Var.f232031v = data.f12985c + data.f12986d;
            d0Var.A = false;
            m2.j("Finder.FinderVideoPlayReporter", f("onMoovReady", d0Var) + " moovReadyTime:" + d0Var.f232029u, null);
        }
    }

    public void s(b74.l data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            b74.a aVar = data.f12987c;
            d0Var.H0 = aVar != null ? aVar.a() : null;
            d0Var.f232034w0 = false;
            long j16 = data.f12961b;
            d0Var.E = j16;
            long j17 = d0Var.G;
            if (j17 > 0) {
                d0Var.F += j16 - j17;
                d0Var.G = 0L;
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onPause", d0Var) + " realPlayTime:" + d0Var.F, null);
        }
    }

    public void t(b74.m data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.A0 = data.f12988c;
            m2.j("Finder.FinderVideoPlayReporter", f("onPlayError", d0Var) + " playerErrCode:" + d0Var.A0, null);
        }
    }

    public void u(b74.q data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            HashSet hashSet = d0Var.f232010k0;
            long j16 = data.f12993c;
            hashSet.add(Long.valueOf(j16));
            d0Var.f232017o = j16;
            d0Var.f232019p = Long.max(d0Var.f232019p, j16);
            long j17 = data.f12994d;
            int i16 = j17 != 0 ? (int) ((j16 * 100.0f) / j17) : 0;
            if (i16 > d0Var.f232015n) {
                d0Var.f232015n = i16;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = d0Var.Q0;
            if (!copyOnWriteArrayList.isEmpty() || j16 >= 1) {
                copyOnWriteArrayList.add(Long.valueOf(data.f12995e));
            }
        }
    }

    public void v(b74.o data) {
        kotlin.jvm.internal.o.g(data, "data");
        b74.s sVar = data.f12991c;
        this.f232145c = sVar != null ? sVar.f12997b : this.f232145c;
        m2.j("Finder.FinderVideoPlayReporter", "onPlayerConfig enableRendererSharpen:" + this.f232145c, null);
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.C0 = sVar != null ? sVar.f12996a : -1;
            d0Var.D0 = sVar != null ? sVar.f12998c : -1;
            d0Var.E0 = sVar != null ? sVar.f12999d : -1;
            String str = sVar != null ? sVar.f13001f : null;
            if (str == null) {
                str = "0";
            }
            d0Var.F0 = str;
            d0Var.G0 = sVar != null ? sVar.f13000e : -1;
            m2.j("Finder.FinderVideoPlayReporter", f("onPlayerConfig", d0Var) + " mediaCodecInitDuration " + d0Var.G0 + " enableMediaCodecReuse:" + d0Var.C0 + " mediaCodecReuseEnabled:" + d0Var.D0 + " mediaCodecReused:" + d0Var.E0 + " mediaCodecErrorCode:" + d0Var.F0, null);
        }
    }

    public void w(b74.p data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            if (d0Var.K == 0) {
                long j16 = d0Var.f232009k;
                if (j16 != 0) {
                    d0Var.K = data.f12961b - j16;
                }
            }
            long j17 = d0Var.K;
            long j18 = d0Var.D;
            if (j17 > j18) {
                d0Var.K = j17 - j18;
            }
            if (d0Var.f231988J == 0) {
                d0Var.f231988J = data.f12992c;
            }
            d3 d3VarC = dl2.w.c(dl2.w.f214876a, d0Var.f231995d, false, false, false, 14, null);
            int i16 = d3VarC.field_videoCodecId;
            d0Var.f232032v0 = i16 != 26 ? i16 != 172 ? i16 != 193 ? Platform.UNKNOWN : "H266" : "H265" : "H264";
            d0Var.f232026s0 = d3VarC.field_videoBitrate;
            d0Var.f232028t0 = d3VarC.field_audioBitrate;
            d0Var.f232036x0 = d3VarC.field_frameRate;
            m2.j("Finder.FinderVideoPlayReporter", f("onPrepared", d0Var) + " playerPreparedTime:" + d0Var.K + ' ' + l("onPrepared", d0Var), null);
        }
    }

    public void x() throws JSONException {
        StringBuilder sb6 = new StringBuilder("onRelease(), size:");
        ConcurrentHashMap concurrentHashMap = this.f232146d;
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        m2.j("Finder.FinderVideoPlayReporter", sb6.toString(), null);
        Iterator it = this.f232146d.entrySet().iterator();
        while (it.hasNext()) {
            d0 d0Var = (d0) ((Map.Entry) it.next()).getValue();
            k(d0Var);
            m2.j("Finder.FinderVideoPlayReporter", f("onRelease", d0Var) + " playTime:" + d0Var.f232013m + " pauseTotalTime:" + d0Var.D + " realPlayTime:" + d0Var.F + " playStatus:" + d0Var.B, null);
            F(d0Var);
            E(d0Var);
        }
        this.f232146d = new ConcurrentHashMap();
    }

    public void y(b74.b data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.f232039z++;
            HashMap map = new HashMap();
            String string = this.f232143a.getString(2);
            if (string == null) {
                string = "";
            }
            map.put("finder_tab_context_id", string);
            String string2 = this.f232143a.getString(1);
            map.put("finder_context_id", string2 != null ? string2 : "");
            map.put("comment_scene", Integer.valueOf(this.f232143a.getInteger(5)));
            map.put("feed_id", ah0.v.t(d0Var.f231993c));
            map.put("session_buffer", ((f3) n0.c(f3.class)).Md(d0Var.f231993c, this.f232143a.getInteger(5)));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb("progress_completion", null, map, 1, false);
        }
    }

    public void z(b74.b data) {
        kotlin.jvm.internal.o.g(data, "data");
        d0 d0Var = (d0) this.f232146d.get(Long.valueOf(data.f12960a));
        if (d0Var != null) {
            d0Var.f232034w0 = true;
            long j16 = data.f12961b;
            d0Var.G = j16;
            long j17 = d0Var.E;
            if (j17 > 0) {
                d0Var.D += j16 - j17;
                d0Var.E = 0L;
            }
            if (d0Var.L == 0) {
                long j18 = j16 - d0Var.f232009k;
                d0Var.L = j18;
                long j19 = d0Var.E;
                if (j18 >= j19) {
                    d0Var.L = j18 - j19;
                }
                m2.j("Finder.FinderVideoPlayReporter", f("firstCallStartPlayer", d0Var) + ' ' + l("firstCallStartPlayer", d0Var), null);
            }
            m2.j("Finder.FinderVideoPlayReporter", f("onResume", d0Var) + " onResume:" + d0Var.D, null);
        }
    }
}
