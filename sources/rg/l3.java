package rg;

import java.util.regex.Pattern;

/* loaded from: classes14.dex */
public class l3 extends o3 {

    /* renamed from: c, reason: collision with root package name */
    public final String f345338c;

    /* renamed from: d, reason: collision with root package name */
    public final i3 f345339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(String pattern, i3 mapping) {
        super(mapping);
        kotlin.jvm.internal.o.g(pattern, "pattern");
        kotlin.jvm.internal.o.g(mapping, "mapping");
        this.f345338c = pattern;
        this.f345339d = mapping;
    }

    @Override // rg.o3
    public String a(String name, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        String pattern = this.f345338c;
        kotlin.jvm.internal.o.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        if (patternCompile.matcher(name).find()) {
            return this.f345339d.a(this, name);
        }
        return null;
    }
}
