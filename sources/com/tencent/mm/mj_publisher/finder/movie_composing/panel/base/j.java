package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f65157d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f65157d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        BaseComposingPanel baseComposingPanel = this.f65157d.f65158w;
        if (baseComposingPanel != null) {
            return baseComposingPanel.getChildPanelNavigation();
        }
        return null;
    }
}
