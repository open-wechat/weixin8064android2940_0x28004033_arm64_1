package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderExtendActivityView f125300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(FinderExtendActivityView finderExtendActivityView) {
        super(1);
        this.f125300d = finderExtendActivityView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null && fVar.f66521b == -4064) {
            this.f125300d.setEnable(false);
        }
        return oh5.f0.f319900a;
    }
}
