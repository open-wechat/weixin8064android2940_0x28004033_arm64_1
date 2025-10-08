package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfilePaidCollectionLoader;

/* loaded from: classes2.dex */
public final class xb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fc f117482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(fc fcVar) {
        super(0);
        this.f117482d = fcVar;
    }

    @Override // di5.a
    public Object invoke() {
        fc fcVar = this.f117482d;
        String username = fcVar.getUsername();
        kotlin.jvm.internal.o.d(username);
        return new FinderProfilePaidCollectionLoader(username, fcVar.getContextObj());
    }
}
