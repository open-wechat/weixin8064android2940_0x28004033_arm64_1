package as2;

import java.io.StringWriter;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StringWriter f8994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(StringWriter stringWriter) {
        super(0);
        this.f8994d = stringWriter;
    }

    @Override // di5.a
    public Object invoke() {
        return wk5.i0.s("reason: ItemChange\n" + this.f8994d, ',', ';', false, 4, null);
    }
}
