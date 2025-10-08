package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e1 f92531d = new e1();

    public e1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ut1.t it = (ut1.t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ut1.v vVar = ut1.v.f375628a;
        ut1.x xVar = it.f375619b;
        if (kotlin.jvm.internal.o.b(xVar, vVar)) {
            return "1";
        }
        if (kotlin.jvm.internal.o.b(xVar, ut1.u.f375627a)) {
            return "2";
        }
        if (kotlin.jvm.internal.o.b(xVar, ut1.w.f375629a)) {
            return "3";
        }
        throw new oh5.j();
    }
}
