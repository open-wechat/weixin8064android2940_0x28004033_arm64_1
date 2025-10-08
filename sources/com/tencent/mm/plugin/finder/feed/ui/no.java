package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class no extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SelectLocalFileRouterUI f104576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104576d = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f104576d.getIntent().getIntExtra("MINI_DURATION", 0) * 1000);
    }
}
