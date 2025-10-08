package com.tencent.mm.plugin.finder.storage;

import java.util.regex.Pattern;
import wq4.t04;

/* loaded from: classes.dex */
public final class rh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final rh f120346d = new rh();

    public rh() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        t04 t04VarE = fVar.e();
        int integer = fVar.e().getInteger(17);
        Pattern pattern = ah0.v.f3296a;
        t04VarE.set(17, Integer.valueOf(integer & (-9)));
        bVar.B0(fVar, q12.j.f332241w);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Boolean bool = Boolean.TRUE;
        k32.b bVar2 = k32.b.f285982e;
        bVar2.getClass();
        k32.u0.r(bVar2, kotlin.jvm.internal.o.b(bool, bool) ? "remove_allow_accept_phone" : "", null, false, false, null, null, 60, null);
        return oh5.f0.f319900a;
    }
}
