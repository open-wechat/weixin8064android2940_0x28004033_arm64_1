package dq;

import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.t6;
import com.tencent.mm.feature.emoji.f4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f215374d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f215374d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        t0 i1Var;
        o oVar = this.f215374d;
        oVar.f215378d.f215386b.clear();
        oVar.f215378d.f215387c.clear();
        h hVar = oVar.f215375a;
        if (hVar.f215338b) {
            oVar.f215378d.f215387c.add(new y0(new s(3), -1));
            oVar.f215378d.f215388d = 1;
        }
        if (hVar.f215339c) {
            EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
            emojiGroupInfo.field_productID = "smiley";
            emojiGroupInfo.field_packName = a3.f181960a.getString(R.string.bx5);
            oVar.a(new t(1, emojiGroupInfo));
        }
        if (hVar.f215340d) {
            oVar.a(v0.b());
        }
        if (hVar.f215343g) {
            boolean z16 = hVar.f215344h;
            i0 i0Var = new i0(v0.a());
            LinkedList linkedList = new LinkedList();
            ArrayList<EmojiInfo> arrayListB = bq.t.g().b(true);
            arrayListB.size();
            if (!arrayListB.isEmpty()) {
                linkedList.add(i0Var);
                if (z16) {
                    linkedList.add(new z(1));
                }
                jq.z zVar = jq.k0.f281943q;
                int iA = zVar.a(false).a();
                int iG = zVar.a(false).g();
                int i16 = 0;
                for (EmojiInfo emojiInfo : arrayListB) {
                    if (i16 >= iG) {
                        break;
                    }
                    if (i16 >= iA) {
                        kotlin.jvm.internal.o.d(emojiInfo);
                        linkedList.add(new g(emojiInfo, 3, null, 0, 12, null));
                    } else {
                        kotlin.jvm.internal.o.d(emojiInfo);
                        linkedList.add(new g(emojiInfo, 1, null, 0, 12, null));
                    }
                    i16++;
                }
                if (jq.k0.f281943q.a(false).e()) {
                    linkedList.add(new e0(1));
                }
            } else if (z16) {
                linkedList.add(new b());
            }
            if (!linkedList.isEmpty()) {
                oVar.a(v0.a());
            }
        }
        boolean zFa = ((f4) ((t6) bv4.n0.c(t6.class))).fa();
        hVar.f215348l = false;
        if (hVar.f215345i) {
            if (!zFa) {
                LinkedList linkedList2 = new LinkedList();
                ArrayList<EmojiGroupInfo> arrayListD = bq.t.g().d();
                kotlin.jvm.internal.o.f(arrayListD, "getEmojiGroupInfoList(...)");
                for (EmojiGroupInfo emojiGroupInfo2 : arrayListD) {
                    kotlin.jvm.internal.o.d(emojiGroupInfo2);
                    linkedList2.add(new t(0, emojiGroupInfo2));
                }
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    oVar.a((r) it.next());
                }
            } else if (hVar.f215347k) {
                LinkedList linkedList3 = new LinkedList();
                bq.t tVarG = bq.t.g();
                ReentrantLock reentrantLock = tVarG.f17346i;
                try {
                    reentrantLock.lock();
                    ArrayList arrayListD2 = tVarG.d();
                    if (tVarG.f17345h == null) {
                        ArrayList arrayList = new ArrayList();
                        tVarG.f17345h = arrayList;
                        arrayList.addAll(bq.p.f17329c.a(arrayListD2));
                    }
                    ArrayList arrayList2 = tVarG.f17345h;
                    reentrantLock.unlock();
                    kotlin.jvm.internal.o.d(arrayList2);
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        bq.p pVar = (bq.p) it5.next();
                        EmojiIPSetInfo emojiIPSetInfo = pVar.f17330a;
                        LinkedList linkedList4 = pVar.f17331b;
                        if (linkedList4.size() == 1) {
                            Object obj = linkedList4.get(0);
                            kotlin.jvm.internal.o.f(obj, "get(...)");
                            linkedList3.add(new t(0, (EmojiGroupInfo) obj));
                        } else if (emojiIPSetInfo != null) {
                            u uVar = new u(emojiIPSetInfo);
                            uVar.f215400c.addAll(linkedList4);
                            uVar.f215401d = hVar.f215351o;
                            linkedList3.add(uVar);
                            hVar.f215348l = true;
                        }
                    }
                    Iterator it6 = linkedList3.iterator();
                    while (it6.hasNext()) {
                        oVar.a((r) it6.next());
                    }
                } catch (Throwable th6) {
                    reentrantLock.unlock();
                    throw th6;
                }
            } else {
                LinkedList<r> linkedList5 = new LinkedList();
                HashMap map = new HashMap();
                uo4.b bVarFa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa();
                ArrayList<EmojiGroupInfo> arrayListD3 = bq.t.g().d();
                kotlin.jvm.internal.o.f(arrayListD3, "getEmojiGroupInfoList(...)");
                for (EmojiGroupInfo emojiGroupInfo3 : arrayListD3) {
                    String str = emojiGroupInfo3.field_ipKey;
                    EmojiIPSetInfo emojiIPSetInfoK = bVarFa.k(str);
                    if (emojiIPSetInfoK == null) {
                        linkedList5.add(new t(0, emojiGroupInfo3));
                    } else {
                        u uVar2 = (u) map.get(str);
                        if (uVar2 == null) {
                            uVar2 = new u(emojiIPSetInfoK);
                            kotlin.jvm.internal.o.d(str);
                            map.put(str, uVar2);
                        }
                        uVar2.f215400c.add(emojiGroupInfo3);
                        t tVar = new t(0, emojiGroupInfo3);
                        if (hVar.f215346j) {
                            linkedList5.add(new v(tVar, uVar2));
                        } else {
                            linkedList5.add(new t(0, emojiGroupInfo3));
                        }
                    }
                }
                for (r rVar : linkedList5) {
                    if (rVar instanceof v) {
                        v vVar = (v) rVar;
                        if (vVar.f215404c.f215400c.size() == 1) {
                            oVar.a(vVar.f215403b);
                        }
                    }
                    oVar.a(rVar);
                }
            }
        }
        Iterator it7 = oVar.f215378d.f215386b.iterator();
        while (it7.hasNext()) {
            r group = (r) it7.next();
            Iterator it8 = oVar.f215377c.f215385a.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    next = null;
                    break;
                }
                next = it8.next();
                if (((t0) next).b().P().b(group)) {
                    break;
                }
            }
            t0 t0Var = (t0) next;
            if (t0Var != null) {
                t0Var.e();
                if ((t0Var instanceof g1) && (group instanceof t)) {
                    t tVar2 = (t) group;
                    kotlin.jvm.internal.o.g(tVar2, "<set-?>");
                    ((g1) t0Var).f215335d = tVar2;
                }
                oVar.f215378d.f215385a.add(t0Var);
            } else {
                ArrayList arrayList3 = oVar.f215378d.f215385a;
                kotlin.jvm.internal.o.g(group, "group");
                String strC = group.c();
                if (kotlin.jvm.internal.o.b(strC, "smiley")) {
                    i1Var = new c1(hVar);
                } else if (kotlin.jvm.internal.o.b(strC, "custom")) {
                    i1Var = new f(hVar);
                } else if (kotlin.jvm.internal.o.b(strC, "capture")) {
                    i1Var = new d(hVar);
                } else {
                    i1Var = group instanceof u ? new i1((u) group) : group instanceof v ? new h1((v) group) : new g1((t) group);
                }
                arrayList3.add(i1Var);
            }
        }
        oVar.f215379e = androidx.recyclerview.widget.h0.a(new i(oVar), false);
        oVar.f215380f = androidx.recyclerview.widget.h0.a(new j(oVar), false);
        oVar.f215377c = oVar.f215378d;
        oVar.f215378d = new q();
        ah0.v.V(new m(oVar, oVar.f215377c));
        return oh5.f0.f319900a;
    }
}
