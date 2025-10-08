package fl0;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f231121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Object[] objArr) {
        super(0);
        this.f231121d = objArr;
    }

    @Override // di5.a
    public Object invoke() {
        String string = Arrays.toString(this.f231121d);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return "#onTransactStarted: ".concat(string);
    }
}
