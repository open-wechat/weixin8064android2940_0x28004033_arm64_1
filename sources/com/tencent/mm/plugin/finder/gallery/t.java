package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import s65.q3;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f105571d;

    /* renamed from: e */
    public final /* synthetic */ b1 f105572e;

    /* renamed from: f */
    public final /* synthetic */ q3 f105573f;

    /* renamed from: g */
    public final /* synthetic */ FinderGalleryLoader f105574g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f105575h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f105576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, b1 b1Var, q3 q3Var, FinderGalleryLoader finderGalleryLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f105571d = uVar;
        this.f105572e = b1Var;
        this.f105573f = q3Var;
        this.f105574g = finderGalleryLoader;
        this.f105575h = lVar;
        this.f105576i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f105571d;
        b1 b1Var = this.f105572e;
        q3 q3Var = this.f105573f;
        uVar.convertOpToReason(b1Var, q3Var);
        this.f105574g.getDispatcher().g(q3Var);
        di5.l lVar = this.f105575h;
        if (lVar != null) {
            lVar.invoke(this.f105576i);
        }
        return oh5.f0.f319900a;
    }
}
