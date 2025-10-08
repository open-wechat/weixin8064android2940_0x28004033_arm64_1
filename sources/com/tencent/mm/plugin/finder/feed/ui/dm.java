package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class dm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI25 f104191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm(OccupyFinderUI25 occupyFinderUI25) {
        super(0);
        this.f104191d = occupyFinderUI25;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104191d.getIntent().getBooleanExtra("KEY_IS_GLOBAL_FAV", false));
    }
}
