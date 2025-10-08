package s62;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import qb2.fd;
import qb2.nc;
import wq4.g21;
import wq4.ku1;
import wq4.xa1;
import x52.nl;
import zd2.t4;

/* loaded from: classes3.dex */
public final class n extends r62.q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f352216a;

    /* renamed from: b, reason: collision with root package name */
    public final String f352217b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f352218c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f352219d;

    public n(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352216a = liveContext;
        this.f352217b = "LiveCommentMsgInterceptor";
        this.f352218c = true;
        this.f352219d = true;
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420604z1).getValue()).p()).intValue() == 0;
        this.f352218c = z16;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) nl.A1).getValue()).p()).intValue() == 0;
        this.f352219d = z17;
        m2.j("LiveCommentMsgInterceptor", "saveMyselfCommentValue:" + z17 + ", sendLocalGiftToMsgValue :" + z16, null);
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        ArrayList<xa1> arrayList;
        ArrayList<ku1> arrayList2;
        int i16;
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        LinkedList list4;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        LinkedList linkedList = new LinkedList();
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (list4 = g21Var.getList(14)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list4) {
                if (ph5.z.D(((r62.l) this.f352216a.a(r62.l.class)).f342840g.f(), ((xa1) obj).getInteger(1))) {
                    arrayList.add(obj);
                }
            }
        }
        if (!(arrayList != null && (arrayList.isEmpty() ^ true))) {
            arrayList = null;
        }
        if (arrayList != null) {
            for (xa1 xa1Var : arrayList) {
                k4 k4Var = k4.f304092a;
                k4Var.M2(this.f352217b, "LiveCommentMsgInterceptor before extraFilter msg_type:" + xa1Var.getInteger(1));
                if (xa1Var.getInteger(1) == 20035) {
                    m2.j(this.f352217b, "[MMFinder_LiveAppMsg_Type_Location] msg = " + ah0.b0.g(xa1Var), null);
                }
                fd fdVarB = ((r62.l) this.f352216a.a(r62.l.class)).f342840g.b(xa1Var);
                if (fdVarB != null) {
                    if (!f(fdVarB)) {
                        fdVarB = null;
                    }
                    if (fdVarB != null) {
                        k4Var.M2(this.f352217b, "LiveCommentMsgInterceptor after extraFilter msg_type:" + fdVarB.getType());
                        if (!((zd2.v0) this.f352216a.a(zd2.v0.class)).M3(fdVarB)) {
                            linkedList.add(fdVarB);
                            ((zd2.v0) this.f352216a.a(zd2.v0.class)).A3(fdVarB);
                        }
                    }
                }
            }
        }
        g21 g21Var2 = respWrapper.f342815a;
        if (g21Var2 != null && (list3 = g21Var2.getList(14)) != null) {
            kotlin.jvm.internal.m0.a(list3).removeAll(linkedList);
        }
        LinkedList linkedList2 = new LinkedList();
        g21 g21Var3 = respWrapper.f342815a;
        if (g21Var3 == null || (list2 = g21Var3.getList(2)) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (ph5.z.D(((r62.l) this.f352216a.a(r62.l.class)).f342840g.f(), ((ku1) obj2).getInteger(3))) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (!(arrayList2 != null && (arrayList2.isEmpty() ^ true))) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            for (ku1 ku1Var : arrayList2) {
                r62.l lVar = (r62.l) this.f352216a.a(r62.l.class);
                kotlin.jvm.internal.o.d(ku1Var);
                fd fdVarC = lVar.f342840g.c(ku1Var);
                if (fdVarC != null) {
                    if (!f(fdVarC)) {
                        fdVarC = null;
                    }
                    if (fdVarC != null && !((zd2.v0) this.f352216a.a(zd2.v0.class)).M3(fdVarC)) {
                        linkedList2.add(fdVarC);
                        ((zd2.v0) this.f352216a.a(zd2.v0.class)).A3(fdVarC);
                    }
                }
            }
        }
        g21 g21Var4 = respWrapper.f342815a;
        if (g21Var4 != null && (list = g21Var4.getList(2)) != null) {
            kotlin.jvm.internal.m0.a(list).removeAll(linkedList2);
        }
        linkedList.addAll(linkedList2);
        ph5.g0.t(linkedList, new m());
        LinkedList linkedList3 = new LinkedList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : linkedList) {
            long jL = ((fd) obj3).l();
            List list5 = ((t4) this.f352216a.a(t4.class)).f444090n;
            kotlin.jvm.internal.o.f(list5, "<get-cacheDataList>(...)");
            synchronized (list5) {
                Iterator it = list5.iterator();
                i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (((fd) it.next()).l() == jL) {
                        break;
                    }
                    i16++;
                }
            }
            if (i16 == -1) {
                arrayList3.add(obj3);
            }
        }
        linkedList3.addAll(arrayList3);
        e(linkedList3);
        return true;
    }

    public final void d(String str, com.tencent.mm.protobuf.g gVar, fd fdVar) {
        IEmojiInfo iEmojiInfoFa = ((l2) ((n6) bv4.n0.c(n6.class))).fa(str, gVar);
        m2.j(this.f352217b, "[addMsgAfterEmojiLoaded] msgClientId = " + fdVar.t() + ", md5 = " + str + ", cdnUrl = " + ((EmojiInfo) iEmojiInfoFa).field_cdnUrl, null);
        ((com.tencent.mm.feature.emoji.m0) ((w5) bv4.n0.c(w5.class))).aa(iEmojiInfoFa, new l(this, iEmojiInfoFa, fdVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.util.LinkedList r19) {
        /*
            Method dump skipped, instructions count: 1631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.n.e(java.util.LinkedList):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0275, code lost:
    
        if (kotlin.jvm.internal.o.b(r0, np2.c.e(r3)) != false) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00c3 A[EDGE_INSN: B:214:0x00c3->B:55:0x00c3 BREAK  A[LOOP:0: B:14:0x0052->B:217:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[LOOP:0: B:14:0x0052->B:217:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(qb2.fd r15) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.n.f(qb2.fd):boolean");
    }

    public final boolean g(String str) {
        t4 t4Var;
        List list;
        if (str == null) {
            return false;
        }
        Boolean boolValueOf = null;
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (t4Var = (t4) k0Var.business(t4.class)) != null && (list = t4Var.f444100x) != null) {
            boolValueOf = Boolean.valueOf(list.contains(str));
        }
        return kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
    }
}
