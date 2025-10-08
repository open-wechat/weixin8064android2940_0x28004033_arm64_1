package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class yk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTingAudioCollectionUI f104942d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(FinderTingAudioCollectionUI finderTingAudioCollectionUI) {
        super(0);
        this.f104942d = finderTingAudioCollectionUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104942d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
