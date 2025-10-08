package st1;

import android.util.Range;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class i extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f358892e;

    /* renamed from: f, reason: collision with root package name */
    public final String f358893f;

    /* renamed from: g, reason: collision with root package name */
    public Range f358894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String inputPath, String outputPath) {
        super(inputPath, outputPath);
        o.g(inputPath, "inputPath");
        o.g(outputPath, "outputPath");
        this.f358892e = inputPath;
        this.f358893f = outputPath;
        this.f358894g = new Range(0, 0);
    }

    @Override // st1.a
    public boolean a() {
        if (!super.a()) {
            return false;
        }
        int iIntValue = ((Number) this.f358894g.getUpper()).intValue();
        Object lower = this.f358894g.getLower();
        o.f(lower, "getLower(...)");
        return iIntValue - ((Number) lower).intValue() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // st1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: st1.i.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
