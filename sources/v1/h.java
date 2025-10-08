package v1;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final h f377765d = new h();

    public h() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String acc = (String) obj;
        s element = (s) obj2;
        kotlin.jvm.internal.o.g(acc, "acc");
        kotlin.jvm.internal.o.g(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
