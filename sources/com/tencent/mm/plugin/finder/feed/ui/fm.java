package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class fm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI25 f104283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm(OccupyFinderUI25 occupyFinderUI25) {
        super(0);
        this.f104283d = occupyFinderUI25;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104283d.getIntent().getIntExtra("KEY_COMMENT_SCENE", 0));
    }
}
