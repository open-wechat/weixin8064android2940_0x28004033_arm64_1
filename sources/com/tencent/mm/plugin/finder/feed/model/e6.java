package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.e30;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class e6 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDraftLoader f101971d;

    public e6(FinderProfileDraftLoader finderProfileDraftLoader) {
        this.f101971d = finderProfileDraftLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        ArrayList arrayList = new ArrayList();
        FinderProfileDraftLoader finderProfileDraftLoader = this.f101971d;
        String str = finderProfileDraftLoader.f101704d;
        if (str == null) {
            str = "";
        }
        ArrayList arrayListC = FinderProfileDraftLoader.c(finderProfileDraftLoader, arrayList, str);
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "callInit size:" + arrayListC.size(), null);
        f6 f6Var = new f6(0, 0, "", false, 8, null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList2.add(new sf2.k0((e30) it.next()));
        }
        f6Var.setIncrementList(arrayList2);
        f6Var.setLastBuffer(null);
        f6Var.setHasMore(true);
        return f6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r8, int r9, java.lang.String r10, com.tencent.mm.modelbase.n1 r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.e6.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileDraftLoader finderProfileDraftLoader = this.f101971d;
        if (kotlin.jvm.internal.o.b(np2.c.f(finderProfileDraftLoader.getContextObj()), finderProfileDraftLoader.f101704d)) {
            return new g32.f5(finderProfileDraftLoader.f101704d, finderProfileDraftLoader.getLastBuffer(), 2, finderProfileDraftLoader.getContextObj());
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileDraftLoader finderProfileDraftLoader = this.f101971d;
        if (kotlin.jvm.internal.o.b(np2.c.f(finderProfileDraftLoader.getContextObj()), finderProfileDraftLoader.f101704d)) {
            return new g32.f5(finderProfileDraftLoader.f101704d, null, 1, finderProfileDraftLoader.getContextObj());
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(5801);
    }
}
