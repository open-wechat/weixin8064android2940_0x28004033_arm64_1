package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class ik extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kk f124364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(kk kkVar) {
        super(0);
        this.f124364d = kkVar;
    }

    @Override // di5.a
    public Object invoke() {
        kk kkVar = this.f124364d;
        if (kkVar.isShowing()) {
            kkVar.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
