package dn0;

import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class o extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f215078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i16) {
        super(0);
        this.f215078d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f215078d;
        return new n(i16 == 2 ? 1 : 2, wm0.d.f393530a.a() ? 1 : 2, i16);
    }
}
