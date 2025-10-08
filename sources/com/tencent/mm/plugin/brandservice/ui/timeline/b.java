package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BizTestUI bizTestUI) {
        super(0);
        this.f88681d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.pluginsdk.model.z.f179182a.b();
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Success!", 1).show();
        int i16 = BizTestUI.i;
        this.f88681d.N6();
        return oh5.f0.f319900a;
    }
}
