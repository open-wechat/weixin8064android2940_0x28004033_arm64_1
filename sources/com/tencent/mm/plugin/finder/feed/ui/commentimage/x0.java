package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.plugin.finder.feed.v2;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes2.dex */
public final class x0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f104153a;

    public x0(b1 b1Var) {
        this.f104153a = b1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h2 h2Var = this.f104153a.f104069v;
        Object obj2 = ((v2) obj).f105014b;
        if (obj2 == null) {
            obj2 = ph5.p0.f327427d;
        }
        return Boolean.valueOf(((p2) h2Var).e(obj2));
    }
}
