package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.sdk.platformtools.m2;
import g32.s6;
import java.util.List;

/* loaded from: classes2.dex */
public final class r extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryLoader f105566d;

    public r(FinderGalleryLoader finderGalleryLoader) {
        this.f105566d = finderGalleryLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        m2.j(getTAG(), "fetchInit ", null);
        s sVar = new s(0, 0, "");
        FinderGalleryLoader finderGalleryLoader = this.f105566d;
        if (finderGalleryLoader.f105503e) {
            s9 cache = finderGalleryLoader.getCache();
            sVar.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderGalleryLoader.getCache();
            sVar.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            sVar.setIncrementList(ph5.p0.f327427d);
        }
        return sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.gallery.r.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genLoadMoreNetScene() {
        FinderGalleryLoader finderGalleryLoader = this.f105566d;
        return new s6(2, finderGalleryLoader.f105502d.getInteger(0), finderGalleryLoader.f105502d.getInteger(1), finderGalleryLoader.f105502d.getByteString(2), finderGalleryLoader.getLastBuffer(), finderGalleryLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genRefreshNetScene() {
        FinderGalleryLoader finderGalleryLoader = this.f105566d;
        return new s6(0, finderGalleryLoader.f105502d.getInteger(0), finderGalleryLoader.f105502d.getInteger(1), finderGalleryLoader.f105502d.getByteString(2), null, finderGalleryLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(4239);
    }
}
