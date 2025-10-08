package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class oa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(lb lbVar) {
        super(0);
        this.f117194d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        lb lbVar = this.f117194d;
        return new lj2.j(lbVar.getContext(), lbVar.getUsername());
    }
}
