package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.nt0;
import wq4.ot0;
import wq4.ri2;
import wq4.yz0;

/* loaded from: classes2.dex */
public final class i0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f102070a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f102071b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f102072c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f102073d;

    public i0(m0 m0Var, List list, long j16, List list2) {
        this.f102070a = m0Var;
        this.f102071b = list;
        this.f102072c = j16;
        this.f102073d = list2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        FinderCommentInfo finderCommentInfo;
        LinkedList list;
        LinkedList list2;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        try {
            if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
                com.tencent.mm.protobuf.g byteString = ((yz0) fVar).getByteString(3);
                String str = this.f102070a.f102290h;
                yz0 yz0Var = (yz0) fVar2.f66523d;
                if (yz0Var != null && (list2 = yz0Var.getList(11)) != null) {
                    list2.size();
                }
                yz0 yz0Var2 = (yz0) fVar2.f66523d;
                if (yz0Var2 != null && (list = yz0Var2.getList(12)) != null) {
                    list.size();
                }
                if (byteString != null) {
                    com.tencent.mm.sdk.platformtools.z2.b(byteString.g());
                }
                boolean z16 = true;
                boolean z17 = ((yz0) fVar2.f66523d).getInteger(5) == 1;
                boolean z18 = ((yz0) fVar2.f66523d).getInteger(4) == 1;
                yz0 yz0Var3 = (yz0) fVar2.f66523d;
                if (yz0Var3 != null && (finderCommentInfo = (FinderCommentInfo) yz0Var3.getCustom(6)) != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new g0(this.f102070a, finderCommentInfo, this.f102072c));
                }
                LinkedList linkedList = new LinkedList();
                LinkedList list3 = ((yz0) fVar2.f66523d).getList(12);
                if (list3 != null) {
                    linkedList.addAll(list3);
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FEED_COMMENT_OPTION_LONG_SYNC, Long.valueOf(((yz0) fVar2.f66523d).getLong(13)));
                ((rd5.t0) rd5.t0.f344539d).B(new h0(linkedList, this.f102070a, this.f102072c));
                ArrayList arrayList = new ArrayList();
                LinkedList<FinderCommentInfo> list4 = ((yz0) fVar2.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list4, "getCommentInfo(...)");
                long j16 = this.f102072c;
                for (FinderCommentInfo finderCommentInfo2 : list4) {
                    kotlin.jvm.internal.o.d(finderCommentInfo2);
                    ld0 ld0Var = new ld0();
                    ld0Var.field_feedId = j16;
                    ld0Var.field_state = 2;
                    ld0Var.field_actionInfo.set(1, finderCommentInfo2);
                    ld0Var.v1(0L);
                    arrayList.add(new sf2.y0(ld0Var));
                }
                m0.t0(this.f102070a, this.f102071b, arrayList, this.f102072c);
                List listS0 = m0.s0(this.f102070a, arrayList, this.f102072c);
                List list5 = this.f102073d;
                m0 m0Var = this.f102070a;
                Iterator it = list5.iterator();
                while (true) {
                    Object obj2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    ld0 ld0Var2 = (ld0) it.next();
                    Iterator it5 = ((ArrayList) listS0).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next = it5.next();
                        sf2.y0 y0Var = (sf2.y0) next;
                        y0Var.f355659d.getClientId();
                        if (kotlin.jvm.internal.o.b(y0Var.f355659d.getClientId(), ld0Var2.getClientId())) {
                            obj2 = next;
                            break;
                        }
                    }
                    if (((sf2.y0) obj2) == null) {
                        String str2 = m0Var.f102290h;
                        ld0Var2.getClientId();
                        ((ArrayList) listS0).add(new sf2.y0(ld0Var2));
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f102070a.f102290h, "---merge preSize: " + ((yz0) fVar2.f66523d).getList(1).size() + ", afterSize:" + ((ArrayList) listS0).size(), null);
                cl2.o oVar = cl2.o.f24718a;
                if (oVar.e(this.f102072c, 0L) != null) {
                    z16 = false;
                }
                if (z16) {
                    long j17 = this.f102072c;
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(listS0, 10));
                    Iterator it6 = ((ArrayList) listS0).iterator();
                    while (it6.hasNext()) {
                        arrayList2.add(((sf2.y0) it6.next()).f355659d);
                    }
                    oVar.a(j17, 0L, arrayList2);
                    cl2.o.f24718a.b(this.f102072c, 0L, 0, byteString, z18, z17, false, (nt0) ((yz0) fVar2.f66523d).getCustom(8), (ri2) ((yz0) fVar2.f66523d).getCustom(10), (ot0) ((yz0) fVar2.f66523d).getCustom(9));
                    com.tencent.mm.sdk.platformtools.m2.j(this.f102070a.f102290h, "add cache succ, feedId: " + ah0.v.t(this.f102072c) + ", size:" + ((ArrayList) listS0).size(), null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f102070a.f102290h, "---cache exist or list is empty, feedId:" + ah0.v.t(this.f102072c) + ", list size: " + ((ArrayList) listS0).size(), null);
                }
            }
        } finally {
            try {
                this.f102070a.f102296q.remove(Long.valueOf(this.f102072c));
                return oh5.f0.f319900a;
            } catch (Throwable th6) {
            }
        }
        this.f102070a.f102296q.remove(Long.valueOf(this.f102072c));
        return oh5.f0.f319900a;
    }
}
