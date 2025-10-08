package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Random;

/* loaded from: classes10.dex */
public class c9 {

    /* renamed from: t */
    public static oh5.l f186884t;

    /* renamed from: a */
    public Activity f186885a;

    /* renamed from: d */
    public boolean f186888d;

    /* renamed from: e */
    public String f186889e;

    /* renamed from: f */
    public ht1.n f186890f;

    /* renamed from: g */
    public ht1.j f186891g;

    /* renamed from: h */
    public ht1.g f186892h;

    /* renamed from: m */
    public mv0.g f186897m;

    /* renamed from: n */
    public mp.e f186898n;

    /* renamed from: o */
    public mv0.e f186899o;

    /* renamed from: p */
    public p15.a f186900p;

    /* renamed from: q */
    public jt1.b f186901q;

    /* renamed from: r */
    public p15.b f186902r;

    /* renamed from: s */
    public boolean f186903s;

    /* renamed from: b */
    public ChattingAnimFrame f186886b = null;

    /* renamed from: c */
    public q15.h f186887c = null;

    /* renamed from: i */
    public int f186893i = 0;

    /* renamed from: j */
    public boolean f186894j = false;

    /* renamed from: k */
    public long f186895k = 0;

    /* renamed from: l */
    public final q15.a f186896l = new v8(this);

    public c9() {
        p15.a aVar = p15.a.f323702e;
        this.f186900p = p15.a.f323702e;
        this.f186903s = false;
    }

    public static void a(c9 c9Var, jt1.b bVar, mv0.e eVar, Activity context, boolean z16) {
        c9Var.getClass();
        if (eVar == null) {
            return;
        }
        int i16 = eVar.f307211q;
        if (i16 == 3) {
            if (bVar == null) {
                return;
            }
            int i17 = SpringLuckyEggActivity.f92061o;
            kotlin.jvm.internal.o.g(context, "context");
            String keyword = bVar.f284121a;
            kotlin.jvm.internal.o.g(keyword, "keyword");
            Intent intent = new Intent(context, (Class<?>) SpringLuckyEggActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("keyword", keyword);
            bundle.putString("trace_id", bVar.f284122b);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, bVar.f284123c);
            bundle.putString("egg_name", eVar.f307202e);
            bundle.putString("background", eVar.f307209o.f307189n);
            bundle.putBoolean("is_chat_room", z16);
            intent.putExtras(bundle);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/EggMgr", "onLuckyClick", "(Lcom/tencent/mm/plugin/eggspring/model/LuckyBagInfo;Lcom/tencent/mm/modelpackage/EggInfo;Landroid/app/Activity;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/chatting/EggMgr", "onLuckyClick", "(Lcom/tencent/mm/plugin/eggspring/model/LuckyBagInfo;Lcom/tencent/mm/modelpackage/EggInfo;Landroid/app/Activity;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i16 == 2) {
            mv0.d dVar = eVar.f307212r;
            if (dVar == null) {
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(dVar.f307181h)) {
                i40.d0 d0Var = new i40.d0(eVar.f307212r.f307181h);
                d0Var.f266641v = 3000L;
                d0Var.f266634o = R.anim.df;
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new x8(c9Var, d0Var, context));
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(eVar.f307212r.f307179f)) {
                return;
            }
            String str = eVar.f307212r.f307179f;
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str);
            intent2.putExtra("from_shortcut", true);
            intent2.putExtra("disable_minimize", true);
            intent2.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
            intent2.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent2, 3001);
            context.overridePendingTransition(R.anim.df, R.anim.p);
            return;
        }
        if (i16 == 4) {
            if (bVar == null || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f284126f)) {
                return;
            }
            String str2 = bVar.f284126f;
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", str2);
            intent3.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
            intent3.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent3, 3001);
            context.overridePendingTransition(R.anim.df, R.anim.p);
            return;
        }
        if (i16 == 5) {
            String str3 = eVar.f307216v.f307235e;
            ez.e eVar2 = (ez.e) bv4.n0.c(ez.e.class);
            String str4 = c9Var.f186892h.f264773f;
            dz.a aVar = (dz.a) eVar2;
            aVar.getClass();
            j11.w0 w0Var = new j11.w0();
            w0Var.f275950a = str3;
            boolean z17 = 1 == v55.c1.f378898a.i(v55.y.RepairerConfig_Egg_PreviewMiniApp_Int, 0);
            w0Var.f275967k = 1189;
            if (z17) {
                w0Var.f275954c = 2;
            } else {
                w0Var.f275954c = 0;
            }
            h21.e3 e3Var = h21.e3.POPUP;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                w0Var.f275965i = new dz.d(aVar, str4);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggSpringFeatureService", "goMiniApp username:%s", str3);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        }
    }

    public static void b(c9 c9Var, mv0.e eVar, jt1.b bVar) {
        c9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "playLuckyEffect: ", null);
        int i16 = eVar.f307214t;
        ht1.k kVar = ht1.k.f264782a;
        if (i16 == 1) {
            c9Var.f186901q = bVar;
            kVar.a(3, ht1.k.f264789h, "");
            c9Var.g(c9Var.f186902r, true, c9Var.f186900p, false);
            return;
        }
        if (c9Var.f()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EggMgr", "lucky anim is not playing, ignore", null);
            return;
        }
        c9Var.f186901q = bVar;
        c9Var.f186886b.b();
        ChattingAnimFrame chattingAnimFrame = c9Var.f186886b;
        chattingAnimFrame.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "showLuckyBag: ", null);
        if (chattingAnimFrame.f186577u == null || chattingAnimFrame.M == null || chattingAnimFrame.Q) {
            return;
        }
        kVar.a(3, ht1.k.f264789h, "");
        chattingAnimFrame.Q = true;
        chattingAnimFrame.S = bVar;
        chattingAnimFrame.f186563d.addView(chattingAnimFrame.f186577u);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "lucky bag start anim!!!", null);
        chattingAnimFrame.M.start();
        chattingAnimFrame.f186577u.x();
    }

    public static u8 c(String str, mv0.g gVar, mp.e eVar) {
        boolean z16;
        mv0.e eVar2 = null;
        if (gVar == null) {
            return null;
        }
        int iI1 = (int) com.tencent.mm.sdk.platformtools.x8.i1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "curSecond is %d, getEggList.size is %d", Integer.valueOf(iI1), Integer.valueOf(gVar.f307228d.size()));
        String lowerCase = str.toLowerCase();
        eVar.getClass();
        LinkedList linkedList = new LinkedList();
        new com.tencent.mm.smiley.r(eVar.f306096a).a(lowerCase, 0, -1, new mp.d(eVar, lowerCase, linkedList));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            mv0.e eVar3 = ((mp.c) it.next()).f306091a;
            String str2 = eVar3.f307207m;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                z16 = true;
                break;
            }
            for (String str3 : str2.split(",")) {
                if (str3.equals(com.tencent.mm.sdk.platformtools.k2.d())) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
            if (z16) {
                int i16 = eVar3.f307205h;
                if ((i16 > iI1 || iI1 > eVar3.f307206i) && !(i16 == eVar3.f307206i && i16 == 0)) {
                    mv0.d0 d0Var = eVar3.f307209o;
                    if (d0Var != null) {
                        mt1.a aVar = mt1.a.f306553a;
                        String str4 = d0Var.f307182d;
                        if (str4 != null) {
                            LinkedList linkedList2 = mt1.a.f306554b;
                            synchronized (linkedList2) {
                                linkedList2.remove(str4);
                            }
                            aVar.a();
                        }
                    }
                    it.remove();
                } else {
                    mv0.d0 d0Var2 = eVar3.f307209o;
                    if (d0Var2 != null) {
                        mt1.a aVar2 = mt1.a.f306553a;
                        String str5 = d0Var2.f307182d;
                        if (str5 == null ? false : mt1.a.f306554b.contains(str5)) {
                            it.remove();
                        }
                    }
                }
            } else {
                it.remove();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "match count %s", Integer.valueOf(linkedList.size()));
        if (linkedList.isEmpty()) {
            return null;
        }
        String str6 = "";
        HashSet hashSet = new HashSet();
        StringBuilder sb6 = new StringBuilder();
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (listIterator.hasPrevious()) {
            mp.c cVar = (mp.c) listIterator.previous();
            String str7 = cVar.f306092b.f307221d;
            if (!hashSet.contains(str7)) {
                hashSet.add(str7);
                if (eVar2 == null || (e(cVar.f306091a) && !e(eVar2))) {
                    eVar2 = cVar.f306091a;
                    str6 = str7;
                }
                if (sb6.length() > 0) {
                    sb6.append("#");
                }
                sb6.append(str7);
            }
        }
        return new u8(eVar2, str6, sb6);
    }

    public static boolean e(mv0.e eVar) {
        if (eVar == null) {
            return false;
        }
        int i16 = eVar.f307211q;
        return i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5;
    }

    public final void d(mv0.e eVar, String keyword) {
        int i16;
        if (eVar == null || com.tencent.mm.sdk.platformtools.x8.K0(keyword)) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(eVar != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EggMgr", "egg info or keyWord err!!! info != null:[%s].", objArr);
            return;
        }
        ht1.k.f264782a.a(2, ht1.k.f264789h, "");
        if (e(eVar)) {
            int i17 = eVar.f307211q;
            if (i17 == 3) {
                if (this.f186890f == null) {
                    this.f186890f = new ht1.n();
                }
                ht1.n nVar = this.f186890f;
                nVar.f264801e = new y8(this, eVar);
                String str = eVar.f307209o.f307182d;
                kotlin.jvm.internal.o.g(keyword, "keyword");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SpringLuckyEggHelper", "start check egg: appId=" + str + ", keyword=" + keyword, null);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j16 = nVar.f264799c;
                if (j16 > 0 && (i16 = nVar.f264800d) > 0) {
                    long j17 = jElapsedRealtime - j16;
                    if (j17 < i16 * 1000) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SpringLuckyEggHelper", "The check is too frequent, interval=" + nVar.f264800d + ", delta=" + j17, null);
                        return;
                    }
                }
                nVar.f264799c = jElapsedRealtime;
                kotlinx.coroutines.q2 q2Var = nVar.f264798b;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                nVar.f264798b = kotlinx.coroutines.l.d(nVar.f264797a, null, null, new ht1.m(nVar, keyword, str, null), 3, null);
                return;
            }
            if (i17 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "initLuckyBagOrNot: game lucky egg %s", eVar.f307212r.f307177d);
                ChattingAnimFrame chattingAnimFrame = this.f186886b;
                if (chattingAnimFrame != null) {
                    chattingAnimFrame.post(new z8(this, eVar));
                    ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
                    return;
                }
                return;
            }
            if (i17 == 4) {
                if (this.f186891g == null) {
                    this.f186891g = new ht1.j();
                }
                ht1.j jVar = this.f186891g;
                jVar.f264781e = new a9(this, eVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggRedEnvelopeHelper", "checkShowEgg: ", null);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (SystemClock.elapsedRealtime() - jVar.f264779c <= jVar.f264780d) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EggRedEnvelopeHelper", "checkShowEgg: " + jVar.f264779c + ", " + jVar.f264780d + ", " + jElapsedRealtime2, null);
                    return;
                }
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_egg_red_envelope_percent, 100);
                int iD = hi5.e.f262034d.d(100);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggRedEnvelopeHelper", "checkShowEgg: percent " + iSa + ", " + iD, null);
                if (iD >= iSa) {
                    return;
                }
                jVar.f264779c = jElapsedRealtime2;
                kotlinx.coroutines.q2 q2Var2 = jVar.f264778b;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                jVar.f264778b = kotlinx.coroutines.l.d(jVar.f264777a, null, null, new ht1.i(jVar, null), 3, null);
                return;
            }
            if (i17 == 5) {
                if (this.f186892h == null) {
                    this.f186892h = new ht1.g();
                }
                ht1.g gVar = this.f186892h;
                gVar.f264772e = new b9(this, eVar);
                Long l16 = ht1.k.f264786e;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMiniAppHelper", "checkShowEgg: " + l16, null);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                if (SystemClock.elapsedRealtime() - gVar.f264770c <= gVar.f264771d) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EggMiniAppHelper", "checkShowEgg: " + gVar.f264770c + ", " + gVar.f264771d + ", " + jElapsedRealtime3, null);
                    return;
                }
                ((dz.a) ((ez.e) bv4.n0.c(ez.e.class))).getClass();
                int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EmoticonLuckyBagProb", 100);
                int iNextInt = new Random().nextInt(100);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggSpringFeatureService", "enablePlayLuckyEffect config:%d, random:%d", Integer.valueOf(iB), Integer.valueOf(iNextInt));
                if (iNextInt < iB) {
                    gVar.f264770c = jElapsedRealtime3;
                    kotlinx.coroutines.q2 q2Var3 = gVar.f264769b;
                    if (q2Var3 != null) {
                        kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
                    }
                    gVar.f264769b = kotlinx.coroutines.l.d(gVar.f264768a, null, null, new ht1.f(gVar, l16, null), 3, null);
                }
            }
        }
    }

    public final boolean f() {
        mv0.e eVar = this.f186899o;
        if (eVar == null || eVar.f307211q <= 0) {
            return true;
        }
        if (!(this.f186903s || this.f186894j)) {
            ChattingAnimFrame chattingAnimFrame = this.f186886b;
            if (!(chattingAnimFrame.R != null && (chattingAnimFrame.f186565f > 0 || chattingAnimFrame.Q))) {
                return true;
            }
        }
        return false;
    }

    public final void g(p15.b bVar, boolean z16, p15.a aVar, boolean z17) {
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EggMgr", "meta is null", null);
            return;
        }
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EggMgr", "extData is null", null);
            return;
        }
        p15.a aVar2 = z16 ? new p15.a("", 0L, aVar.f323705c) : new p15.a(aVar.f323703a, aVar.f323704b, aVar.f323705c, z17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "playMagicEgg: eggKey:%s, eggId:%s, clickable:%s, isContinue:%s, extInfo:%s", bVar.f323708a, bVar.f323709b, Boolean.valueOf(z16), Boolean.valueOf(z17), aVar.a());
        q15.h hVar = this.f186887c;
        if (hVar != null) {
            hVar.getClass();
            if (!kotlin.jvm.internal.o.b(hVar.f332330r, p15.b.f323707d) && !kotlin.jvm.internal.o.b(hVar.f332330r, bVar)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MEChattingMgr", "[ME]: markMagicEgg trying to override eggMeta", null);
                hVar.N(hVar.f332330r, 2);
            }
            if (!kotlin.jvm.internal.o.b(hVar.f332330r, bVar)) {
                hVar.P();
                hVar.f332330r = bVar;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MEChattingMgr", "[ME]: markMagicEgg: " + bVar + ' ' + z16 + ' ' + aVar2, null);
            ArrayList arrayList = hVar.f332332t;
            if (!arrayList.isEmpty()) {
                arrayList.add(new q15.c(System.currentTimeMillis(), z16, aVar2));
                return;
            }
            if (z16) {
                hVar.R(hVar.f332330r, true, aVar2);
                return;
            }
            if (((Boolean) hVar.f332327o.invoke(Long.valueOf(aVar2.f323704b))).booleanValue()) {
                hVar.R(hVar.f332330r, false, aVar2);
            } else {
                arrayList.add(new q15.c(System.currentTimeMillis(), false, aVar2));
            }
        }
    }

    public void h() {
        ChattingAnimFrame chattingAnimFrame = this.f186886b;
        if (chattingAnimFrame != null) {
            chattingAnimFrame.e();
        }
        ht1.n nVar = this.f186890f;
        if (nVar != null) {
            StringBuilder sb6 = new StringBuilder("dispose: job is running: ");
            kotlinx.coroutines.q2 q2Var = nVar.f264798b;
            sb6.append(q2Var != null ? Boolean.valueOf(((kotlinx.coroutines.a) q2Var).a()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SpringLuckyEggHelper", sb6.toString(), null);
            kotlinx.coroutines.q2 q2Var2 = nVar.f264798b;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            nVar.f264798b = null;
        }
        ht1.j jVar = this.f186891g;
        if (jVar != null) {
            StringBuilder sb7 = new StringBuilder("dispose: ");
            kotlinx.coroutines.q2 q2Var3 = jVar.f264778b;
            sb7.append(q2Var3 != null ? Boolean.valueOf(((kotlinx.coroutines.a) q2Var3).a()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggRedEnvelopeHelper", sb7.toString(), null);
            kotlinx.coroutines.q2 q2Var4 = jVar.f264778b;
            if (q2Var4 != null) {
                kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
            }
            jVar.f264778b = null;
            jVar.f264781e = null;
        }
        this.f186903s = false;
        p15.a aVar = p15.a.f323702e;
        this.f186900p = p15.a.f323702e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "egg has been stop, %s", this.f186886b);
    }
}
