package dj5;

import oh5.f0;

/* loaded from: classes14.dex */
public class a implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b f212039d;

    public a(b bVar) {
        this.f212039d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d dVar = (ti5.d) obj;
        if (dVar == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
        }
        this.f212039d.f212040a.b(dVar);
        return f0.f319900a;
    }
}
