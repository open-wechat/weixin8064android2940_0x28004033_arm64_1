package cj5;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final sj5.c f24257a = new sj5.c("javax.annotation.meta.TypeQualifierNickname");

    /* renamed from: b, reason: collision with root package name */
    public static final sj5.c f24258b = new sj5.c("javax.annotation.meta.TypeQualifier");

    /* renamed from: c, reason: collision with root package name */
    public static final sj5.c f24259c = new sj5.c("javax.annotation.meta.TypeQualifierDefault");

    /* renamed from: d, reason: collision with root package name */
    public static final sj5.c f24260d = new sj5.c("kotlin.annotations.jvm.UnderMigration");

    /* renamed from: e, reason: collision with root package name */
    public static final Map f24261e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f24262f;

    /* renamed from: g, reason: collision with root package name */
    public static final Set f24263g;

    static {
        c cVar = c.f24252g;
        c cVar2 = c.f24250e;
        c cVar3 = c.f24251f;
        List listI = ph5.c0.i(cVar, cVar2, cVar3, c.f24254i, c.f24253h);
        sj5.c cVar4 = q0.f24343c;
        kj5.n nVar = kj5.n.f290765f;
        Map mapJ = ph5.c1.j(new oh5.l(cVar4, new z(new kj5.o(nVar, false), listI, false)), new oh5.l(q0.f24346f, new z(new kj5.o(nVar, false), listI, false)));
        f24261e = mapJ;
        f24262f = ph5.c1.l(ph5.c1.j(new oh5.l(new sj5.c("javax.annotation.ParametersAreNullableByDefault"), new z(new kj5.o(kj5.n.f290764e, false), ph5.b0.c(cVar3), false, 4, null)), new oh5.l(new sj5.c("javax.annotation.ParametersAreNonnullByDefault"), new z(new kj5.o(nVar, false), ph5.b0.c(cVar3), false, 4, null))), mapJ);
        f24263g = ph5.z.y0(new sj5.c[]{q0.f24348h, q0.f24349i});
    }
}
