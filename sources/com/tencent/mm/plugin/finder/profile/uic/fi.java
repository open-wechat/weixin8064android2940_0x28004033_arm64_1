package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.FinderProfileTemplateLoader;

/* loaded from: classes2.dex */
public final class fi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ hi f116776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi(hi hiVar) {
        super(0);
        this.f116776d = hiVar;
    }

    @Override // di5.a
    public Object invoke() {
        hi hiVar = this.f116776d;
        return new FinderProfileTemplateLoader(hiVar.getUsername(), hiVar.getContextObj());
    }
}
