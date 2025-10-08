package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes9.dex */
public final class le extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qe f164142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(qe qeVar) {
        super(0);
        this.f164142d = qeVar;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusLikeListFragment textStatusLikeListFragment = new TextStatusLikeListFragment();
        textStatusLikeListFragment.setArguments(this.f164142d.getIntent().getExtras());
        return textStatusLikeListFragment;
    }
}
