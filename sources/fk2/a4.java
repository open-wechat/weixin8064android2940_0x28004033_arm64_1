package fk2;

import android.os.SystemClock;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.xc;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import dz0.w6;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t42.j7;
import wq4.al2;
import wq4.au5;
import wq4.gh;
import wq4.h71;
import wq4.hj0;
import wq4.jp1;
import wq4.kr2;
import wq4.ss0;
import wq4.u06;
import wq4.xj6;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public class a4 extends o0 {
    public static final s3 D = new s3(null);
    public HashMap A;
    public final ConcurrentHashMap B;
    public long C;

    /* renamed from: u */
    public final ConcurrentLinkedQueue f230205u;

    /* renamed from: v */
    public final ConcurrentLinkedQueue f230206v;

    /* renamed from: w */
    public final h f230207w;

    /* renamed from: x */
    public d4 f230208x;

    /* renamed from: y */
    public d4 f230209y;

    /* renamed from: z */
    public HashSet f230210z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230205u = new ConcurrentLinkedQueue();
        this.f230206v = new ConcurrentLinkedQueue();
        h hVar = new h();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        hVar.f230344a = 0;
        this.f230207w = hVar;
        this.f230210z = new HashSet();
        this.A = new HashMap();
        this.B = new ConcurrentHashMap();
    }

    public static void B0(a4 a4Var, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkEmptyToHotTabExpose");
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        a4Var.getClass();
        ((f3) bv4.n0.c(f3.class)).Hb(1, i16, i17, a4Var.f230518h);
    }

    public static /* synthetic */ void L0(a4 a4Var, d4 d4Var, u06 u06Var, boolean z16, int i16, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportCenterRecord");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        a4Var.K0(d4Var, u06Var, z16);
    }

    public static /* synthetic */ void T0(a4 a4Var, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendExtStatsReport");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        a4Var.R0(str, z16);
    }

    @Override // fk2.o0
    public LinkedList A0() {
        LinkedList linkedList;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f230205u;
        int size = concurrentLinkedQueue.size();
        MMFragmentActivity activity = this.f230517g;
        if (size > 0) {
            linkedList = new LinkedList(concurrentLinkedQueue);
            concurrentLinkedQueue.clear();
            k4.f230413a.b(linkedList, this.f230518h, 0);
            if (activity.getIntent().getBooleanExtra("is_report_feed", false) || activity.getIntent().getBooleanExtra("is_report_feed_immediate", false)) {
                j3.f230382a.a(linkedList);
            }
        } else {
            linkedList = new LinkedList();
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        xc xcVar = (xc) d05.z.f207384a.a(activity).e(xc.class);
        if (xcVar != null) {
            xcVar.F3(linkedList);
        }
        return linkedList;
    }

    public final void C0() throws JSONException {
        h42.n nVarM3;
        String str;
        int i16;
        int i17;
        String str2;
        MMFragmentActivity context = this.f230517g;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar != null) {
            if (!jzVar.Y3()) {
                jzVar = null;
            }
            if (jzVar == null || (nVarM3 = jzVar.M3(-1)) == null || nVarM3.f258940d > 1) {
                return;
            }
            ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("TLWxBubble");
            if (raVarI0 != null) {
                int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
                int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
                int iR3 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
                int iR4 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
                String str3 = "2";
                if (((Number) a20.f118939a.Z().p()).intValue() == 1) {
                    int i18 = iR2 > 0 ? 1 : 0;
                    if (iR > 0) {
                        i18 |= 8;
                    }
                    if (iR3 > 0) {
                        i18 |= 2;
                    }
                    if (iR4 > 0) {
                        i18 |= 4;
                    }
                    ((f3) bv4.n0.c(f3.class)).getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    FinderHomeUIC finderHomeUIC = (FinderHomeUIC) d05.z.f207384a.a(context).e(FinderHomeUIC.class);
                    int iC3 = finderHomeUIC != null ? finderHomeUIC.C3() : 0;
                    if (iC3 == 1) {
                        str2 = "7";
                    } else if (iC3 == 2) {
                        str2 = "9";
                    } else if (iC3 != 3) {
                        if (iC3 == 4) {
                            str2 = "8";
                        }
                        i16 = 5;
                        i17 = i18;
                    } else {
                        str2 = "6";
                    }
                    str3 = str2;
                    i16 = 5;
                    i17 = i18;
                } else {
                    i16 = 1;
                    i17 = 1;
                }
                bv4.m mVarC = bv4.n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                f3.ob((f3) mVarC, str3, i16, 1, 2, i17, iR + iR2 + iR3 + iR4, raVarI0.field_tipsId, null, 0L, this.f230518h, 0, 0, 3456, null);
                str = str3;
            } else {
                str = "";
            }
            kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("TLWxBubble");
            if (raVarI0 == null || kr2VarG0 == null) {
                return;
            }
            q2.i(q2.f230565a, str, raVarI0, kr2VarG0, 1, this.f230518h, 0, null, 0, 0, 480, null);
        }
    }

    public final void D0() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : this.A.entrySet()) {
            u06 u06VarO0 = O0((d4) entry.getValue());
            d4 d4Var = this.f230208x;
            boolean z16 = false;
            if (d4Var != null && ((Number) entry.getKey()).longValue() == d4Var.f230251a) {
                z16 = true;
            }
            if (!z16) {
                linkedList.add(u06VarO0);
            }
        }
        d4 d4Var2 = this.f230208x;
        if (d4Var2 != null) {
            linkedList.add(O0(d4Var2));
        }
        j3.f230382a.a(linkedList);
    }

    public final Map E0(Map map) {
        HashMap map2 = new HashMap();
        for (String input : map.keySet()) {
            Pattern patternCompile = Pattern.compile("([A-Z])");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("_$1");
            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
            String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            Object str = map.get(input);
            if (str instanceof Map) {
                str = E0(kotlin.jvm.internal.m0.c(str));
            } else if (str instanceof byte[]) {
                Charset charsetForName = Charset.forName(rv.f32703b);
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                str = new String((byte[]) str, charsetForName);
            }
            kotlin.jvm.internal.o.e(str, "null cannot be cast to non-null type kotlin.Any");
            map2.put(lowerCase, str);
        }
        return map2;
    }

    public final int F0(String str) {
        try {
            return new JSONObject(str).optInt("feedActionType", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderSingleFeedFlowReporter", "getActionTypeFromJson failed, error = " + e16.getMessage(), null);
            return -1;
        }
    }

    public final boolean G0(int i16) {
        return i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3 || i16 == 6 || i16 == 8 || i16 == 9;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H0() {
        /*
            r6 = this;
            fk2.y3 r0 = new fk2.y3
            r0.<init>(r6)
            java.lang.String r1 = "FinderReporterThread"
            ah0.v.N(r1, r0)
            fk2.d4 r0 = r6.f230208x
            if (r0 == 0) goto L1d
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r0.f230255c
            if (r1 == 0) goto L1d
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r1.getFeedObject()
            if (r1 == 0) goto L1d
            int r1 = r1.getAdFlag()
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r2 = 1
            r3 = 0
            if (r1 != r2) goto L36
            com.tencent.mm.plugin.finder.feed.model.g r1 = com.tencent.mm.plugin.finder.feed.model.s.f102443a
            if (r0 == 0) goto L29
            long r4 = r0.f230251a
            goto L2b
        L29:
            r4 = 0
        L2b:
            com.tencent.mm.plugin.finder.feed.model.internal.a r0 = r1.c(r4)
            boolean r1 = r0 instanceof com.tencent.mm.plugin.finder.feed.model.a
            if (r1 == 0) goto L36
            com.tencent.mm.plugin.finder.feed.model.a r0 = (com.tencent.mm.plugin.finder.feed.model.a) r0
            goto L37
        L36:
            r0 = r3
        L37:
            if (r0 == 0) goto L43
            java.lang.String r0 = "Finder.AdMutualCache"
            java.lang.String r1 = "startExpose"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            nt0.kc.c()
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.a4.H0():void");
    }

    public final void I0(int i16) {
        Vector vector;
        MMFragmentActivity activity = this.f230517g;
        if ((activity instanceof FinderHomeUI) || i16 != 5) {
            d4 d4Var = this.f230208x;
            if (d4Var != null && (vector = d4Var.f230252a0) != null) {
                vector.add(Integer.valueOf(i16));
            }
            kotlin.jvm.internal.o.g(activity, "activity");
            j7 j7Var = (j7) d05.z.f207384a.a(activity).e(j7.class);
            if (j7Var != null) {
                j7Var.a4(i16, false);
            }
        }
    }

    public final void J0(d4 d4Var, int i16, boolean z16, long j16) {
        FinderItem finderItem = d4Var.f230255c;
        if (finderItem != null && finderItem.getMediaType() == 2) {
            long j17 = j16 - d4Var.f230271k[d4Var.f230279o];
            StringBuilder sb6 = new StringBuilder("recordSinglePicStat index ");
            sb6.append(i16);
            sb6.append(" duration ");
            sb6.append(j17);
            sb6.append(" isManual ");
            sb6.append(!z16);
            sb6.append(" feedPos ");
            sb6.append(d4Var.f230265h);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", sb6.toString(), null);
            LinkedList linkedList = d4Var.f230254b0;
            au5 au5Var = new au5();
            au5Var.set(0, Integer.valueOf(i16));
            au5Var.set(1, Integer.valueOf((int) j17));
            au5Var.set(2, Boolean.valueOf(!z16));
            linkedList.add(au5Var);
        }
    }

    public final void K0(d4 d4Var, u06 u06Var, boolean z16) throws JSONException {
        l0 l0Var;
        g42.b bVar;
        c4 c4Var;
        FinderObject feedObject;
        zd2 object_extend;
        ss0 ss0Var;
        jp1 liveInfo;
        FinderObject feedObject2;
        g42.b bVar2;
        zc2 zc2Var;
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
        if (finderItem2 == null || (feedObject2 = finderItem2.getFeedObject()) == null) {
            bVar = null;
        } else {
            if (j42.i0.y(feedObject2, true)) {
                zd2 object_extend2 = feedObject2.getObject_extend();
                bVar2 = new g42.b(Boolean.valueOf((object_extend2 == null || (zc2Var = (zc2) object_extend2.getCustom(4)) == null) ? false : zc2Var.getBoolean(9)));
            } else {
                bVar2 = null;
            }
            bVar = bVar2;
        }
        int i17 = d4Var.f230276m0;
        l0.b(l0Var, this.f230518h, d4Var.f230251a, 2, String.valueOf(j16), 0L, d4Var.Z, i17 != 0 ? new g42.c(0, false, false, 0, 0L, i17, 31, null) : null, bVar, 16, null);
        int i18 = d4Var.f230284s;
        if (i18 > 0) {
            l0.b(l0Var, this.f230518h, d4Var.f230251a, 11, String.valueOf(i18), d4Var.f230263g, null, null, null, 224, null);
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
        lVarArr2[18] = new oh5.l("finder_username", finderItem2 != null ? finderItem2.getUserName() : null);
        ((kq1.a) vVar2).hc("finder_feed_video_play", null, ph5.c1.j(lVarArr2), 24617);
        l0 l0Var3 = l0Var;
        l0Var3.c(this.f230518h, d4Var, 1);
        l0Var3.f(this.f230518h, d4Var);
        Map mapE0 = E0(zs4.b.e(u06Var.toJSON(), new u3(this)));
        HashMap map = (HashMap) mapE0;
        map.put("feed_id", ah0.v.t(j17));
        String string2 = this.f230518h.getString(1);
        kotlin.jvm.internal.o.e(string2, "null cannot be cast to non-null type kotlin.String");
        map.put("finder_context_id", string2);
        String string3 = this.f230518h.getString(2);
        kotlin.jvm.internal.o.e(string3, "null cannot be cast to non-null type kotlin.String");
        map.put("finder_tab_context_id", string3);
        String string4 = this.f230518h.getString(11);
        kotlin.jvm.internal.o.e(string4, "null cannot be cast to non-null type kotlin.String");
        map.put("extra_info", string4);
        map.put("comment_scene", Integer.valueOf(this.f230518h.getInteger(5)));
        map.put("media_type", Integer.valueOf(finderItem2 != null ? finderItem2.getMediaType() : 10000));
        map.put("live_id", Long.valueOf((finderItem2 == null || (liveInfo = finderItem2.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0)));
        map.put("collection_id", ah0.v.t((finderItem2 == null || (feedObject = finderItem2.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("finder_feed_item_view", "view_unexp", mapE0, 1, false);
        if (z16) {
            N0();
        }
        if (finderItem2 != null) {
            FinderItem finderItem3 = finderItem2.isImageFeed() ? finderItem2 : null;
            if (finderItem3 != null) {
                c4 c4Var2 = (c4) ph5.n0.i0(d4Var.f230280o0);
                if ((c4Var2 != null && c4Var2.f230231e == 0) && (c4Var = (c4) ph5.n0.i0(d4Var.f230280o0)) != null) {
                    c4Var.f230231e = (int) (SystemClock.elapsedRealtime() - c4Var.f230228b);
                }
                oh5.l[] lVarArr3 = new oh5.l[9];
                lVarArr3[0] = new oh5.l("finder_tab_context_id", this.f230518h.getString(2));
                lVarArr3[1] = new oh5.l("finder_context_id", this.f230518h.getString(1));
                lVarArr3[2] = new oh5.l("comment_scene", Integer.valueOf(this.f230518h.getInteger(5)));
                lVarArr3[3] = new oh5.l("feedid", ah0.v.t(finderItem3.getId()));
                lVarArr3[4] = new oh5.l("session_buffer", strR);
                lVarArr3[5] = new oh5.l("picture_num", Integer.valueOf(finderItem3.getMediaList().size()));
                lVarArr3[6] = new oh5.l("view_picture_cnts", Integer.valueOf(d4Var.f230280o0.size()));
                LinkedList<c4> linkedList = d4Var.f230280o0;
                kotlin.jvm.internal.o.g(linkedList, "<this>");
                JSONArray jSONArray = new JSONArray();
                for (c4 c4Var3 : linkedList) {
                    c4Var3.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("come_way", c4Var3.f230229c);
                    jSONObject2.put("view_idx", c4Var3.f230230d);
                    jSONObject2.put("stay_time_ms", c4Var3.f230231e);
                    jSONObject2.put("is_zoom_in", 0);
                    jSONObject2.put("is_pause", c4Var3.f230232f);
                    jSONObject2.put("is_speed_up", c4Var3.f230233g);
                    jSONArray.put(jSONObject2);
                }
                String string5 = jSONArray.toString();
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                lVarArr3[7] = new oh5.l("view_infos", string5);
                lVarArr3[8] = new oh5.l("all_stay_time_ms", Long.valueOf(j16));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("finder_photo_feed_item", "view_unexp", ph5.c1.j(lVarArr3), 1, false);
            }
        }
        if (finderItem2 != null) {
            finderItem2.isImageFeed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.u06 M0(fk2.d4 r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.a4.M0(fk2.d4, boolean):wq4.u06");
    }

    public final void N0() {
        d4 d4Var;
        d4 d4Var2 = this.f230208x;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f230206v;
        if (d4Var2 != null) {
            if (d4Var2.O > 0) {
                String strA = j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 13)));
                concurrentLinkedQueue.add(strA);
                I0(F0(strA));
            }
            if (d4Var2.G > 0) {
                String strA2 = j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 14)));
                concurrentLinkedQueue.add(strA2);
                I0(F0(strA2));
            }
        }
        m0 m0Var = this.f230520m;
        m0Var.getClass();
        if (m0Var.f230470a) {
            String strA3 = j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 12)));
            concurrentLinkedQueue.add(strA3);
            I0(F0(strA3));
        }
        m0Var.f230470a = false;
        LinkedList linkedList = new LinkedList();
        if (this.f230208x != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (true) {
                hj0 hj0Var = null;
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "reportExtStatsInCenterSwitch action: " + str, null);
                kotlin.jvm.internal.o.d(str);
                if (!x8.K0(str) && (d4Var = this.f230208x) != null) {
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
            if (!linkedList.isEmpty()) {
                al2 al2Var = this.f230518h;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "sendExtStatsReport " + linkedList.size(), null);
                rg0.j1.d().g(new g32.u4(al2Var, 18054, linkedList, (String) null));
            }
        }
    }

    public final u06 O0(d4 d4Var) {
        u06 u06Var = new u06();
        u06Var.set(0, Long.valueOf(d4Var.f230251a));
        xj6 xj6Var = new xj6();
        xj6Var.set(6, Long.valueOf(d4Var.f230253b));
        u06Var.set(2, xj6Var);
        return u06Var;
    }

    public final void P0(String str, g42.a aVar) {
        d4 d4Var;
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(aVar.f236005e));
        FinderItem finderItem = aVar.f236006f;
        if (finderItem != null) {
            hj0Var.set(1, finderItem.getUserName());
        }
        hj0Var.set(2, ((f3) bv4.n0.c(f3.class)).Md(aVar.f236005e, this.f230518h.getInteger(5)));
        hj0Var.set(3, str);
        if (this.A.containsKey(Long.valueOf(hj0Var.getLong(0))) && (d4Var = (d4) this.A.get(Long.valueOf(hj0Var.getLong(0)))) != null) {
            hj0Var.set(4, Integer.valueOf(d4Var.V));
            FinderItem finderItem2 = d4Var.f230255c;
            hj0Var.set(5, Integer.valueOf(finderItem2 != null ? finderItem2.getMediaType() : 0));
        }
        D.a(this.f230518h, hj0Var);
    }

    public final void Q0(d4 d4Var, String feedActionValue, boolean z16) {
        FinderObject feedObject;
        kotlin.jvm.internal.o.g(feedActionValue, "feedActionValue");
        if (d4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "sendExtStatsReport ".concat(feedActionValue), null);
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
            if (z16) {
                hj0Var.getList(9).clear();
                long id6 = finderItem != null ? finderItem.getId() : 0L;
                if (finderItem != null && (feedObject = finderItem.getFeedObject()) != null) {
                    feedObject.getAdFlag();
                }
                Iterable iterable = (Set) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).I3(id6, this.f230518h.getInteger(5)).getValue();
                if (iterable == null) {
                    iterable = ph5.r0.f327433d;
                }
                HashSet hashSet = new HashSet();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    Iterator it5 = ((y42.t) it.next()).f429708d.iterator();
                    while (it5.hasNext()) {
                        hashSet.add((FinderJumpInfo) it5.next());
                    }
                }
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    FinderJumpInfo finderJumpInfo = (FinderJumpInfo) it6.next();
                    LinkedList list = hj0Var.getList(9);
                    h71 h71Var = new h71();
                    h71Var.set(0, finderJumpInfo);
                    h71Var.set(1, 1);
                    MMFragmentActivity activity = this.f230517g;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((j7) d05.z.f207384a.a(activity).a(j7.class)).I3(new v3(h71Var));
                    list.add(h71Var);
                }
            }
            D.a(this.f230518h, hj0Var);
            I0(F0(feedActionValue));
        }
    }

    public final void R0(String feedActionValue, boolean z16) {
        kotlin.jvm.internal.o.g(feedActionValue, "feedActionValue");
        Q0(this.f230208x, feedActionValue, z16);
    }

    @Override // fk2.o0, h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return super.m0(dispatcher, event) || (event instanceof m5) || (event instanceof h42.v) || (event instanceof g42.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1017:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:1197:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:1199:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:1211:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:1213:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:1214:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:1224:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:1258:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:1261:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:1262:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:1268:0x0b5c  */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x0b83  */
    /* JADX WARN: Removed duplicated region for block: B:1284:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:1286:0x0bd7  */
    /* JADX WARN: Removed duplicated region for block: B:1297:0x0c0f  */
    /* JADX WARN: Removed duplicated region for block: B:1299:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:1300:0x0c1e  */
    /* JADX WARN: Removed duplicated region for block: B:1308:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:1310:0x0c64  */
    /* JADX WARN: Removed duplicated region for block: B:1313:0x0c86  */
    /* JADX WARN: Removed duplicated region for block: B:1345:0x0d2e  */
    /* JADX WARN: Removed duplicated region for block: B:1347:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:1348:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:1356:0x0d80  */
    /* JADX WARN: Removed duplicated region for block: B:1358:0x0d83  */
    /* JADX WARN: Removed duplicated region for block: B:1369:0x0dbb  */
    /* JADX WARN: Removed duplicated region for block: B:1371:0x0dbe  */
    /* JADX WARN: Removed duplicated region for block: B:1372:0x0dc9  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x0e15  */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:1386:0x0e24  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0e67  */
    /* JADX WARN: Removed duplicated region for block: B:1396:0x0e6a  */
    /* JADX WARN: Removed duplicated region for block: B:1406:0x0ea0  */
    /* JADX WARN: Removed duplicated region for block: B:1408:0x0ea3  */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x0eae  */
    /* JADX WARN: Removed duplicated region for block: B:1420:0x0efb  */
    /* JADX WARN: Removed duplicated region for block: B:1422:0x0efe  */
    /* JADX WARN: Removed duplicated region for block: B:1423:0x0f09  */
    /* JADX WARN: Removed duplicated region for block: B:1426:0x0f3e  */
    /* JADX WARN: Removed duplicated region for block: B:1444:0x0f84  */
    /* JADX WARN: Removed duplicated region for block: B:1446:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:1447:0x0f92  */
    /* JADX WARN: Removed duplicated region for block: B:1458:0x0fdf  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x0fe2  */
    /* JADX WARN: Removed duplicated region for block: B:1461:0x0fed  */
    /* JADX WARN: Removed duplicated region for block: B:1471:0x1038  */
    /* JADX WARN: Removed duplicated region for block: B:1473:0x103b  */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x1046  */
    /* JADX WARN: Removed duplicated region for block: B:1516:0x1131  */
    /* JADX WARN: Removed duplicated region for block: B:1519:0x1135  */
    /* JADX WARN: Removed duplicated region for block: B:1557:0x11f4  */
    /* JADX WARN: Removed duplicated region for block: B:1607:0x12d8  */
    /* JADX WARN: Removed duplicated region for block: B:1762:? A[RETURN, SYNTHETIC] */
    @Override // fk2.o0, h42.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(h42.a r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 5311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.a4.n0(h42.a):void");
    }

    @Override // fk2.o0, h42.d
    public void o0() {
        H0();
        super.o0();
    }

    @Override // fk2.o0
    public void r0(i8 i8Var, com.tencent.mm.storage.p3 p3Var, boolean z16, s53.d0 d0Var) {
        this.f230520m.f230470a = true;
    }

    @Override // fk2.o0
    public void x0() {
        this.f230523p = false;
        H0();
    }

    @Override // fk2.o0
    public void z0() {
        LinkedList linkedList;
        this.f230523p = true;
        MMFragmentActivity context = this.f230517g;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar == null || (linkedList = jzVar.f126847v1) == null) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) ((WeakReference) it.next()).get();
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.w0();
            }
        }
    }
}
