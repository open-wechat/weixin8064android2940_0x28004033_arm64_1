package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class mo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SelectLocalFileRouterUI f104549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104549d = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104549d.getIntent().getStringExtra("MAX_FILE_SIZE_WORDING");
    }
}
