package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class ye extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelfQRCodeUI f122284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f122285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(FinderSelfQRCodeUI finderSelfQRCodeUI, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f122284d = finderSelfQRCodeUI;
        this.f122285e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f122285e.f66522c;
        int i16 = FinderSelfQRCodeUI.B;
        this.f122284d.U6(str);
        return oh5.f0.f319900a;
    }
}
