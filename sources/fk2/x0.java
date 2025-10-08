package fk2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;
import wq4.al2;
import wq4.gh;
import wq4.hj0;
import wq4.u06;

/* loaded from: classes2.dex */
public final class x0 extends o0 {

    /* renamed from: u, reason: collision with root package name */
    public final ConcurrentLinkedQueue f230679u;

    /* renamed from: v, reason: collision with root package name */
    public d4 f230680v;

    /* renamed from: w, reason: collision with root package name */
    public final ConcurrentLinkedQueue f230681w;

    /* renamed from: x, reason: collision with root package name */
    public final ConcurrentLinkedQueue f230682x;

    /* renamed from: y, reason: collision with root package name */
    public long f230683y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f230684z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230679u = new ConcurrentLinkedQueue();
        this.f230681w = new ConcurrentLinkedQueue();
        this.f230682x = new ConcurrentLinkedQueue();
    }

    @Override // fk2.o0
    public LinkedList A0() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f230679u;
        if (concurrentLinkedQueue.size() <= 0) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList(concurrentLinkedQueue);
        concurrentLinkedQueue.clear();
        k4.f230413a.b(linkedList, this.f230518h, 0);
        return linkedList;
    }

    public final void B0(d4 d4Var) {
        oh5.l lVarF = dl2.w.f214876a.f(d4Var.f230251a);
        C0(d4Var, (int) ((Number) lVarF.f319907d).floatValue(), ((Number) lVarF.f319908e).intValue());
    }

    public final void C0(d4 d4Var, int i16, int i17) {
        if (i17 == 0) {
            return;
        }
        d4Var.E = i16;
        d4Var.Q.add(Integer.valueOf(i16));
        int i18 = (int) ((i16 * 100.0f) / i17);
        int[] iArr = d4Var.f230275m;
        int i19 = d4Var.f230279o;
        if (i18 > iArr[i19]) {
            iArr[i19] = i18;
        }
        if (i18 > d4Var.f230284s) {
            d4Var.f230283r = i16;
            d4Var.f230284s = i18;
        }
        d4Var.Y = i18;
    }

    public final void D0(d4 d4Var, u06 u06Var, boolean z16) {
        l0 l0Var;
        FinderItem finderItem = d4Var.f230255c;
        if ((finderItem == null || finderItem.isUrlValid()) ? false : true) {
            return;
        }
        int i16 = d4Var.f230281p;
        l0 l0Var2 = o0.f230513q;
        if (i16 > 0) {
            l0Var = l0Var2;
            l0.b(l0Var2, this.f230518h, d4Var.f230251a, 5, String.valueOf(i16), d4Var.f230263g, null, null, null, 224, null);
        } else {
            l0Var = l0Var2;
        }
        long j16 = d4Var.f230269j - d4Var.f230253b;
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        int integer = this.f230518h.getInteger(5);
        long j17 = d4Var.f230251a;
        String strR = wk5.i0.r(f3Var.Md(j17, integer), ",", ";", false);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[10];
        lVarArr[0] = new oh5.l("feed_stay_time", Long.valueOf(j16));
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(j17));
        lVarArr[2] = new oh5.l("session_buffer", strR);
        lVarArr[3] = new oh5.l("behaviour_session_id", this.f230518h.getString(0));
        lVarArr[4] = new oh5.l("finder_context_id", this.f230518h.getString(1));
        lVarArr[5] = new oh5.l("finder_tab_context_id", this.f230518h.getString(2));
        lVarArr[6] = new oh5.l("extra_info", this.f230518h.getString(11));
        lVarArr[7] = new oh5.l("enter_source_info", this.f230518h.getString(12));
        lVarArr[8] = new oh5.l("comment_scene", Integer.valueOf(this.f230518h.getInteger(5)));
        FinderItem finderItem2 = d4Var.f230255c;
        lVarArr[9] = new oh5.l("finder_username", finderItem2 != null ? finderItem2.getUserName() : null);
        ((kq1.a) vVar).hc("finder_feed_stay", null, ph5.c1.j(lVarArr), 24617);
        l0.b(l0Var, this.f230518h, d4Var.f230251a, 2, String.valueOf(j16), 0L, d4Var.Z, null, null, 208, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoReporter", "LV-Data-Trace report 18054 video stay time isFeedChange=" + z16 + ", duration:" + j16, null);
        int i17 = d4Var.f230284s;
        if (i17 > 0) {
            l0.b(l0Var, this.f230518h, d4Var.f230251a, 11, String.valueOf(i17), d4Var.f230263g, null, null, null, 224, null);
        }
        al2 al2Var = this.f230518h;
        long j18 = d4Var.f230251a;
        gh ghVar = (gh) u06Var.getCustom(1);
        l0.b(l0Var, al2Var, j18, 3, String.valueOf(ghVar != null ? Long.valueOf(ghVar.getLong(0)) : ""), d4Var.f230263g, null, null, null, 224, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DownloadInfo.NETTYPE, d4Var.U);
        jSONObject.put("isPause", d4Var.N);
        jSONObject.put("isSeek", d4Var.O);
        jSONObject.put("playProgressInfo", d4Var.P);
        jSONObject.put("maxPlayPercent", d4Var.f230284s);
        jSONObject.put("maxPlayLength", d4Var.f230283r);
        jSONObject.put("videoDuration", d4Var.V);
        jSONObject.put("playTime", d4Var.K);
        jSONObject.put("realPlayTime", d4Var.I);
        jSONObject.put("voiceInfo", d4Var.T);
        jSONObject.put("playFormat", d4Var.W);
        jSONObject.put("firstPlay", d4Var.f230256c0);
        jSONObject.put("playWaitingCount", d4Var.f230258d0);
        jSONObject.put("firstFrameTime", d4Var.f230260e0);
        jSONObject.put("firstLoadTime", d4Var.f230262f0);
        jSONObject.put("hitPreload", d4Var.f230264g0);
        jSONObject.put("hitPreloadPercent", d4Var.f230266h0);
        jSONObject.put("playFileFormat", d4Var.f230268i0);
        jSONObject.put("downloadSpeed", d4Var.f230270j0);
        jSONObject.put("videoBitrate", d4Var.f230272k0);
        al2 al2Var2 = this.f230518h;
        long j19 = d4Var.f230251a;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        l0.b(l0Var, al2Var2, j19, 17, wk5.i0.r(string, ",", ";", false), d4Var.f230263g, null, null, null, 224, null);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr2 = new oh5.l[19];
        lVarArr2[0] = new oh5.l("is_Pause", Integer.valueOf(d4Var.N));
        lVarArr2[1] = new oh5.l("is_Seek", Integer.valueOf(d4Var.O));
        lVarArr2[2] = new oh5.l("play_progress_info", d4Var.P);
        lVarArr2[3] = new oh5.l("max_play_percent", Integer.valueOf(d4Var.f230284s));
        lVarArr2[4] = new oh5.l("max_play_length", Integer.valueOf(d4Var.f230283r));
        lVarArr2[5] = new oh5.l("video_duration", Integer.valueOf(d4Var.V));
        lVarArr2[6] = new oh5.l("play_time", Long.valueOf(d4Var.K));
        lVarArr2[7] = new oh5.l("real_play_time", Long.valueOf(d4Var.I));
        lVarArr2[8] = new oh5.l("voice_info", d4Var.T);
        lVarArr2[9] = new oh5.l("play_format", d4Var.W);
        lVarArr2[10] = new oh5.l("feed_id", ah0.v.t(j17));
        lVarArr2[11] = new oh5.l("session_buffer", strR);
        lVarArr2[12] = new oh5.l("behaviour_session_id", this.f230518h.getString(0));
        lVarArr2[13] = new oh5.l("finder_context_id", this.f230518h.getString(1));
        lVarArr2[14] = new oh5.l("finder_tab_context_id", this.f230518h.getString(2));
        lVarArr2[15] = new oh5.l("extra_info", this.f230518h.getString(11));
        lVarArr2[16] = new oh5.l("enter_source_info", this.f230518h.getString(12));
        lVarArr2[17] = new oh5.l("comment_scene", Integer.valueOf(this.f230518h.getInteger(5)));
        FinderItem finderItem3 = d4Var.f230255c;
        lVarArr2[18] = new oh5.l("finder_username", finderItem3 != null ? finderItem3.getUserName() : null);
        ((kq1.a) vVar2).hc("finder_feed_video_play", null, ph5.c1.j(lVarArr2), 24617);
        l0 l0Var3 = l0Var;
        l0Var3.c(this.f230518h, d4Var, 1);
        l0Var3.f(this.f230518h, d4Var);
        E0();
    }

    public final void E0() {
        d4 d4Var;
        d4 d4Var2 = this.f230680v;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f230681w;
        if (d4Var2 != null) {
            if (d4Var2.O > 0) {
                concurrentLinkedQueue.add(j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 13))));
            }
            if (d4Var2.G > 0) {
                concurrentLinkedQueue.add(j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 14))));
            }
        }
        LinkedList linkedList = new LinkedList();
        if (this.f230680v != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (true) {
                hj0 hj0Var = null;
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoReporter", "reportExtStatsInCenterSwitch action: " + str, null);
                kotlin.jvm.internal.o.d(str);
                if (!x8.K0(str) && (d4Var = this.f230680v) != null) {
                    hj0Var = new hj0();
                    long j16 = d4Var.f230251a;
                    hj0Var.set(0, Long.valueOf(j16));
                    FinderItem finderItem = d4Var.f230255c;
                    if (finderItem != null) {
                        hj0Var.set(1, finderItem.getUserName());
                    }
                    hj0Var.set(2, ((f3) bv4.n0.c(f3.class)).Md(j16, this.f230518h.getInteger(5)));
                    hj0Var.set(3, str);
                    hj0Var.set(4, Integer.valueOf(d4Var.V));
                    hj0Var.set(5, Integer.valueOf(finderItem != null ? finderItem.getMediaType() : 0));
                }
                if (hj0Var != null) {
                    linkedList.add(hj0Var);
                }
            }
            concurrentLinkedQueue.clear();
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.f230682x;
            linkedList.addAll(concurrentLinkedQueue2);
            concurrentLinkedQueue2.clear();
            if (!linkedList.isEmpty()) {
                al2 al2Var = this.f230518h;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "sendExtStatsReport " + linkedList.size(), null);
                rg0.j1.d().g(new g32.u4(al2Var, 18054, linkedList, (String) null));
            }
        }
    }

    public final void F0(String feedActionValue) {
        kotlin.jvm.internal.o.g(feedActionValue, "feedActionValue");
        d4 d4Var = this.f230680v;
        if (d4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoReporter", "sendExtStatsReport ".concat(feedActionValue), null);
            hj0 hj0Var = new hj0();
            long j16 = d4Var.f230251a;
            hj0Var.set(0, Long.valueOf(j16));
            FinderItem finderItem = d4Var.f230255c;
            if (finderItem != null) {
                hj0Var.set(1, finderItem.getUserName());
            }
            hj0Var.set(2, ((f3) bv4.n0.c(f3.class)).Md(j16, this.f230518h.getInteger(5)));
            hj0Var.set(3, feedActionValue);
            hj0Var.set(4, Integer.valueOf(d4Var.V));
            hj0Var.set(5, Integer.valueOf(finderItem != null ? finderItem.getMediaType() : 0));
            a4.D.a(this.f230518h, hj0Var);
        }
    }

    @Override // fk2.o0, h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return super.m0(dispatcher, event) || (event instanceof g42.a) || (event instanceof h42.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0777  */
    @Override // fk2.o0, h42.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(h42.a r44) {
        /*
            Method dump skipped, instructions count: 2720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.x0.n0(h42.a):void");
    }

    @Override // fk2.o0, h42.d
    public void o0() {
        if (this.f230680v == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoReporter", "onRelease lastCenterFeed is null!", null);
        }
        ah0.v.N("FinderReporterThread", new v0(this));
        super.o0();
    }

    @Override // fk2.o0
    public void x0() {
        this.f230523p = false;
        if (this.f230680v == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoReporter", "onInvisible lastCenterFeed is null!", null);
        }
        ah0.v.N("FinderReporterThread", new v0(this));
    }
}
