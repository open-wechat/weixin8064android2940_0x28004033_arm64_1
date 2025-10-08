package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class mb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(TextStatusHistoryUI textStatusHistoryUI) {
        super(0);
        this.f164179d = textStatusHistoryUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHistoryUI", "onLoadMoreBegin", null);
        p64.d dVar = this.f164179d.f163699g;
        if (dVar != null) {
            dVar.b();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("dataLoader");
        throw null;
    }
}
