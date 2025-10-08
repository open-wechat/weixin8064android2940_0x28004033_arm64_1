package oe2;

import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f319164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(z3 z3Var) {
        super(0);
        this.f319164d = z3Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f319164d.f319171e;
        if (str == null) {
            str = "";
        }
        Pattern patternCompile = Pattern.compile("&?token=[^&]*");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
