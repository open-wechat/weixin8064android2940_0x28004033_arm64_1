package as2;

import java.io.StringWriter;

/* loaded from: classes6.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StringWriter f9005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(StringWriter stringWriter) {
        super(0);
        this.f9005d = stringWriter;
    }

    @Override // di5.a
    public Object invoke() {
        return wk5.i0.s("reason: ItemClick\n" + this.f9005d, ',', ';', false, 4, null);
    }
}
