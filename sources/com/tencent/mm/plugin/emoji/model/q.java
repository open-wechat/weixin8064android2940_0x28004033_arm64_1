package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.j4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import mu1.a1;
import wq4.af0;
import wq4.cf0;
import wq4.fg0;
import wq4.gg0;
import wq4.xe3;
import yy0.j1;

/* loaded from: classes10.dex */
public final class q implements q0 {

    /* renamed from: c */
    public static final p f92199c = new p(null);

    /* renamed from: d */
    public static HashMap f92200d = new HashMap();

    /* renamed from: e */
    public static final HashMap f92201e = new HashMap();

    /* renamed from: f */
    public static Boolean f92202f;

    /* renamed from: a */
    public final List f92203a;

    /* renamed from: b */
    public final HashMap f92204b;

    public q(xe3 xe3Var) {
        ArrayList arrayList = new ArrayList();
        this.f92203a = arrayList;
        this.f92204b = new HashMap();
        if (xe3Var == null) {
            return;
        }
        arrayList.clear();
        p pVar = f92199c;
        pVar.c();
        LinkedList<fg0> EmotionStoreRecList = xe3Var.f414240e;
        kotlin.jvm.internal.o.f(EmotionStoreRecList, "EmotionStoreRecList");
        long j16 = xe3Var.f414241f;
        String strValueOf = j16 > 0 ? String.valueOf(j16) : "";
        for (fg0 fg0Var : EmotionStoreRecList) {
            int i16 = fg0Var.f399039e;
            if (i16 == 1) {
                int i17 = fg0Var.f399038d;
                if (i17 != 1) {
                    a(this, fg0Var.f399040f, this.f92203a, i17, 0, 8, null);
                }
                mu1.a aVar = new mu1.a();
                aVar.f306970a = new ArrayList();
                aVar.f306971b = fg0Var.f399043i;
                aVar.f306972c = fg0Var.f399038d;
                ((ArrayList) this.f92203a).add(aVar);
            } else if (i16 == 2) {
                a(this, fg0Var.f399040f, this.f92203a, fg0Var.f399038d, 0, 8, null);
                LinkedList EmotionList = fg0Var.f399045n;
                kotlin.jvm.internal.o.f(EmotionList, "EmotionList");
                int i18 = 0;
                for (Object obj : EmotionList) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    gg0 gg0Var = (gg0) obj;
                    mu1.m0 m0Var = new mu1.m0();
                    m0Var.f307046b = i18 == 0;
                    pt1.i iVar = new pt1.i(gg0Var);
                    iVar.f330612k = strValueOf;
                    if (ru1.k.c(gg0Var)) {
                        if (ru1.k.a()) {
                            iVar.c(7);
                        } else {
                            iVar.c(3);
                        }
                    }
                    boolean zB = pVar.b();
                    String str = gg0Var.f399871d;
                    iVar.b(zB, str != null ? (j4) this.f92204b.get(str) : null, pVar.a(gg0Var.f399871d));
                    if (((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().f92210b != null && (!((HashMap) r12).isEmpty())) {
                        int iB = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().b(gg0Var.f399871d);
                        if (iB >= 0) {
                            iVar.c(6);
                            iVar.f330606e = iB;
                        }
                        if (iB < 0 && iVar.f330607f == 6) {
                            iVar.c(3);
                        }
                    }
                    m0Var.f307045a = iVar;
                    ((ArrayList) this.f92203a).add(m0Var);
                    i18 = i19;
                }
                mu1.k0 k0Var = new mu1.k0();
                k0Var.f307037b = j1.d(fg0Var.f399041g);
                String strR = is4.a.r(a3.f181960a, R.string.byr);
                kotlin.jvm.internal.o.f(strR, "getString(...)");
                k0Var.f307036a = strR;
                String ListName = fg0Var.f399040f;
                kotlin.jvm.internal.o.f(ListName, "ListName");
                k0Var.f307038c = ListName;
                k0Var.f307039d = fg0Var.f399038d;
                ((ArrayList) this.f92203a).add(k0Var);
            } else if (i16 == 3) {
                LinkedList<cf0> EmojiRecommendList = fg0Var.f399047p;
                kotlin.jvm.internal.o.f(EmojiRecommendList, "EmojiRecommendList");
                for (cf0 cf0Var : EmojiRecommendList) {
                    mu1.y0 y0Var = new mu1.y0();
                    y0Var.f307113d = fg0Var.f399038d;
                    LinkedList<af0> Emojis = cf0Var.f396356f;
                    kotlin.jvm.internal.o.f(Emojis, "Emojis");
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(Emojis, 10));
                    for (af0 af0Var : Emojis) {
                        a1 a1Var = new a1();
                        a1Var.f306973a = af0Var;
                        a1Var.f306974b = fg0Var.f399038d;
                        arrayList2.add(a1Var);
                    }
                    y0Var.f307110a = arrayList2;
                    y0Var.f307111b = cf0Var.f396354d;
                    ((ArrayList) this.f92203a).add(y0Var);
                }
            }
        }
    }

    public static boolean a(q qVar, String str, List list, int i16, int i17, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i17 = -1;
        }
        qVar.getClass();
        kotlin.jvm.internal.o.g(list, "list");
        if (str == null || kotlin.jvm.internal.o.b(str, "")) {
            return false;
        }
        mu1.l0 l0Var = new mu1.l0();
        l0Var.f307041a = str;
        l0Var.f307042b = i16;
        if (i17 == -1) {
            list.add(l0Var);
        } else {
            list.add(i17, l0Var);
        }
        return true;
    }

    public j4 b(String str) {
        HashMap map = this.f92204b;
        j4 j4Var = str == null ? null : (j4) map.get(str);
        if (j4Var == null) {
            j4Var = new j4(str);
            if (str != null) {
                map.put(str, j4Var);
            }
        }
        return j4Var;
    }
}
