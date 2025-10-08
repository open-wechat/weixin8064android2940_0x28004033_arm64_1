package is0;

import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f272295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f272296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, long j16) {
        super(0);
        this.f272295d = str;
        this.f272296e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return new j(this.f272295d, this.f272296e);
    }
}
