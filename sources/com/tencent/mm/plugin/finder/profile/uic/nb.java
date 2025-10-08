package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileNativeDramaLoader;

/* loaded from: classes2.dex */
public final class nb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ vb f117168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(vb vbVar) {
        super(0);
        this.f117168d = vbVar;
    }

    @Override // di5.a
    public Object invoke() {
        vb vbVar = this.f117168d;
        return new FinderProfileNativeDramaLoader(vbVar.getUsername(), vbVar.getContextObj());
    }
}
