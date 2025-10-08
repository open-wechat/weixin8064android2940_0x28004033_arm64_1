package b3;

import android.graphics.Typeface;

/* loaded from: classes12.dex */
public final class z implements y {
    @Override // b3.y
    public Typeface a(r fontWeight, int i16) {
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        return c(null, fontWeight, i16);
    }

    @Override // b3.y
    public Typeface b(s name, r fontWeight, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        return c(name.f11488b, fontWeight, i16);
    }

    public final Typeface c(String str, r rVar, int i16) {
        if (i16 == 0) {
            r rVar2 = r.f11480e;
            if (kotlin.jvm.internal.o.b(rVar, r.f11484i)) {
                if (str == null || str.length() == 0) {
                    Typeface DEFAULT = Typeface.DEFAULT;
                    kotlin.jvm.internal.o.f(DEFAULT, "DEFAULT");
                    return DEFAULT;
                }
            }
        }
        Typeface typefaceCreate = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), rVar.f11487d, i16 == 1);
        kotlin.jvm.internal.o.f(typefaceCreate, "create(\n            fami\u2026ontStyle.Italic\n        )");
        return typefaceCreate;
    }
}
