package fj5;

import jj5.w;

/* loaded from: classes14.dex */
public abstract class c {
    public static l a(l lVar, ti5.i containingDeclaration, w wVar, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            wVar = null;
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        return new l(lVar.f229900a, wVar != null ? new n(lVar, containingDeclaration, wVar, i16) : lVar.f229901b, oh5.h.b(oh5.i.f319905f, new a(lVar, containingDeclaration)));
    }

    public static final l b(l lVar, ui5.k additionalAnnotations) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return lVar;
        }
        return new l(lVar.f229900a, lVar.f229901b, oh5.h.b(oh5.i.f319905f, new b(lVar, additionalAnnotations)));
    }
}
