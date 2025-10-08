package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes10.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f143164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(di5.a aVar, MusicMVCardChooseView musicMVCardChooseView) {
        super(0);
        this.f143164d = aVar;
        this.f143165e = musicMVCardChooseView;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f143164d;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f143165e.D = false;
        return oh5.f0.f319900a;
    }
}
