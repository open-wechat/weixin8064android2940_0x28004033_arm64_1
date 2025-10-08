package com.tencent.mm.plugin.lite.ui;

/* loaded from: classes10.dex */
public final class v0 implements c {

    /* renamed from: a */
    public final /* synthetic */ WxaLiteAppDragHalfScreenUI f135828a;

    public v0(WxaLiteAppDragHalfScreenUI wxaLiteAppDragHalfScreenUI) {
        this.f135828a = wxaLiteAppDragHalfScreenUI;
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("WxaLiteAppDragHalfScreenUI", "onWholeScreen!", null);
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void b(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("WxaLiteAppDragHalfScreenUI", "onTranslationY " + f16, null);
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void c(a type) {
        kotlin.jvm.internal.o.g(type, "type");
        if (type == a.f135726d) {
            this.f135828a.finish();
        }
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void d(a type) {
        kotlin.jvm.internal.o.g(type, "type");
    }
}
