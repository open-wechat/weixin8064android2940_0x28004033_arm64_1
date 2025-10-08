package f1;

import java.text.BreakIterator;

/* loaded from: classes12.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x3 f225376d = new x3();

    public x3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g1.p0 deleteIfSelectedOr = (g1.p0) obj;
        kotlin.jvm.internal.o.g(deleteIfSelectedOr, "$this$deleteIfSelectedOr");
        int iC = w2.m1.c(deleteIfSelectedOr.f234851f);
        String str = deleteIfSelectedOr.f234852g.f388478d;
        int iC2 = w2.m1.c(deleteIfSelectedOr.f234851f);
        kotlin.jvm.internal.o.g(str, "<this>");
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return new c3.b(iC - characterInstance.preceding(iC2), 0);
    }
}
