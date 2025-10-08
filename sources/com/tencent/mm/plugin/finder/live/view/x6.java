package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFoldTextView f110379d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f110380e;

    /* renamed from: f */
    public final /* synthetic */ CharSequence f110381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(FinderLiveFoldTextView finderLiveFoldTextView, di5.l lVar, CharSequence charSequence) {
        super(0);
        this.f110379d = finderLiveFoldTextView;
        this.f110380e = lVar;
        this.f110381f = charSequence;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var;
        CharSequence charSequence = this.f110381f;
        di5.l lVar = this.f110380e;
        if (lVar != null && (d0Var = (com.tencent.mm.pluginsdk.ui.span.d0) lVar.invoke(charSequence)) != null) {
            charSequence = d0Var;
        }
        this.f110379d.b(charSequence);
        return oh5.f0.f319900a;
    }
}
