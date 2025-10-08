package vi0;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f382044a;

    /* renamed from: b, reason: collision with root package name */
    public final List f382045b;

    /* renamed from: c, reason: collision with root package name */
    public final String f382046c;

    public k(boolean z16, List resourceDataSet, String defaultItem, String femaleDefaultItem, String maleDefaultItem, String opaqueResourcesPath, List badges) {
        kotlin.jvm.internal.o.g(resourceDataSet, "resourceDataSet");
        kotlin.jvm.internal.o.g(defaultItem, "defaultItem");
        kotlin.jvm.internal.o.g(femaleDefaultItem, "femaleDefaultItem");
        kotlin.jvm.internal.o.g(maleDefaultItem, "maleDefaultItem");
        kotlin.jvm.internal.o.g(opaqueResourcesPath, "opaqueResourcesPath");
        kotlin.jvm.internal.o.g(badges, "badges");
        this.f382044a = z16;
        this.f382045b = resourceDataSet;
        this.f382046c = opaqueResourcesPath;
    }

    public final h a(int i16) {
        Object next;
        String str = i16 != 0 ? i16 != 1 ? i16 != 2 ? "off" : "high" : oa.b.MEDIUM : "low";
        Iterator it = this.f382045b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((h) next).f381990a, str)) {
                break;
            }
        }
        return (h) next;
    }
}
