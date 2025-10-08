package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class lo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SelectLocalFileRouterUI f104520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104520d = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104520d.getIntent().getIntExtra("MAX_FILE_SIZE", 0));
    }
}
