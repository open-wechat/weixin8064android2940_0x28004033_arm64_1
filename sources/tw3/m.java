package tw3;

import ah0.v;
import android.database.Cursor;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.r4;
import com.tencent.mm.plugin.finder.storage.tc0;
import com.tencent.mm.plugin.finder.storage.uc0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import oh5.n;
import pp2.ea;
import pp2.fa;
import wk5.i0;
import wk5.t;

/* loaded from: classes8.dex */
public final class m {

    /* renamed from: e */
    public static HandlerThread f367557e;

    /* renamed from: f */
    public static q3 f367558f;

    /* renamed from: a */
    public static final m f367553a = new m();

    /* renamed from: b */
    public static final u2 f367554b = new u2(100);

    /* renamed from: c */
    public static final Object f367555c = new Object();

    /* renamed from: d */
    public static final HashMap f367556d = new HashMap();

    /* renamed from: g */
    public static final Object f367559g = new Object();

    /* renamed from: h */
    public static t f367560h = new t("");

    /* renamed from: i */
    public static final o0 f367561i = h.f367548d;

    public static final /* synthetic */ HashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$getKeywordsHashMap$p", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        HashMap map = f367556d;
        SnsMethodCalculate.markEndTimeMs("access$getKeywordsHashMap$p", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        return map;
    }

    public static final /* synthetic */ HandlerThread b() {
        SnsMethodCalculate.markStartTimeMs("access$getSpanThread$p", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        HandlerThread handlerThread = f367557e;
        SnsMethodCalculate.markEndTimeMs("access$getSpanThread$p", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        return handlerThread;
    }

    public static final void c() {
        String str;
        String str2 = "loadFinderKeywords";
        SnsMethodCalculate.markStartTimeMs("loadFinderKeywords", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        HashMap map = f367556d;
        map.clear();
        f367554b.c(-1);
        Object obj = "";
        f367560h = new t("");
        fa faVar = (fa) n0.c(fa.class);
        if (faVar != null) {
            ArrayList arrayList = new ArrayList();
            uc0 uc0Var = (uc0) ((n) ((r4) faVar).f118751d).getValue();
            uc0Var.getClass();
            ArrayList arrayList2 = new ArrayList();
            Cursor cursorJ = uc0Var.f120504d.j("select * from FinderSnsKeyWordsJumpConfig", null);
            if (cursorJ != null) {
                while (cursorJ.moveToNext()) {
                    tc0 tc0Var = new tc0();
                    tc0Var.convertFrom(cursorJ);
                    arrayList2.add(tc0Var);
                }
                cursorJ.close();
            }
            m2.j("Finder.FinderSnsKeyWordsStorage", "getAllData size:" + arrayList2.size(), null);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                tc0 tc0Var2 = (tc0) it.next();
                ea eaVar = new ea(tc0Var2.field_localId);
                eaVar.f329432b = tc0Var2.field_startTime;
                eaVar.f329433c = tc0Var2.field_endTime;
                eaVar.f329434d = tc0Var2.field_keyWord;
                eaVar.f329435e = tc0Var2.field_passByInfo;
                arrayList.add(eaVar);
            }
            m2.j("FinderSnsKeyWordsService", "dataList " + arrayList + ", size:" + arrayList.size(), null);
            String str3 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$loadFinderKeywords$1";
            SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$loadFinderKeywords$1");
            if (x8.L0(arrayList)) {
                m2.e("MicroMsg.SnsKeywordMatcher", "loadFinderKeywords callback no data.", null);
                SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$loadFinderKeywords$1");
                str = "loadFinderKeywords";
            } else {
                long j16 = 1000;
                long jCurrentTimeMillis = System.currentTimeMillis() / j16;
                Iterator it5 = arrayList.iterator();
                long j17 = jCurrentTimeMillis;
                long jMin = j17;
                while (it5.hasNext()) {
                    Object obj2 = obj;
                    ea eaVar2 = (ea) it5.next();
                    Iterator it6 = it5;
                    String str4 = str3;
                    long j18 = eaVar2.f329432b;
                    if (jCurrentTimeMillis < j18) {
                        if (jMin < j18) {
                            jMin = j18;
                        }
                    } else if (jCurrentTimeMillis < eaVar2.f329433c) {
                        a().put(eaVar2.f329434d, eaVar2);
                        long j19 = eaVar2.f329433c;
                        if (j17 < j19) {
                            j17 = j19;
                        }
                    }
                    it5 = it6;
                    obj = obj2;
                    str3 = str4;
                }
                Object key = obj;
                String str5 = str3;
                m2.j("MicroMsg.SnsKeywordMatcher", "loadFinderKeywords done. dataList size:" + arrayList.size() + ", keywordsHashMap size:" + a().size() + ", minStartTime:" + jMin + ", minEndTime:" + j17, null);
                if (a() == null || a().size() <= 0) {
                    str = "loadFinderKeywords";
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$buildKeywordsRegex", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    SnsMethodCalculate.markStartTimeMs("buildKeywordsRegex", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    String string = z.f180870u.toString();
                    Iterator it7 = map.entrySet().iterator();
                    boolean z16 = true;
                    while (it7.hasNext()) {
                        Map.Entry entry = (Map.Entry) it7.next();
                        if (z16) {
                            key = entry.getKey();
                            z16 = false;
                        } else {
                            Iterator it8 = it7;
                            StringBuilder sb6 = new StringBuilder();
                            String str6 = str2;
                            sb6.append((String) key);
                            sb6.append('|');
                            key = sb6.toString() + ((String) entry.getKey());
                            it7 = it8;
                            str2 = str6;
                        }
                    }
                    str = str2;
                    f367560h = new t(String.valueOf(string + "|(" + ((String) key) + ')'));
                    StringBuilder sb7 = new StringBuilder("finished build keywords keywordRegexs:");
                    sb7.append(f367560h);
                    m2.j("MicroMsg.SnsKeywordMatcher", sb7.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("buildKeywordsRegex", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    SnsMethodCalculate.markEndTimeMs("access$buildKeywordsRegex", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                }
                if (jMin <= jCurrentTimeMillis) {
                    jMin = j17;
                } else if (j17 > jCurrentTimeMillis) {
                    jMin = Math.min(jMin, j17);
                }
                if (jMin > jCurrentTimeMillis) {
                    g gVar = g.f367547d;
                    SnsMethodCalculate.markStartTimeMs("access$queue", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    f367553a.e((jMin - jCurrentTimeMillis) * j16, gVar);
                    SnsMethodCalculate.markEndTimeMs("access$queue", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                }
                SnsMethodCalculate.markEndTimeMs("onDone", str5);
            }
            str2 = str;
        }
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
    }

    public static final void d(String str) {
        t tVar;
        SnsMethodCalculate.markStartTimeMs("putMatchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        if (!x8.K0(str) && (tVar = f367560h) != null) {
            String strPattern = tVar.f393312d.pattern();
            o.f(strPattern, "pattern(...)");
            if (!x8.K0(strPattern)) {
                if (f367554b.get(str) == null) {
                    m mVar = f367553a;
                    i iVar = new i(str);
                    SnsMethodCalculate.markStartTimeMs("queue$default", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    mVar.e(0L, iVar);
                    SnsMethodCalculate.markEndTimeMs("queue$default", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                }
                SnsMethodCalculate.markEndTimeMs("putMatchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("putMatchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final CharSequence f(long j16, CharSequence charSequence, int i16, int i17) {
        c cVar;
        CharSequence content = charSequence;
        SnsMethodCalculate.markStartTimeMs("spanContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        o.g(content, "content");
        u2 u2Var = f367554b;
        if (u2Var == null || u2Var.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("spanContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
            return content;
        }
        ?? r66 = 1;
        if (x8.O(qy1.d.g().j("clicfg_sns_keyword", "0", false, true), 0) <= 0) {
            m2.e("MicroMsg.SnsKeywordMatcher", "switch close.", null);
            g();
            SnsMethodCalculate.markEndTimeMs("spanContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
            return content;
        }
        SystemClock.elapsedRealtime();
        synchronized (f367555c) {
            try {
                cVar = (c) u2Var.get(charSequence.toString());
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("spanContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                throw th6;
            }
        }
        if (cVar != null) {
            SnsMethodCalculate.markStartTimeMs("getContentMatchList", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$SnsInfoMatchResult");
            SnsMethodCalculate.markEndTimeMs("getContentMatchList", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$SnsInfoMatchResult");
            ArrayList arrayList = new ArrayList(cVar.f367532b);
            if (!arrayList.isEmpty()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    aVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getKeyword", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getKeyword", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    String str = aVar.f367528c;
                    SnsMethodCalculate.markStartTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    int i18 = aVar.f367526a;
                    SnsMethodCalculate.markStartTimeMs("buildKeywordSpan", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    b bVar = new b(str, i17);
                    f0 f0Var = new f0();
                    String strL0 = x8.l0(a3.f181960a);
                    if (!x8.K0(strL0)) {
                        if (i0.n(strL0, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI", r66)) {
                            f0Var.f292775d = r66;
                        } else if (i0.n(strL0, "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI", r66)) {
                            f0Var.f292775d = 2;
                        }
                    }
                    Iterator it5 = it;
                    l4.xd().post(new d(j16, i16, str, i18, f0Var));
                    f fVar = new f(j16, i16, i18, f0Var);
                    SnsMethodCalculate.markStartTimeMs("setCallBack", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$KeywordClickableSpan");
                    bVar.f367530e = fVar;
                    SnsMethodCalculate.markEndTimeMs("setCallBack", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$KeywordClickableSpan");
                    SnsMethodCalculate.markEndTimeMs("buildKeywordSpan", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    SnsMethodCalculate.markStartTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    int i19 = aVar.f367526a;
                    SnsMethodCalculate.markStartTimeMs("getEndPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getEndPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    spannableStringBuilder.setSpan(bVar, i19, aVar.f367527b + 1, 18);
                    SnsMethodCalculate.markStartTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getStartPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markStartTimeMs("getEndPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getEndPos", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markStartTimeMs("getKeyword", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    SnsMethodCalculate.markEndTimeMs("getKeyword", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
                    it = it5;
                    r66 = 1;
                }
                content = spannableStringBuilder;
            }
        }
        SystemClock.elapsedRealtime();
        CharSequence charSequence2 = content;
        SnsMethodCalculate.markEndTimeMs("spanContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        return charSequence2;
    }

    public static final void g() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        v.J(null, l.f367552d);
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(long r5, final di5.a r7) {
        /*
            r4 = this;
            java.lang.String r0 = "queue"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Object r0 = tw3.m.f367559g
            monitor-enter(r0)
            com.tencent.mm.sdk.platformtools.q3 r1 = tw3.m.f367558f     // Catch: java.lang.Throwable -> L4b
            r2 = 0
            if (r1 == 0) goto L21
            android.os.HandlerThread r1 = tw3.m.f367557e     // Catch: java.lang.Throwable -> L4b
            r3 = 1
            if (r1 == 0) goto L1d
            boolean r1 = r1.isAlive()     // Catch: java.lang.Throwable -> L4b
            if (r1 != r3) goto L1d
            r1 = r3
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 == 0) goto L21
            r2 = r3
        L21:
            monitor-exit(r0)
            if (r2 != 0) goto L36
            java.lang.String r5 = "MicroMsg.SnsKeywordMatcher"
            java.lang.String r6 = "queue thread already release"
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r7)
            java.lang.String r5 = "queue"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            return
        L36:
            com.tencent.mm.sdk.platformtools.q3 r0 = tw3.m.f367558f
            if (r0 == 0) goto L42
            tw3.j r1 = new tw3.j
            r1.<init>(r7)
            r0.postDelayed(r1, r5)
        L42:
            java.lang.String r5 = "queue"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            return
        L4b:
            r5 = move-exception
            monitor-exit(r0)
            java.lang.String r6 = "queue"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.m.e(long, di5.a):void");
    }
}
