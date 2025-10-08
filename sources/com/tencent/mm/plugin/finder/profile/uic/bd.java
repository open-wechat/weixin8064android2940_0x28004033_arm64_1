package com.tencent.mm.plugin.finder.profile.uic;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileProductLoader;

/* loaded from: classes2.dex */
public final class bd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ld f116629d;

    /* renamed from: e */
    public final /* synthetic */ Fragment f116630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(ld ldVar, Fragment fragment) {
        super(0);
        this.f116629d = ldVar;
        this.f116630e = fragment;
    }

    @Override // di5.a
    public Object invoke() {
        ld ldVar = this.f116629d;
        String username = ldVar.getUsername();
        kotlin.jvm.internal.o.d(username);
        return new FinderProfileProductLoader(username, ldVar.getContextObj(), this.f116630e);
    }
}
