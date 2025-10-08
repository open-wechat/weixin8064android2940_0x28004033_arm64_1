package vn;

import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f384908d = new r1();

    public r1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Pattern patternCompile = Pattern.compile(":", 0);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        return patternCompile;
    }
}
