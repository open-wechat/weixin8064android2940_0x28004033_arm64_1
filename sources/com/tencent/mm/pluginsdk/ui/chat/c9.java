package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class c9 implements r7 {

    /* renamed from: a */
    public final Context f179929a;

    /* renamed from: b */
    public View f179930b;

    /* renamed from: c */
    public int f179931c;

    /* renamed from: d */
    public int f179932d;

    /* renamed from: e */
    public tw4.d5 f179933e;

    /* renamed from: f */
    public View f179934f;

    /* renamed from: g */
    public i8 f179935g;

    /* renamed from: h */
    public p7 f179936h;

    /* renamed from: k */
    public RecyclerView f179939k;

    /* renamed from: m */
    public z8 f179941m;

    /* renamed from: n */
    public c65.c f179942n;

    /* renamed from: s */
    public q7 f179947s;

    /* renamed from: t */
    public final int f179948t;

    /* renamed from: u */
    public HashMap f179949u;

    /* renamed from: v */
    public final HashMap f179950v;

    /* renamed from: w */
    public String f179951w;

    /* renamed from: x */
    public o7 f179952x;

    /* renamed from: i */
    public String f179937i = "";

    /* renamed from: j */
    public boolean f179938j = true;

    /* renamed from: l */
    public final ArrayList f179940l = new ArrayList();

    /* renamed from: o */
    public final SuggestEmoiconStruct f179943o = new SuggestEmoiconStruct();

    /* renamed from: p */
    public int f179944p = 0;

    /* renamed from: q */
    public long f179945q = 0;

    /* renamed from: r */
    public boolean f179946r = false;

    /* renamed from: y */
    public boolean f179953y = false;

    /* renamed from: z */
    public final com.tencent.mm.sdk.platformtools.q3 f179954z = new r8(this);
    public final w8 A = new s8(this);

    public c9(Context context, View view, View view2, View view3) {
        this.f179948t = 0;
        t8 t8Var = new t8(this);
        u8 u8Var = new u8(this);
        this.f179929a = context;
        this.f179942n = new c65.c();
        this.f179952x = o7.kDefault;
        this.f179950v = new HashMap();
        View viewInflate = View.inflate(context, R.layout.te, null);
        this.f179930b = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.ns2);
        this.f179939k = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        z8 z8Var = new z8(this);
        this.f179941m = z8Var;
        this.f179939k.setAdapter(z8Var);
        this.f179939k.P(t8Var);
        this.f179939k.f(u8Var);
        this.f179931c = is4.a.h(context, R.dimen.dv) + is4.a.h(context, R.dimen.wj);
        this.f179932d = is4.a.h(context, R.dimen.c9);
        View view4 = this.f179930b;
        int i16 = (this.f179932d * 2) + this.f179931c;
        tw4.d5 d5Var = new tw4.d5(view4, i16, i16, true);
        this.f179933e = d5Var;
        d5Var.setBackgroundDrawable(new ColorDrawable(0));
        this.f179933e.setOutsideTouchable(true);
        this.f179933e.setFocusable(false);
        this.f179933e.setAnimationStyle(R.style.np);
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return;
        }
        this.f179948t = 1;
    }

    public void a(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179954z;
            q3Var.removeMessages(20003);
            q3Var.sendEmptyMessage(20001);
            this.f179937i = str;
            c65.c cVar = this.f179942n;
            if (cVar != null) {
                cVar.dead();
                this.f179942n = null;
                return;
            }
            return;
        }
        if (!str.equals(this.f179937i)) {
            d();
            c65.c cVar2 = this.f179942n;
            if (cVar2 != null) {
                cVar2.dead();
                this.f179942n = null;
            }
            this.f179942n = new c65.c();
            String sessionId = String.valueOf(System.currentTimeMillis());
            SuggestEmoiconStruct suggestEmoiconStruct = this.f179943o;
            suggestEmoiconStruct.f58084k = suggestEmoiconStruct.b("SessionId", sessionId, true);
            suggestEmoiconStruct.f58090q = suggestEmoiconStruct.b("ChatId", str2, true);
            this.f179940l.clear();
            this.f179944p = 0;
            eq.d dVar = new eq.d(this.f179942n);
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            eq.i iVar = dVar.f223042g;
            iVar.getClass();
            iVar.f223050b = str2;
            iVar.f223051c = sessionId;
            v8 v8Var = new v8(this, sessionId, str2, str, System.currentTimeMillis());
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1418L, 0, 1L);
            ah0.v.K("EmojiSuggest_searchSuggest", true, new eq.c(dVar, str, v8Var));
        }
        this.f179937i = str;
    }

    public final void b(HashMap map, eq.p pVar, int i16) {
        EmojiInfo emojiInfo = pVar.f223064a;
        String str = emojiInfo.field_groupId;
        map.put("md5", emojiInfo.field_md5);
        map.put("md5_index", Integer.valueOf(i16));
        map.put("md5_type", Integer.valueOf((str == null || str.isEmpty()) ? 2 : 1));
        eq.o oVar = pVar.f223065b;
        map.put("md5_source", Integer.valueOf(oVar.f223060a != 0 ? 0 : 1));
        map.put("emoji_from", Integer.valueOf(oVar.f223061b));
    }

    public final HashMap c() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f179949u.entrySet()) {
            map.put((String) entry.getKey(), entry.getValue());
        }
        return map;
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SuggestEmoticonBubble", "hide: ", null);
        tw4.d5 d5Var = this.f179933e;
        if (d5Var == null) {
            return;
        }
        if (d5Var.isShowing()) {
            this.f179933e.dismiss();
            f();
        }
        this.f179950v.clear();
        this.f179953y = false;
        this.f179954z.removeCallbacksAndMessages(null);
        c65.c cVar = this.f179942n;
        if (cVar != null) {
            cVar.dead();
            this.f179942n = null;
        }
    }

    public final void e(String str, String str2, HashMap map) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc(str, str2, map, 10, false);
    }

    public final void f() {
        HashMap mapC = c();
        StringBuilder sb6 = new StringBuilder();
        HashMap map = this.f179950v;
        Iterator it = map.entrySet().iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList = this.f179940l;
            if (!zHasNext) {
                mapC.put("issue_emo_num", Integer.valueOf(arrayList.size()));
                mapC.put("exp_emo_num", Integer.valueOf(map.size()));
                mapC.put("issue_emo_info", this.f179951w);
                mapC.put("exp_emo_info", sb6.toString().replace(",", ";"));
                e("chat_emo_bubble", "view_unexp", mapC);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            long jLongValue = ((Long) entry.getValue()).longValue();
            eq.p pVar = (eq.p) arrayList.get(iIntValue);
            HashMap map2 = new HashMap();
            b(map2, pVar, iIntValue);
            map2.put("exp_time", Long.valueOf(jLongValue));
            sb6.append(map2);
            i16++;
            if (i16 < map.size()) {
                sb6.append("#");
            }
        }
    }

    public final void g(List list, int i16) {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        StringBuilder sb8 = new StringBuilder();
        if (list != null) {
            for (int i17 = i16; i17 < list.size(); i17++) {
                eq.p pVar = (eq.p) list.get(i17);
                if (i17 != i16) {
                    sb6.append("#");
                    sb7.append("#");
                    sb8.append("#");
                }
                sb6.append(pVar.f223064a.field_md5);
                eq.o oVar = pVar.f223065b;
                sb7.append(oVar.f223060a);
                sb8.append(oVar.f223063d);
            }
        }
        String string = sb6.toString();
        SuggestEmoiconStruct suggestEmoiconStruct = this.f179943o;
        suggestEmoiconStruct.f58081h = suggestEmoiconStruct.b("md5", string, true);
        suggestEmoiconStruct.f58085l = suggestEmoiconStruct.b("IsLocalSearch", sb7.toString(), true);
        suggestEmoiconStruct.f58083j = suggestEmoiconStruct.b("Index", sb8.toString(), true);
        suggestEmoiconStruct.f58078e = suggestEmoiconStruct.b("Word", this.f179937i.replace(",", ""), true);
    }
}
