package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ vb f117282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(vb vbVar) {
        super(1);
        this.f117282d = vbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        vb vbVar = this.f117282d;
        if (vbVar.B3().getDataList().isEmpty()) {
            d6.handleLoadState$default(vbVar, FinderProfileFeedLoader.State.EMPTY, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
