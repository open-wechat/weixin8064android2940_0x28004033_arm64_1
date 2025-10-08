package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes3.dex */
public final class r8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(r9 r9Var) {
        super(0);
        this.f95715d = r9Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95715d.f95722m;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mResultAdapter");
        throw null;
    }
}
