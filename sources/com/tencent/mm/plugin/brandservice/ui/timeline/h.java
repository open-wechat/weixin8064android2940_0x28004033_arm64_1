package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BizTestUI bizTestUI) {
        super(0);
        this.f88719d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        boolean z16 = !zVar.g().i("showLiveBarWhenExpose", false);
        zVar.g().C("showLiveBarWhenExpose", z16);
        zVar.b();
        int i16 = BizTestUI.i;
        this.f88719d.N6();
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Success! ShowLiveBarAfterExpose=" + z16 + '.', 1).show();
        return oh5.f0.f319900a;
    }
}
