package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class bn extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f106133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(kn knVar) {
        super(2);
        this.f106133d = knVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kn knVar = this.f106133d;
        dm dmVar = (dm) knVar.A.get(knVar.f107204v);
        if (dmVar != null) {
            dmVar.d(zBooleanValue);
        }
        return oh5.f0.f319900a;
    }
}
