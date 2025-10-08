package com.tencent.matrix.resource;

import kotlin.jvm.internal.h0;
import oh5.f0;
import wk5.i0;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f34382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h0 h0Var) {
        super(1);
        this.f34382d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String line = (String) obj;
        kotlin.jvm.internal.o.g(line, "line");
        t.b("PostLog: ".concat(line));
        if (i0.w(line, "Leak Reference:", false) || i0.w(line, "Leak Not Found:", false)) {
            this.f34382d.f292782d = line;
        }
        return f0.f319900a;
    }
}
