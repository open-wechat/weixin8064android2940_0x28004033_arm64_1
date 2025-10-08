package vk2;

import sf2.j5;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final w f383913d = new w();

    public w() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        j5 item = (j5) obj2;
        kotlin.jvm.internal.o.g(item, "item");
        if (item instanceof qd2.m0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.Z.add(Long.valueOf(((qd2.m0) item).f335607w));
        } else if (item instanceof qd2.h0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.Z.add(Long.valueOf(((qd2.h0) item).f335587w));
        }
        return oh5.f0.f319900a;
    }
}
