package com.tencent.mm.plugin.finder.live.wish.view;

import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113860d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(w wVar) {
        super(0);
        this.f113860d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f113860d.g() || oj.C());
    }
}
