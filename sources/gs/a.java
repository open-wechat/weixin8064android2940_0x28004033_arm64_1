package gs;

/* loaded from: classes7.dex */
public abstract class a {
    public static final bn4.a a(ym4.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        Object tagValue = jVar.getTagValue("appattach");
        if (tagValue instanceof bn4.a) {
            return (bn4.a) tagValue;
        }
        return null;
    }

    public static final ym4.j b(qn4.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<this>");
        Object tagValue = aVar.getTagValue("appmsg");
        if (tagValue instanceof ym4.j) {
            return (ym4.j) tagValue;
        }
        return null;
    }
}
