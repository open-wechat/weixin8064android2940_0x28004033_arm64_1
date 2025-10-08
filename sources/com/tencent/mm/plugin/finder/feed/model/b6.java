package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.nu0;
import wq4.ru0;

/* loaded from: classes2.dex */
public final class b6 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileCourseLoader f101858d;

    public b6(FinderProfileCourseLoader finderProfileCourseLoader) {
        this.f101858d = finderProfileCourseLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        c6 c6Var = new c6(0, 0, "");
        FinderProfileCourseLoader finderProfileCourseLoader = this.f101858d;
        c6Var.setIncrementList(finderProfileCourseLoader.f101701f);
        c6Var.setLastBuffer(finderProfileCourseLoader.f101702g);
        return c6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        qi2.m mVarD;
        if (!(iVar instanceof zo.j) || !(fVar instanceof ru0)) {
            return null;
        }
        c6 c6Var = new c6(i16, i17, str);
        ru0 ru0Var = (ru0) fVar;
        c6Var.setHasMore(ru0Var.getInteger(3) == 1);
        LinkedList<nu0> list = ru0Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getCourse_info(...)");
        ArrayList arrayList = new ArrayList();
        for (nu0 nu0Var : list) {
            if (nu0Var.getInteger(13) == 1) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "skip course invalid ".concat(ah0.v.t(nu0Var.getLong(0))), null);
                mVarD = null;
            } else {
                mVarD = dl2.d0.f214826a.d(nu0Var);
            }
            if (mVarD != null) {
                arrayList.add(mVarD);
            }
        }
        c6Var.setIncrementList(arrayList);
        String string = ru0Var.getString(4);
        if (string != null) {
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            c6Var.setLastBuffer(new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        }
        c6Var.setPullType(((zo.j) iVar).f446426o);
        return c6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderProfileCourseLoader finderProfileCourseLoader = this.f101858d;
        return new zo.j(finderProfileCourseLoader.f101699d, finderProfileCourseLoader.getLastBuffer(), finderProfileCourseLoader.getContextObj(), 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderProfileCourseLoader finderProfileCourseLoader = this.f101858d;
        return new zo.j(finderProfileCourseLoader.f101699d, null, finderProfileCourseLoader.getContextObj(), 0);
    }
}
