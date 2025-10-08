package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.hv5;
import wq4.jv5;
import wq4.kv5;
import wq4.mv5;
import wq4.tv5;
import wq4.uv5;

/* loaded from: classes4.dex */
public final class u1 {

    /* renamed from: c, reason: collision with root package name */
    public static final int f161411c;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f161413e;

    /* renamed from: f, reason: collision with root package name */
    public static long f161414f;

    /* renamed from: h, reason: collision with root package name */
    public static int f161416h;

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f161417i;

    /* renamed from: a, reason: collision with root package name */
    public static final u1 f161409a = new u1();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.u2 f161410b = new com.tencent.mm.sdk.platformtools.u2(300);

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f161412d = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public static final kotlinx.coroutines.x0 f161418j = kotlinx.coroutines.y0.b();

    /* renamed from: g, reason: collision with root package name */
    public static final float f161415g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_sns_emoticon_comment_detail_cgi_interval, 0.5f);

    static {
        f161411c = 1000;
        f161417i = true;
        f161417i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_emoticon_emoji_info_update_by_cgi, 1) == 1;
        f161411c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_emoticon_file_cache_limit_count, 1000);
    }

    public static final /* synthetic */ com.tencent.mm.sdk.platformtools.u2 a() {
        SnsMethodCalculate.markStartTimeMs("access$getMemoryCache$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        com.tencent.mm.sdk.platformtools.u2 u2Var = f161410b;
        SnsMethodCalculate.markEndTimeMs("access$getMemoryCache$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        return u2Var;
    }

    public final void b(long j16, mv5 mv5Var) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("addBatchEmoticon", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markStartTimeMs("checkBatchCommentIdIsRepeat", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        ArrayList arrayList = f161412d;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                SnsMethodCalculate.markEndTimeMs("checkBatchCommentIdIsRepeat", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                z16 = false;
                break;
            }
            hv5 hv5Var = (hv5) it.next();
            if (hv5Var.f401099e == mv5Var.f405210m && hv5Var.f401100f == mv5Var.f405215r) {
                SnsMethodCalculate.markEndTimeMs("checkBatchCommentIdIsRepeat", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                z16 = true;
                break;
            }
        }
        if (!z16) {
            hv5 hv5Var2 = new hv5();
            hv5Var2.f401098d = j16;
            hv5Var2.f401099e = mv5Var.f405210m;
            hv5Var2.f401100f = mv5Var.f405215r;
            hv5Var2.f401101g = 0;
            arrayList.add(hv5Var2);
            d();
        }
        SnsMethodCalculate.markEndTimeMs("addBatchEmoticon", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("addReqPageCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        f161416h++;
        SnsMethodCalculate.markEndTimeMs("addReqPageCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        if (f161413e) {
            SnsMethodCalculate.markEndTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return;
        }
        ArrayList arrayList = f161412d;
        if (arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return;
        }
        if (f161416h <= 0) {
            SnsMethodCalculate.markEndTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return;
        }
        if (System.currentTimeMillis() - f161414f < f161415g * 1000) {
            SnsMethodCalculate.markEndTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return;
        }
        f161414f = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "batchCommentContentFromServer >> lastReqTimeStamp: " + f161414f, null);
        f161413e = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 9774;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnscommentdetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        jv5 jv5Var = new jv5();
        SnsMethodCalculate.markStartTimeMs("getReqList", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        if (20 <= size) {
            size = 20;
        }
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            arrayList2.add((hv5) next);
            if (arrayList2.size() == size) {
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getReqList", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        jv5Var.f402708e.addAll(arrayList2);
        jv5Var.f402707d = arrayList2.size();
        lVar.f66574a = jv5Var;
        lVar.f66575b = new kv5();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new o1(jv5Var), false);
        SnsMethodCalculate.markEndTimeMs("batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }

    public final String e(String str) {
        SnsMethodCalculate.markStartTimeMs("cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        String strB = q7.b("timeline_emoticon_cache");
        if (!w6.k(strB)) {
            w6.v(strB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "create dir:" + strB, null);
        }
        String str2 = strB + '/' + str;
        SnsMethodCalculate.markEndTimeMs("cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        return str2;
    }

    public final tv5 f(long j16, mv5 commentInfo) {
        SnsMethodCalculate.markStartTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        kotlin.jvm.internal.o.g(commentInfo, "commentInfo");
        if (!n2.f161365d.m(commentInfo)) {
            SnsMethodCalculate.markEndTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return null;
        }
        tv5 tv5Var = (tv5) commentInfo.f405218u.getFirst();
        String str = tv5Var.f411099d;
        com.tencent.mm.sdk.platformtools.u2 u2Var = f161410b;
        if (u2Var.k(str)) {
            uv5 uv5Var = (uv5) u2Var.get(str);
            kotlin.jvm.internal.o.d(uv5Var);
            if (!g(uv5Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "getEmojiInfo >> memoryCache is invalid to addBatch " + str, null);
                b(j16, commentInfo);
            }
            tv5 tv5Var2 = uv5Var.f412012e;
            SnsMethodCalculate.markEndTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return tv5Var2;
        }
        kotlin.jvm.internal.o.d(str);
        String strE = e(str);
        if (w6.k(strE)) {
            uv5 uv5Var2 = new uv5();
            i(strE, uv5Var2);
            if (g(uv5Var2)) {
                u2Var.put(str, uv5Var2);
                tv5 tv5Var3 = uv5Var2.f412012e;
                SnsMethodCalculate.markEndTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                return tv5Var3;
            }
            if (uv5Var2.f412012e != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "getEmojiInfo >> file has exist but is invalid to addBatch ".concat(str), null);
                u2Var.put(str, uv5Var2);
                b(j16, commentInfo);
                tv5 tv5Var4 = uv5Var2.f412012e;
                SnsMethodCalculate.markEndTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                return tv5Var4;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "getEmojiInfo >> no cache to addBatch ".concat(str), null);
        b(j16, commentInfo);
        SnsMethodCalculate.markEndTimeMs("getEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        return tv5Var;
    }

    public final boolean g(uv5 uv5Var) {
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        kotlin.jvm.internal.o.g(uv5Var, "<this>");
        tv5 tv5Var = uv5Var.f412012e;
        if (tv5Var == null || tv5Var.f411105m != 0) {
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return false;
        }
        if (System.currentTimeMillis() / 1000 > uv5Var.f412013f + uv5Var.f412012e.f411106n) {
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        return true;
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("removeReqPageCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        f161416h--;
        SnsMethodCalculate.markEndTimeMs("removeReqPageCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }

    public final void i(String str, uv5 uv5Var) {
        SnsMethodCalculate.markStartTimeMs("safeParseCacheFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        try {
            uv5Var.parseFrom(w6.O(str, 0, (int) w6.l(str)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentEmojiInfoCache", "safeParseCacheFile error >> " + str + " message: " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("safeParseCacheFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }

    public final void j(long j16, mv5 commentInfo) {
        SnsMethodCalculate.markStartTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        kotlin.jvm.internal.o.g(commentInfo, "commentInfo");
        if (f161417i && n2.f161365d.m(commentInfo)) {
            kotlinx.coroutines.l.d(f161418j, null, null, new t1(commentInfo, j16, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
    }
}
