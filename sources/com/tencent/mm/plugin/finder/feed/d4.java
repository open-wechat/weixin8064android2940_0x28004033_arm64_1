package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.yz0;

/* loaded from: classes2.dex */
public final class d4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100674a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b7 f100675b;

    public d4(sf2.y0 y0Var, b7 b7Var) {
        this.f100674a = y0Var;
        this.f100675b = b7Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String strB;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.DrawerPresenter", "loadMoreLevel2Comments resp null", null);
            return new oh5.l(-2, p0Var);
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || fVar.f66523d == null) {
            return fVar.f66521b == -4032 ? new oh5.l(-1, p0Var) : new oh5.l(0, p0Var);
        }
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments after lastBuffer ");
        sf2.y0 y0Var = this.f100674a;
        if (y0Var.f355659d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = y0Var.f355659d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        LinkedList<FinderCommentInfo> list = ((yz0) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getCommentInfo(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderCommentInfo finderCommentInfo : list) {
            kotlin.jvm.internal.o.d(finderCommentInfo);
            FinderItem finderItem = this.f100675b.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long id6 = finderItem.getId();
            long itemId = y0Var.getItemId();
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = id6;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, finderCommentInfo);
            ld0Var.v1(itemId);
            arrayList.add(new sf2.y0(ld0Var));
        }
        return new oh5.l(0, arrayList);
    }
}
