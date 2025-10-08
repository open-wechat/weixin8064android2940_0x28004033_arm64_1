package com.tencent.mm.plugin.finder.feed.ui;

import wq4.go2;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104946d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f104946d.getIntent().getByteArrayExtra("STREAM_CARD");
        if (byteArrayExtra == null) {
            return null;
        }
        go2 go2Var = new go2();
        go2Var.parseFrom(byteArrayExtra);
        return go2Var;
    }
}
