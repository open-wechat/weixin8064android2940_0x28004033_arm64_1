package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.tb2;
import wq4.xb2;

/* loaded from: classes2.dex */
public final class q6 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileNativeDramaLoader f102420d;

    public q6(FinderProfileNativeDramaLoader finderProfileNativeDramaLoader) {
        this.f102420d = finderProfileNativeDramaLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        r6 r6Var = new r6(0, 0, "");
        FinderProfileNativeDramaLoader finderProfileNativeDramaLoader = this.f102420d;
        r6Var.setIncrementList(finderProfileNativeDramaLoader.f101720f);
        r6Var.setLastBuffer(finderProfileNativeDramaLoader.f101721g);
        return r6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.h0) || !(fVar instanceof xb2)) {
            return null;
        }
        r6 r6Var = new r6(i16, i17, str);
        xb2 xb2Var = (xb2) fVar;
        this.f102420d.setLastBuffer(xb2Var.getByteString(3));
        LinkedList<tb2> list = xb2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getDrama_list(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (tb2 tb2Var : list) {
            kotlin.jvm.internal.o.d(tb2Var);
            arrayList.add(new c42.a(tb2Var));
        }
        r6Var.setIncrementList(arrayList);
        r6Var.setPullType(((zo.h0) iVar).f446423o);
        return r6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderProfileNativeDramaLoader finderProfileNativeDramaLoader = this.f102420d;
        return new zo.h0(finderProfileNativeDramaLoader.getContextObj(), finderProfileNativeDramaLoader.f101718d, 2, finderProfileNativeDramaLoader.getLastBuffer());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderProfileNativeDramaLoader finderProfileNativeDramaLoader = this.f102420d;
        return new zo.h0(finderProfileNativeDramaLoader.getContextObj(), finderProfileNativeDramaLoader.f101718d, 0, finderProfileNativeDramaLoader.getLastBuffer());
    }
}
