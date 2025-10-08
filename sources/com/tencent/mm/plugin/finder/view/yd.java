package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class yd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ae f125368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(ae aeVar) {
        super(0);
        this.f125368d = aeVar;
    }

    @Override // di5.a
    public Object invoke() {
        ae aeVar = this.f125368d;
        if (aeVar.isShowing()) {
            aeVar.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
