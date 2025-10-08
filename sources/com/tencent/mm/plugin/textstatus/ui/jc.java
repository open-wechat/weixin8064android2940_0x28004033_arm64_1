package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class jc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusLikeListFragment f164092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(TextStatusLikeListFragment textStatusLikeListFragment) {
        super(0);
        this.f164092d = textStatusLikeListFragment;
    }

    @Override // di5.a
    public Object invoke() {
        vb vbVar = this.f164092d.f163711r;
        if (vbVar != null) {
            vbVar.b();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("dataLoader");
        throw null;
    }
}
