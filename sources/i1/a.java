package i1;

import j1.p4;

/* loaded from: classes12.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f266073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f266073d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f266073d;
        ((p4) bVar.f266084n).setValue(Boolean.valueOf(!((Boolean) ((p4) bVar.f266084n).getValue()).booleanValue()));
        return oh5.f0.f319900a;
    }
}
