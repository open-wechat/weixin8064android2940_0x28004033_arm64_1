package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.ly3;
import wq4.th1;

/* loaded from: classes3.dex */
public final class wf {

    /* renamed from: a, reason: collision with root package name */
    public final j10 f105111a;

    /* renamed from: b, reason: collision with root package name */
    public final int f105112b;

    /* renamed from: c, reason: collision with root package name */
    public ly3 f105113c;

    /* renamed from: d, reason: collision with root package name */
    public final String f105114d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.i2 f105115e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e3 f105116f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.h2 f105117g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m2 f105118h;

    /* renamed from: i, reason: collision with root package name */
    public kotlinx.coroutines.q2 f105119i;

    /* renamed from: j, reason: collision with root package name */
    public final th1 f105120j;

    public wf(j10 ability, int i16) {
        kotlin.jvm.internal.o.g(ability, "ability");
        this.f105111a = ability;
        this.f105112b = i16;
        this.f105114d = "FinderLiveKTVParser_" + hashCode();
        kotlinx.coroutines.flow.i2 i2VarA = kotlinx.coroutines.flow.h3.a(new ae2.t());
        this.f105115e = i2VarA;
        this.f105116f = i2VarA;
        kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(10, 0, null, 6, null);
        this.f105117g = h2VarB;
        this.f105118h = h2VarB;
        th1 th1Var = new th1();
        th1Var.set(0, new FinderContact());
        this.f105120j = th1Var;
    }

    public final void a(ae2.a0 a0Var) {
        kotlinx.coroutines.flow.i2 i2Var = this.f105115e;
        ae2.a0 a0Var2 = (ae2.a0) ((kotlinx.coroutines.flow.g3) i2Var).getValue();
        if (a0Var2 == null) {
            ((kotlinx.coroutines.flow.g3) i2Var).i(a0Var);
        } else {
            if (a0Var2.getClass() != a0Var.getClass()) {
                ((kotlinx.coroutines.flow.g3) i2Var).i(a0Var);
                return;
            }
            if (a0Var.a(a0Var2)) {
                ((kotlinx.coroutines.flow.g3) i2Var).i(a0Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.wf.b(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
