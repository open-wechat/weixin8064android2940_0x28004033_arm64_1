package rg;

import java.util.regex.Pattern;

/* loaded from: classes14.dex */
public final class h3 extends i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final h3 f345305a = new h3();

    @Override // rg.i3
    public String a(o3 rule, String input) {
        kotlin.jvm.internal.o.g(rule, "rule");
        kotlin.jvm.internal.o.g(input, "input");
        if (rule instanceof m3) {
            return ((m3) rule).f345349c + '?';
        }
        if (rule instanceof k3) {
            return "?" + ((k3) rule).f345323c;
        }
        if (!(rule instanceof n3)) {
            return null;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("?");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
