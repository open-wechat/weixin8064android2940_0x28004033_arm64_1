package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class go extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f106784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(no noVar) {
        super(1);
        this.f106784d = noVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        no noVar = this.f106784d;
        if (zBooleanValue) {
            if (noVar.f107606z != -1) {
                ((zd2.v6) noVar.P0(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, xb5.t.f422311g));
            } else {
                aj0.c.e(noVar.f107594p, aj0.b.M1, null, 2, null);
            }
        } else if (noVar.f107606z != -1) {
            ((zd2.v6) noVar.P0(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, xb5.t.f422311g));
        }
        return oh5.f0.f319900a;
    }
}
