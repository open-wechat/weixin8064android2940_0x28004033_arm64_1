package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.model.FinderAudioCollectionLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class vk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTingAudioCollectionUI f104827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAudioCollectionLoader f104828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk(FinderTingAudioCollectionUI finderTingAudioCollectionUI, FinderAudioCollectionLoader finderAudioCollectionLoader) {
        super(1);
        this.f104827d = finderTingAudioCollectionUI;
        this.f104828e = finderAudioCollectionLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.getHasMore()) {
            ah0.v.V(new uk(this.f104827d, this.f104828e));
        }
        return oh5.f0.f319900a;
    }
}
