package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class ve extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFansClubTagWidget f113434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(FinderLiveFansClubTagWidget finderLiveFansClubTagWidget) {
        super(1);
        this.f113434d = finderLiveFansClubTagWidget;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).floatValue() >= 1.0f) {
            this.f113434d.getTagTv().setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
