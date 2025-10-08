package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.live.widget.so;

/* loaded from: classes3.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110770d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(w7 w7Var) {
        super(0);
        this.f110770d = w7Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f110770d.f111027g;
        if (iVar != null) {
            return (so) iVar.T0(so.class);
        }
        return null;
    }
}
