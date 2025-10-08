package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class f0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f101980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f101981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f101982c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f101983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f101984e;

    public f0(m0 m0Var, long j16, List list, List list2, int i16) {
        this.f101980a = m0Var;
        this.f101981b = j16;
        this.f101982c = list;
        this.f101983d = list2;
        this.f101984e = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        Object next;
        LinkedList list;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        try {
            if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
                com.tencent.mm.protobuf.g byteString = ((wz0) fVar).getByteString(3);
                ((wz0) fVar2.f66523d).getInteger(8);
                String str = this.f101980a.f102290h;
                if (byteString != null) {
                    com.tencent.mm.sdk.platformtools.z2.b(byteString.g());
                }
                boolean z16 = true;
                boolean z17 = ((wz0) fVar2.f66523d).getInteger(6) == 1;
                boolean z18 = ((wz0) fVar2.f66523d).getInteger(5) == 1;
                wz0 wz0Var = (wz0) fVar2.f66523d;
                if (wz0Var != null && (list = wz0Var.getList(13)) != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new d0(this.f101980a, this.f101981b, list));
                }
                ArrayList arrayList = new ArrayList();
                LinkedList<FinderCommentInfo> list2 = ((wz0) fVar2.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list2, "getCommentInfo(...)");
                long j16 = this.f101981b;
                for (FinderCommentInfo finderCommentInfo : list2) {
                    kotlin.jvm.internal.o.d(finderCommentInfo);
                    ld0 ld0Var = new ld0();
                    ld0Var.field_feedId = j16;
                    ld0Var.field_state = 2;
                    ld0Var.field_actionInfo.set(1, finderCommentInfo);
                    ld0Var.v1(0L);
                    arrayList.add(new sf2.y0(ld0Var));
                }
                m0 m0Var = this.f101980a;
                LinkedList list3 = ((wz0) fVar2.f66523d).getList(9);
                kotlin.jvm.internal.o.f(list3, "getBarrageCommentInfo(...)");
                m0.r0(m0Var, list3, this.f101981b);
                m0.t0(this.f101980a, this.f101982c, arrayList, this.f101981b);
                List listS0 = m0.s0(this.f101980a, arrayList, this.f101981b);
                List<ld0> list4 = this.f101983d;
                m0 m0Var2 = this.f101980a;
                for (ld0 ld0Var2 : list4) {
                    Iterator it = ((ArrayList) listS0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((sf2.y0) next).f355659d.getClientId(), ld0Var2.getClientId())) {
                            break;
                        }
                    }
                    if (((sf2.y0) next) == null) {
                        String str2 = m0Var2.f102290h;
                        ld0Var2.getClientId();
                        ((ArrayList) listS0).add(new sf2.y0(ld0Var2));
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f101980a.f102290h, "---merge respCount:" + ((wz0) fVar2.f66523d).getInteger(4) + ", preSize: " + ((wz0) fVar2.f66523d).getList(1).size() + ", afterSize:" + ((ArrayList) listS0).size(), null);
                cl2.o oVar = cl2.o.f24718a;
                if (oVar.e(this.f101981b, 0L) != null) {
                    z16 = false;
                }
                if (z16) {
                    long j17 = this.f101981b;
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(listS0, 10));
                    Iterator it5 = ((ArrayList) listS0).iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(((sf2.y0) it5.next()).f355659d);
                    }
                    oVar.a(j17, 0L, arrayList2);
                    cl2.o.f24718a.b(this.f101981b, 0L, 0, byteString, z18, z17, false, null, null, null);
                    com.tencent.mm.sdk.platformtools.m2.j(this.f101980a.f102290h, "add cache succ, feedId: " + ah0.v.t(this.f101981b) + ", size:" + ((ArrayList) listS0).size(), null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f101980a.f102290h, "---cache exist or list is empty, feedId:" + ah0.v.t(this.f101981b) + ", list size: " + ((ArrayList) listS0).size(), null);
                }
                int i16 = this.f101984e;
                if (i16 >= 0) {
                    m0 m0Var3 = this.f101980a;
                    m0Var3.u0(i16, new e0(this.f101981b, fVar2, m0Var3));
                }
            } else {
                int i17 = fVar2.f66521b;
                if (i17 == -4011 || i17 == -4033 || i17 == -4036) {
                    dl2.t.f214868a.b(this.f101981b);
                    FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                    feedDeleteEvent.f51594g.f212690a = this.f101981b;
                    feedDeleteEvent.e();
                    com.tencent.mm.sdk.platformtools.m2.j(this.f101980a.f102290h, "CgiGetFinderFeedComment onCgiEnd: deleteItem by id " + this.f101981b, null);
                }
            }
        } finally {
            try {
                this.f101980a.f102296q.remove(Long.valueOf(this.f101981b));
                return oh5.f0.f319900a;
            } catch (Throwable th6) {
            }
        }
        this.f101980a.f102296q.remove(Long.valueOf(this.f101981b));
        return oh5.f0.f319900a;
    }
}
