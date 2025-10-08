package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class nh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121860d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121860d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f121860d.getIntent().getStringExtra("displayTitle");
        return stringExtra == null ? "" : stringExtra;
    }
}
