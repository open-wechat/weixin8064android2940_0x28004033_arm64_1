package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class v8 implements eq.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f180281a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f180282b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f180283c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f180284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f180285e;

    public v8(c9 c9Var, String str, String str2, String str3, long j16) {
        this.f180285e = c9Var;
        this.f180281a = str;
        this.f180282b = str2;
        this.f180283c = str3;
        this.f180284d = j16;
    }

    @Override // eq.n
    public void a(List list, eq.q qVar) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c9 c9Var = this.f180285e;
        c9Var.f179945q = jCurrentTimeMillis;
        c9Var.f179940l.clear();
        c9Var.f179940l.addAll(list);
        c9Var.f179943o.f58082i = c9Var.f179940l.size();
        SuggestEmoiconStruct suggestEmoiconStruct = c9Var.f179943o;
        suggestEmoiconStruct.f58086m = suggestEmoiconStruct.b("WordVersion", String.valueOf(qVar.f223066a), true);
        SuggestEmoiconStruct suggestEmoiconStruct2 = c9Var.f179943o;
        suggestEmoiconStruct2.f58087n = qVar.f223067b;
        suggestEmoiconStruct2.f58088o = qVar.f223068c;
        suggestEmoiconStruct2.f58089p = suggestEmoiconStruct2.b("RecSessionId", qVar.f223069d, true);
        SuggestEmoiconStruct suggestEmoiconStruct3 = c9Var.f179943o;
        kotlin.jvm.internal.o.g(list, "<this>");
        suggestEmoiconStruct3.f58091r = suggestEmoiconStruct3.b("md5Type", ph5.n0.e0(list, "#", null, null, 0, null, ru1.a.f349649d, 30, null), true);
        if (list.isEmpty()) {
            c9Var.f179954z.removeMessages(20003);
            c9Var.f179954z.sendEmptyMessage(20001);
            return;
        }
        c9Var.getClass();
        HashMap map = new HashMap();
        c9Var.f179949u = map;
        map.put("bubble_sessionid", this.f180281a);
        c9Var.f179949u.put("chatid", this.f180282b);
        c9Var.f179949u.put("word", this.f180283c);
        c9Var.f179949u.put("bubble_scene", Integer.valueOf(c9Var.f179952x.f180159d));
        c9Var.f179949u.put("Iscache", 1);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_show_delay, 250);
        long j16 = this.f180284d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SuggestEmoticonBubble", "onResult: delay show %s, %s", Long.valueOf(jCurrentTimeMillis2 - j16), Integer.valueOf(iSa));
        long j17 = iSa;
        if (jCurrentTimeMillis2 - j16 <= j17) {
            c9Var.f179954z.sendEmptyMessageDelayed(20003, j17 - (jCurrentTimeMillis2 - j16));
        } else {
            c9Var.f179954z.sendEmptyMessage(20003);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1418L, 23, 1L);
        }
    }
}
