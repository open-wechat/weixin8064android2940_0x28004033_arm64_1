package y22;

import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f428800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f428802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, String str, long j16) {
        super(0);
        this.f428800d = i16;
        this.f428801e = str;
        this.f428802f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return new c22.b(this.f428800d, this.f428801e, Long.valueOf(this.f428802f), null, 8, null);
    }
}
