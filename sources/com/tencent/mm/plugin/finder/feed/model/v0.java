package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class v0 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListLoader f102528d;

    public v0(FinderEmojiListLoader finderEmojiListLoader) {
        this.f102528d = finderEmojiListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        x0 x0Var = x0.f102566e;
        FinderEmojiListLoader finderEmojiListLoader = this.f102528d;
        finderEmojiListLoader.getClass();
        finderEmojiListLoader.f101532e = x0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        x0 x0Var = x0.f102566e;
        FinderEmojiListLoader finderEmojiListLoader = this.f102528d;
        finderEmojiListLoader.getClass();
        finderEmojiListLoader.f101532e = x0Var;
        w0 w0Var = new w0(0, 0, "");
        w0Var.setPullType(1000);
        w0Var.setHasMore(true);
        callback.onFetchDone(w0Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        x0 x0Var = x0.f102566e;
        FinderEmojiListLoader finderEmojiListLoader = this.f102528d;
        finderEmojiListLoader.getClass();
        finderEmojiListLoader.f101532e = x0Var;
        if (finderEmojiListLoader.f101531d) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new s0(finderEmojiListLoader, callback, null), 3, null);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new u0(finderEmojiListLoader, callback, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        Map map;
        Map map2;
        Map map3;
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderEmojiListLoader finderEmojiListLoader = this.f102528d;
        boolean z16 = finderEmojiListLoader.f101531d;
        gf5.b7 b7Var = gf5.b7.EmoticonDesignerListDataType_StorePack;
        boolean zB = false;
        if (z16) {
            w0 w0Var = new w0(0, 0, "");
            w0Var.setIncrementList(finderEmojiListLoader.f101538n);
            w0Var.setPullType(4);
            com.tencent.wechat.aff.emoticon.s sVar = finderEmojiListLoader.f101536i;
            if (sVar != null && (map3 = sVar.f202737i) != null) {
                zB = kotlin.jvm.internal.o.b(((LinkedHashMap) map3).get(b7Var), Boolean.TRUE);
            }
            w0Var.setHasMore(zB);
            callback.onFetchDone(w0Var);
            x0 x0Var = x0.f102567f;
            finderEmojiListLoader.getClass();
            finderEmojiListLoader.f101532e = x0Var;
            return;
        }
        w0 w0Var2 = new w0(0, 0, "");
        w0Var2.setIncrementList(finderEmojiListLoader.f101538n);
        w0Var2.setPullType(4);
        if (finderEmojiListLoader.f101539o) {
            com.tencent.wechat.aff.emoticon.s sVar2 = finderEmojiListLoader.f101536i;
            if (sVar2 != null && (map2 = sVar2.f202737i) != null) {
                zB = kotlin.jvm.internal.o.b(((LinkedHashMap) map2).get(gf5.b7.EmoticonDesignerListDataType_SingleEmoji), Boolean.TRUE);
            }
            w0Var2.setHasMore(zB);
        } else {
            com.tencent.wechat.aff.emoticon.s sVar3 = finderEmojiListLoader.f101536i;
            if (sVar3 != null && (map = sVar3.f202737i) != null) {
                zB = kotlin.jvm.internal.o.b(((LinkedHashMap) map).get(b7Var), Boolean.TRUE);
            }
            w0Var2.setHasMore(zB);
        }
        callback.onFetchDone(w0Var2);
        x0 x0Var2 = x0.f102567f;
        finderEmojiListLoader.getClass();
        finderEmojiListLoader.f101532e = x0Var2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        return null;
    }
}
