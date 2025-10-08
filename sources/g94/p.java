package g94;

import bv4.n0;
import com.tencent.mm.autogen.events.SearchSysMsgNotifyEvent;
import com.tencent.mm.plugin.topstory.ui.home.k0;
import com.tencent.mm.plugin.topstory.ui.home.l0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import h94.b0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import l44.a0;
import mh4.e3;
import mh4.i2;
import nt0.kc;
import nt0.w1;
import o94.y;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qp4.m1;
import rg0.j1;
import tq4.lf;
import wa0.h0;
import wq4.fa6;
import xa0.c0;
import xa0.g0;

/* loaded from: classes9.dex */
public class p {

    /* renamed from: a */
    public fa6 f236888a;

    /* renamed from: b */
    public fa6 f236889b;

    /* renamed from: c */
    public fa6 f236890c;

    /* renamed from: d */
    public final LinkedList f236891d = new LinkedList();

    /* renamed from: e */
    public c0 f236892e;

    /* JADX WARN: Removed duplicated region for block: B:69:0x0040 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #1 {Exception -> 0x0057, blocks: (B:66:0x0039, B:68:0x003c, B:69:0x0040), top: B:107:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x009e A[Catch: Exception -> 0x00b5, TRY_LEAVE, TryCatch #2 {Exception -> 0x00b5, blocks: (B:76:0x0097, B:78:0x009a, B:79:0x009e), top: B:110:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc A[Catch: Exception -> 0x0113, TRY_LEAVE, TryCatch #3 {Exception -> 0x0113, blocks: (B:86:0x00f5, B:88:0x00f8, B:89:0x00fc), top: B:113:0x00f5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p() {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g94.p.<init>():void");
    }

    public long A() {
        if (x8.K0((String) j1.u().d().m(y2.USERINFO_TOP_STORY_USER_ICON_RED_XML_REC_STRING, ""))) {
            return 0L;
        }
        try {
            return new JSONObject(r0).optInt("ts", 0);
        } catch (JSONException unused) {
            return 0L;
        }
    }

    public int B(fa6 fa6Var, int i16) {
        if (x8.K0(fa6Var.f398926d)) {
            return -5;
        }
        boolean z16 = true;
        if (fa6Var.f398936q == 1) {
            return -1;
        }
        int i17 = fa6Var.f398928f;
        if (i17 > lf.f366626g) {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "msgid %s clientVersion %d invalid ,curVer is %d", fa6Var.f398926d, Integer.valueOf(i17), Integer.valueOf(lf.f366626g));
            return -2;
        }
        long j16 = fa6Var.f398929g;
        if (j16 != 0) {
            if (System.currentTimeMillis() > fa6Var.f398937r + (j16 * 1000)) {
                m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "msgid %s expired", fa6Var.f398926d);
                return -3;
            }
        }
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(o1.a(1) >= fa6Var.f398930h);
        objArr[1] = Integer.valueOf(fa6Var.f398930h);
        objArr[2] = Integer.valueOf(o1.a(1));
        objArr[3] = Long.valueOf(fa6Var.f398934o);
        objArr[4] = Long.valueOf(x());
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "h5 version valid ? %b, red.h5 %d, cur.h5 %s, red.timestamp %d, last rec.timestamp %d", objArr);
        boolean z17 = o1.a(1) >= fa6Var.f398930h;
        if (110 == i16) {
            z17 = z17 && this.f236889b.f398934o > x();
        }
        if (!z17) {
            z16 = false;
        } else if (!((wb3.v) ((f60.v) n0.c(f60.v.class))).da()) {
            ((f60.v) n0.c(f60.v.class)).getClass();
        }
        return !z16 ? -4 : 0;
    }

    public final void C(fa6 fa6Var) {
        fa6Var.f398933n = "";
        fa6Var.f398926d = "";
        fa6Var.f398932m = "";
    }

    public boolean D() {
        long jK = w1.k();
        boolean z16 = (67108864 & jK) == 0;
        boolean zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode();
        boolean zF = cv0.c.f((String) j1.u().d().l(274436, null));
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "isShowRecEntry %s %s %s %s", Long.valueOf(jK), Boolean.valueOf(z16), Boolean.valueOf(zIsTeenMode), Boolean.valueOf(zF));
        return (!z16 || zIsTeenMode || zF) ? false : true;
    }

    public final void E() {
        synchronized (this.f236891d) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = this.f236891d.iterator();
            while (it.hasNext()) {
                sb6.append(q((fa6) it.next()));
                sb6.append(";");
            }
            j1.u().d().x(y2.USERINFO_TOP_STORY_CMT_RED_XML_REC_STRING, sb6.toString());
            j1.u().d().i(true);
        }
    }

    public void F(fa6 fa6Var) throws JSONException {
        boolean z16;
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "setHomeTabRedDot %s", fa6Var.f398926d);
        if (!D()) {
            e3.i(fa6Var, 108, 1, 0, 0L, "");
        }
        try {
            JSONArray jSONArray = i2.d("topstoryTopTabParam").getJSONArray("tabs");
            z16 = false;
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                if (b0.m(jSONArray.getJSONObject(i16).getInt("category"))) {
                    break;
                }
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.TopStory.TopStoryRedDotImpl", "parse topstoryTopTabParam failed: %s", e16.getMessage());
        }
        z16 = true;
        if (z16) {
            e3.i(fa6Var, 109, 1, 0, 0L, "no exist home tab");
        }
        if (g()) {
            return;
        }
        this.f236888a = fa6Var;
        j1.u().d().x(y2.USERINFO_TOP_STORY_HOME_TAB_RED_XML_REC_STRING, q(this.f236888a));
        j1.u().d().i(true);
        e3.i(fa6Var, 101, 3, 0, 0L, "");
        c0 c0Var = this.f236892e;
        if (c0Var != null) {
            ((l0) c0Var).b(this.f236888a, 100);
        }
        new SearchSysMsgNotifyEvent().e();
    }

    public void G(String str, String str2, long j16) throws JSONException {
        c0 c0Var;
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "setUserIconRedDot %s, extInfo %s", str, str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msgId", str);
            jSONObject.put("extInfo", str2);
            jSONObject.put("ts", j16);
        } catch (JSONException e16) {
            m2.n("MicroMsg.TopStory.TopStoryRedDotImpl", e16, "setUserIconRedDot error", new Object[0]);
        }
        j1.u().d().x(y2.USERINFO_TOP_STORY_USER_ICON_RED_XML_REC_STRING, jSONObject.toString());
        j1.u().d().i(true);
        if (x8.K0(str) || (c0Var = this.f236892e) == null) {
            return;
        }
        l0 l0Var = (l0) c0Var;
        l0Var.f165051a.f165004d.runOnUiThread(new k0(l0Var, str, j16));
    }

    public void H() {
        if (s() > 0) {
            fa6 fa6VarR = r();
            if (fa6VarR != null) {
                e3.j(fa6VarR.f398926d, fa6VarR.f398934o, 201, 2, s(), 0L, "", fa6VarR.f398939t);
                return;
            }
            return;
        }
        if (!b() || !d()) {
            if (b()) {
                fa6 fa6Var = this.f236889b;
                e3.j(fa6Var.f398926d, fa6Var.f398934o, 201, 1, 0, 0L, "", 0);
                return;
            } else {
                if (d()) {
                    fa6 fa6Var2 = this.f236888a;
                    e3.j(fa6Var2.f398926d, fa6Var2.f398934o, 201, 1, 0, 0L, "", 0);
                    return;
                }
                return;
            }
        }
        fa6 fa6Var3 = this.f236888a;
        int i16 = fa6Var3.f398941v;
        fa6 fa6Var4 = this.f236889b;
        int i17 = fa6Var4.f398941v;
        if (i16 > i17) {
            e3.j(fa6Var3.f398926d, fa6Var3.f398934o, 201, 1, 0, 0L, "", 0);
            return;
        }
        if (i16 < i17) {
            e3.j(fa6Var4.f398926d, fa6Var4.f398934o, 201, 1, 0, 0L, "", 0);
            return;
        }
        long j16 = fa6Var3.f398937r;
        long j17 = fa6Var4.f398937r;
        if (j16 > j17) {
            e3.j(fa6Var3.f398926d, fa6Var3.f398934o, 201, 1, 0, 0L, "", 0);
        } else if (j16 < j17) {
            e3.j(fa6Var4.f398926d, fa6Var4.f398934o, 201, 1, 0, 0L, "", 0);
        } else {
            e3.j(fa6Var4.f398926d, fa6Var4.f398934o, 201, 1, 0, 0L, "", 0);
        }
    }

    public void I() {
        j1.u().d().x(y2.USERINFO_TOP_STORY_FIND_MORE_CLICK_TIMESTAMP_LONG, Long.valueOf(kc.c()));
    }

    public void J(long j16) {
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "updateHaokanRedDotTimestamp %s", Long.valueOf(j16));
        K(j16, true);
    }

    public void K(long j16, boolean z16) {
        fa6 fa6Var = this.f236889b;
        if (fa6Var == null || x8.K0(fa6Var.f398926d)) {
            return;
        }
        long jC = kc.c() / 1000;
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "rec updateRedDotTimestamp %d, cur %d", Long.valueOf(j16), Long.valueOf(jC));
        if (j16 < x() || j16 <= 0 || jC + 3600 < j16) {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "updateRedDotTimestamp invalid, getRedDotTimestamp:%s", Long.valueOf(x()));
            return;
        }
        fa6 fa6Var2 = this.f236889b;
        if (fa6Var2 != null) {
            long j17 = fa6Var2.f398934o;
            if (j16 < j17) {
                m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "updateRedDotTimestamp invalid, showTime:%s", Long.valueOf(j17));
                return;
            }
        }
        if (z16) {
            e3.i(fa6Var2, 106, 1, 0, j16, "");
        }
        i();
        j1.u().d().x(y2.USERINFO_TOP_STORY_REDDOT_TIMESTAMP_LONG, Long.valueOf(j16));
        j1.u().d().i(true);
    }

    public final void L(fa6 fa6Var) {
        if (x8.K0(fa6Var.f398940u)) {
            return;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "updateInitTab %s", fa6Var.f398940u);
        try {
            if (new JSONObject(fa6Var.f398940u).optBoolean("has_wow_contents", true)) {
                j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1);
            } else {
                j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 0);
            }
        } catch (Exception unused) {
        }
    }

    public boolean a() {
        long jT = j1.u().d().t(y2.USERINFO_TOP_STORY_FIND_MORE_CLICK_TIMESTAMP_LONG, 0L);
        long j16 = this.f236889b.f398937r;
        if (j16 >= jT) {
            return true;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "canShowHaokanFindMoreEntryRedDot already click find more entry receiveTime:%s clickTime:%s", m1.e(j16), m1.e(jT));
        return false;
    }

    public boolean b() {
        int iB = B(this.f236889b, 110);
        if (iB == 0) {
            return D();
        }
        if (iB != -3) {
            return false;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "canShowHaokanRedDot", null);
        e3.i(this.f236889b, 104, 1, 0, 0L, "");
        i();
        return false;
    }

    public boolean c() {
        long jT = j1.u().d().t(y2.USERINFO_TOP_STORY_FIND_MORE_CLICK_TIMESTAMP_LONG, 0L);
        long j16 = this.f236888a.f398937r;
        if (j16 >= jT) {
            return true;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "canShowHomeFindMoreEntryRedDot already click find more entry receiveTime:%s clickTime:%s", m1.e(j16), m1.e(jT));
        return false;
    }

    public boolean d() {
        int iB = B(this.f236888a, 100);
        if (iB == 0) {
            return D();
        }
        if (iB != -3) {
            return false;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clearHomeTabRedDot", null);
        e3.i(this.f236888a, 104, 1, 0, 0L, "");
        h();
        return false;
    }

    public boolean e() {
        long jT = j1.u().d().t(y2.USERINFO_TOP_STORY_FIND_MORE_CLICK_TIMESTAMP_LONG, 0L);
        long j16 = this.f236890c.f398937r;
        if (j16 >= jT) {
            return true;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "canShowVideoFindMoreEntryRedDot already click find more entry receiveTime:%s clickTime:%s", m1.e(j16), m1.e(jT));
        return false;
    }

    public boolean f() {
        int iB = B(this.f236890c, i31.i.CTRL_INDEX);
        if (iB == 0) {
            return D();
        }
        if (iB != -3) {
            return false;
        }
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clearVideoTabRedDot", null);
        e3.i(this.f236890c, 104, 1, 0, 0L, "");
        j();
        return false;
    }

    public final boolean g() {
        boolean z16 = ((h0) ((g0) n0.c(g0.class))).f390059e;
        if (z16) {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "checkIsTopStoryForeground() called isTopStoryForeground", null);
        }
        return z16;
    }

    public void h() {
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clearHomeTabRedDot", null);
        fa6 fa6Var = new fa6();
        this.f236888a = fa6Var;
        C(fa6Var);
        j1.u().d().x(y2.USERINFO_TOP_STORY_HOME_TAB_RED_XML_REC_STRING, "");
        j1.u().d().i(true);
    }

    public final void i() {
        fa6 fa6Var = new fa6();
        this.f236889b = fa6Var;
        C(fa6Var);
        j1.u().d().x(y2.USERINFO_TOP_STORY_RED_XML_REC_STRING, "");
        j1.u().d().i(true);
        c0 c0Var = this.f236892e;
        if (c0Var != null) {
            x();
            l0 l0Var = (l0) c0Var;
            com.tencent.mm.plugin.topstory.ui.home.j jVar = l0Var.f165051a;
            for (y yVar : jVar.f165017q) {
                if (b0.l(yVar.f317461b)) {
                    jVar.f165004d.runOnUiThread(new com.tencent.mm.plugin.topstory.ui.home.h0(l0Var, yVar));
                    return;
                }
            }
        }
    }

    public void j() {
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clearHomeTabRedDot", null);
        fa6 fa6Var = new fa6();
        this.f236890c = fa6Var;
        C(fa6Var);
        j1.u().d().x(y2.USERINFO_TOP_STORY_VIDEO_TAB_RED_XML_REC_STRING, "");
        j1.u().d().i(true);
    }

    public void k(String str, long j16, boolean z16, int i16, boolean z17) {
        if (this.f236891d.size() == 0) {
            return;
        }
        if (i16 <= t()) {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clickCmtRedDot invalid, seq:%s, curSeq:%s", Integer.valueOf(i16), Integer.valueOf(t()));
            return;
        }
        int size = this.f236891d.size();
        String str2 = "";
        synchronized (this.f236891d) {
            while (this.f236891d.size() > 0 && ((fa6) this.f236891d.getFirst()).f398939t <= i16) {
                str2 = ((fa6) this.f236891d.getFirst()).f398926d;
                this.f236891d.removeFirst();
            }
        }
        if (size != this.f236891d.size()) {
            E();
        }
        if (this.f236892e != null) {
            if (this.f236891d.size() > 0) {
                ((l0) this.f236892e).c(this.f236891d.size(), ((fa6) this.f236891d.getFirst()).f398926d, ((fa6) this.f236891d.getLast()).f398926d, ((fa6) this.f236891d.getFirst()).f398939t, ((fa6) this.f236891d.getLast()).f398939t, ((fa6) this.f236891d.getLast()).f398940u, z16);
            } else {
                ((l0) this.f236892e).c(0, "", "", 0, 0, "", z16);
            }
        }
        if (z17) {
            fa6 fa6Var = new fa6();
            fa6Var.f398926d = str2;
            fa6Var.f398934o = j16;
            fa6Var.f398939t = i16;
            e3.i(fa6Var, 106, 2, size, j16, "");
        }
        j1.u().d().x(y2.USERINFO_TOP_STORY_CMTREDDOT_TIMESTAMP_LONG, Long.valueOf(j16));
        j1.u().d().i(true);
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "updateCmtRedDotSeq %s", Integer.valueOf(i16));
        j1.u().d().x(y2.USERINFO_TOP_STORY_CMTREDDOT_SEQ_INT, Integer.valueOf(i16));
        j1.u().d().i(true);
    }

    public void l() {
        boolean zA;
        fa6 fa6Var = this.f236888a;
        c0 c0Var = this.f236892e;
        if (c0Var != null) {
            zA = ((l0) c0Var).a(100);
        } else {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clickHomeTabRedDot redDotListener = null", null);
            zA = true;
        }
        if (zA) {
            e3.i(fa6Var, 106, 3, 0, 0L, "");
        }
        h();
    }

    public void m() {
        boolean zA;
        fa6 fa6Var = this.f236890c;
        c0 c0Var = this.f236892e;
        if (c0Var != null) {
            zA = ((l0) c0Var).a(i31.i.CTRL_INDEX);
        } else {
            m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "clickVideoTabRedDot redDotListener = null", null);
            zA = true;
        }
        if (zA) {
            e3.i(fa6Var, 106, 3, 0, 0L, "");
        }
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:436:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(java.util.Map r20, java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g94.p.n(java.util.Map, java.lang.String):void");
    }

    public final int o(fa6 fa6Var, fa6 fa6Var2, int i16) {
        int i17 = fa6Var.f398941v;
        int i18 = fa6Var2.f398941v;
        if (i17 > i18) {
            return w(fa6Var);
        }
        if (i17 >= i18 && fa6Var.f398937r >= fa6Var2.f398937r) {
            return w(fa6Var);
        }
        return w(fa6Var2);
    }

    public final void p(fa6 fa6Var, String[] strArr) {
        fa6Var.f398926d = strArr[0];
        fa6Var.f398936q = Integer.valueOf(strArr[1]).intValue();
        fa6Var.f398928f = Integer.valueOf(strArr[2]).intValue();
        fa6Var.f398935p = Integer.valueOf(strArr[3]).intValue();
        fa6Var.f398927e = Integer.valueOf(strArr[4]).intValue();
        fa6Var.f398929g = Long.valueOf(strArr[5]).longValue();
        fa6Var.f398930h = Integer.valueOf(strArr[6]).intValue();
        fa6Var.f398937r = Long.valueOf(strArr[7]).longValue();
        fa6Var.f398932m = strArr[8];
        fa6Var.f398931i = Integer.valueOf(strArr[9]).intValue();
        fa6Var.f398938s = Integer.valueOf(strArr[10]).intValue();
        fa6Var.f398934o = Long.valueOf(strArr[11]).longValue();
        fa6Var.f398933n = strArr[12];
        if (strArr.length > 13) {
            fa6Var.f398939t = Integer.valueOf(strArr[13]).intValue();
        } else {
            fa6Var.f398939t = 0;
            if (fa6Var.f398931i == 7) {
                m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "no seq", null);
            }
        }
        if (strArr.length > 14) {
            fa6Var.f398940u = strArr[14];
        } else {
            fa6Var.f398940u = "";
        }
    }

    public String q(fa6 fa6Var) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", fa6Var.f398926d, Integer.valueOf(fa6Var.f398936q), Integer.valueOf(fa6Var.f398928f), Integer.valueOf(fa6Var.f398935p), Integer.valueOf(fa6Var.f398927e), Long.valueOf(fa6Var.f398929g), Integer.valueOf(fa6Var.f398930h), Long.valueOf(fa6Var.f398937r), fa6Var.f398932m, Integer.valueOf(fa6Var.f398931i), Integer.valueOf(fa6Var.f398938s), Long.valueOf(fa6Var.f398934o), fa6Var.f398933n, Integer.valueOf(fa6Var.f398939t), fa6Var.f398940u);
    }

    public fa6 r() {
        synchronized (this.f236891d) {
            if (x8.L0(this.f236891d)) {
                return null;
            }
            return (fa6) this.f236891d.getLast();
        }
    }

    public int s() {
        LinkedList linkedList = this.f236891d;
        m2.j("MicroMsg.TopStory.TopStoryRedDotImpl", "getCmtRedDotCount %s", Integer.valueOf(linkedList.size()));
        if (!((wb3.v) ((f60.v) n0.c(f60.v.class))).sa()) {
            return linkedList.size();
        }
        m2.s("MicroMsg.TopStory.TopStoryRedDotImpl", "getCmtRedDotCount: showNewK1KEntry, don't show old red dot count", null);
        return 0;
    }

    public int t() {
        Object objM = j1.u().d().m(y2.USERINFO_TOP_STORY_CMTREDDOT_SEQ_INT, null);
        if (objM == null) {
            return -1;
        }
        return ((Integer) objM).intValue();
    }

    public int u(int i16) {
        if (s() > 0) {
            return 110;
        }
        boolean zB = b();
        boolean zD = d();
        boolean zF = f();
        if (!zB || !zD || !zF) {
            if (zB && zD) {
                return o(this.f236889b, this.f236888a, i16);
            }
            if (zB && zF) {
                return o(this.f236889b, this.f236890c, i16);
            }
            if (zD && zF) {
                return o(this.f236890c, this.f236888a, i16);
            }
            if (zB) {
                return 110;
            }
            if (zD) {
                return 100;
            }
            return zF ? i31.i.CTRL_INDEX : i16;
        }
        int iMax = Math.max(Math.max(this.f236888a.f398941v, this.f236889b.f398941v), this.f236890c.f398941v);
        long jMax = Math.max(Math.max(this.f236888a.f398937r, this.f236889b.f398937r), this.f236890c.f398937r);
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(this.f236888a.f398941v));
        hashSet.add(Integer.valueOf(this.f236889b.f398941v));
        hashSet.add(Integer.valueOf(this.f236890c.f398941v));
        if (hashSet.size() == 1) {
            if (this.f236888a.f398937r == jMax) {
                return 100;
            }
            if (this.f236889b.f398937r == jMax) {
                return 110;
            }
            if (this.f236890c.f398937r == jMax) {
                return i31.i.CTRL_INDEX;
            }
        }
        if (hashSet.size() == 2) {
            fa6 fa6Var = this.f236888a;
            int i17 = fa6Var.f398941v;
            if (i17 == iMax) {
                fa6 fa6Var2 = this.f236889b;
                if (fa6Var2.f398941v == iMax) {
                    return fa6Var.f398937r > fa6Var2.f398937r ? 100 : 110;
                }
                fa6 fa6Var3 = this.f236890c;
                if (fa6Var3.f398941v != iMax || fa6Var.f398937r > fa6Var3.f398937r) {
                    return 100;
                }
                return i31.i.CTRL_INDEX;
            }
            fa6 fa6Var4 = this.f236889b;
            int i18 = fa6Var4.f398941v;
            if (i18 == iMax) {
                if (i17 == iMax) {
                    return fa6Var4.f398937r >= fa6Var.f398937r ? 110 : 100;
                }
                fa6 fa6Var5 = this.f236890c;
                if (fa6Var5.f398941v != iMax || fa6Var4.f398937r >= fa6Var5.f398937r) {
                    return 110;
                }
                return i31.i.CTRL_INDEX;
            }
            fa6 fa6Var6 = this.f236890c;
            if (fa6Var6.f398941v == iMax) {
                if (i18 == iMax) {
                    if (fa6Var6.f398937r > fa6Var4.f398937r) {
                        return i31.i.CTRL_INDEX;
                    }
                    return 110;
                }
                if (i17 != iMax || fa6Var6.f398937r >= fa6Var.f398937r) {
                    return i31.i.CTRL_INDEX;
                }
                return 100;
            }
        }
        if (hashSet.size() == 3) {
            if (this.f236889b.f398941v == iMax) {
                return 110;
            }
            if (this.f236890c.f398941v == iMax) {
                return i31.i.CTRL_INDEX;
            }
            if (this.f236888a.f398941v == iMax) {
                return 100;
            }
        }
        return i16;
    }

    public fa6 v(int i16) {
        if (i16 == 100) {
            return this.f236888a;
        }
        if (i16 == 110) {
            return this.f236889b;
        }
        if (i16 != 666) {
            return null;
        }
        return this.f236890c;
    }

    public final int w(fa6 fa6Var) {
        if (fa6Var == this.f236888a) {
            return 100;
        }
        if (fa6Var != this.f236889b && fa6Var == this.f236890c) {
            return i31.i.CTRL_INDEX;
        }
        return 110;
    }

    public long x() {
        Object objM = j1.u().d().m(y2.USERINFO_TOP_STORY_REDDOT_TIMESTAMP_LONG, null);
        if (objM == null) {
            return 0L;
        }
        return ((Long) objM).longValue();
    }

    public String y() {
        String str = (String) j1.u().d().m(y2.USERINFO_TOP_STORY_USER_ICON_RED_XML_REC_STRING, "");
        if (x8.K0(str)) {
            return "";
        }
        try {
            return new JSONObject(str).optString("extInfo");
        } catch (JSONException unused) {
            return "";
        }
    }

    public String z() {
        String str = (String) j1.u().d().m(y2.USERINFO_TOP_STORY_USER_ICON_RED_XML_REC_STRING, "");
        if (x8.K0(str)) {
            return "";
        }
        try {
            return new JSONObject(str).optString("msgId", "");
        } catch (JSONException unused) {
            return "";
        }
    }
}
