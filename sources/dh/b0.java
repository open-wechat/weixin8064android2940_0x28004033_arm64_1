package dh;

import java.util.Objects;

/* loaded from: classes11.dex */
public final class b0 extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211311a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211312b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f211313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String methodName, String str, Integer num) {
        super(methodName, str);
        kotlin.jvm.internal.o.g(methodName, "methodName");
        this.f211311a = methodName;
        this.f211312b = str;
        this.f211313c = num;
    }

    @Override // dh.d0
    public String a() {
        return this.f211312b;
    }

    @Override // dh.d0
    public String b() {
        return this.f211311a;
    }

    @Override // dh.d0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.batterycanary.utils.CallStackSampler.StackAnalyzer.StackElement.JavaElement");
            }
            if (kotlin.jvm.internal.o.b(this.f211313c, ((b0) obj).f211313c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f211311a, this.f211312b, this.f211313c);
    }

    public String toString() {
        return this.f211311a + '(' + this.f211312b + ':' + this.f211313c + ')';
    }
}
