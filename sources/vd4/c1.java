package vd4;

/* loaded from: classes13.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f381001d = new c1();

    public c1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String tag = (String) obj;
        Runnable task = (Runnable) obj2;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(task, "task");
        hd4.c cVarL = yc4.v.fa().l(tag);
        if (cVarL == null) {
            return null;
        }
        cVarL.b(task);
        return oh5.f0.f319900a;
    }
}
