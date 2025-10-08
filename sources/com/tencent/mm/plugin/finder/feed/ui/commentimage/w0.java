package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.plugin.finder.feed.v2;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.yz0;

/* loaded from: classes2.dex */
public final class w0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f104150a;

    public w0(b1 b1Var) {
        this.f104150a = b1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String strB;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        yz0 yz0Var = (yz0) fVar.f66523d;
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || yz0Var == null) {
            return new v2(false, new ArrayList());
        }
        this.f104150a.f104064q = yz0Var.getInteger(5) == 1;
        this.f104150a.f104063p = yz0Var.getByteString(3);
        StringBuilder sb6 = new StringBuilder("loadMoreImageComment after lastBuffer ");
        if (this.f104150a.f104063p == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f104150a.f104063p;
            strB = z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        m2.j("FinderCommentImageFlowViewModel", sb6.toString(), null);
        LinkedList list = yz0Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getCommentInfo(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((FinderCommentInfo) obj2).getContent_type() == 2) {
                arrayList.add(obj2);
            }
        }
        b1 b1Var = this.f104150a;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) it.next();
            kotlin.jvm.internal.o.d(finderCommentInfo);
            long id6 = b1Var.B3().getId();
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = id6;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, finderCommentInfo);
            ld0Var.v1(0L);
            arrayList2.add(new sf2.y0(ld0Var));
        }
        return new v2(true, ph5.n0.T0(arrayList2));
    }
}
