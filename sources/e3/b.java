package e3;

import java.util.Locale;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f218078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f218078d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f218078d;
        Locale textLocale = cVar.f218079a.f218088c.getTextLocale();
        o.f(textLocale, "paragraphIntrinsics.textPaint.textLocale");
        return new y2.a(textLocale, cVar.f218082d.e());
    }
}
