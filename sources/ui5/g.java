package ui5;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ph5.c1;
import ph5.p0;
import qi5.w;
import yj5.b0;

/* loaded from: classes14.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final sj5.g f373298a = sj5.g.k(StateEvent.Name.MESSAGE);

    /* renamed from: b, reason: collision with root package name */
    public static final sj5.g f373299b = sj5.g.k("replaceWith");

    /* renamed from: c, reason: collision with root package name */
    public static final sj5.g f373300c = sj5.g.k(oa.b.LEVEL);

    /* renamed from: d, reason: collision with root package name */
    public static final sj5.g f373301d = sj5.g.k("expression");

    /* renamed from: e, reason: collision with root package name */
    public static final sj5.g f373302e = sj5.g.k("imports");

    public static c a(qi5.o oVar, String message, String replaceWith, String level, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            replaceWith = "";
        }
        if ((i16 & 4) != 0) {
            level = "WARNING";
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(replaceWith, "replaceWith");
        kotlin.jvm.internal.o.g(level, "level");
        return new o(oVar, w.f337543n, c1.j(new oh5.l(f373298a, new b0(message)), new oh5.l(f373299b, new yj5.a(new o(oVar, w.f337545p, c1.j(new oh5.l(f373301d, new b0(replaceWith)), new oh5.l(f373302e, new yj5.b(p0.f327427d, new f(oVar)))), false))), new oh5.l(f373300c, new yj5.k(sj5.b.l(w.f337544o), sj5.g.k(level)))), z16);
    }
}
