package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.h47;
import wq4.yz0;

/* loaded from: classes2.dex */
public final class g5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f100927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ma5.g f100928b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pj0.r f100929c;

    public g5(b7 b7Var, ma5.g gVar, pj0.r rVar) {
        this.f100927a = b7Var;
        this.f100928b = gVar;
        this.f100929c = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.modelbase.i iVar = fVar2.f66525f;
        g32.z3 z3Var = iVar instanceof g32.z3 ? (g32.z3) iVar : null;
        Long lValueOf = z3Var != null ? Long.valueOf(z3Var.f235832t) : null;
        h47 h47Var = z3Var != null ? z3Var.f235836x : null;
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Oa).getValue()).p()).booleanValue() && lValueOf != null) {
            FinderItem finderItem = this.f100927a.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (lValueOf.longValue() != finderItem.getId()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "preload prev skip feedId not match", null);
                this.f100928b.e(true);
                this.f100929c.b(pj0.u.f327774f);
                return new v2(false, null);
            }
        }
        if (this.f100927a.L() && h47Var != this.f100927a.o0()) {
            StringBuilder sb6 = new StringBuilder("preload prev skip sortType not match, reqSortType = ");
            sb6.append(h47Var != null ? Integer.valueOf(h47Var.f400528d) : null);
            sb6.append(", sortType = ");
            sb6.append(this.f100927a.o0().f400528d);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", sb6.toString(), null);
            this.f100928b.e(true);
            this.f100929c.b(pj0.u.f327774f);
            return new v2(false, null);
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            return new v2(false, new ArrayList());
        }
        this.f100927a.A0(((yz0) fVar).getInteger(4) == 1);
        this.f100927a.f100490s = ((yz0) fVar2.f66523d).getByteString(3);
        StringBuilder sb7 = new StringBuilder("preloadPrevPage after lastBuffer ");
        if (this.f100927a.f100490s == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f100927a.f100490s;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb7.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb7.toString(), null);
        ArrayList arrayList = new ArrayList();
        b7 b7Var = this.f100927a;
        LinkedList<FinderCommentInfo> list = ((yz0) fVar2.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getCommentInfo(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (FinderCommentInfo finderCommentInfo : list) {
            kotlin.jvm.internal.o.d(finderCommentInfo);
            FinderItem finderItem2 = b7Var.f100478i;
            if (finderItem2 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long id6 = finderItem2.getId();
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = id6;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, finderCommentInfo);
            ld0Var.v1(0L);
            arrayList2.add(new sf2.y0(ld0Var));
        }
        arrayList.addAll(arrayList2);
        return new v2(false, this.f100927a.Y(arrayList, true));
    }
}
