package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f99747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f99747d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.f0 f0Var = this.f99747d;
        if (f0Var.f292775d < 0) {
            Iterator it = nt0.e2.f(3).entrySet().iterator();
            int i16 = 0;
            while (it.hasNext()) {
                if (nt0.e2.a((String) ((Map.Entry) it.next()).getKey(), "") == 1) {
                    i16++;
                }
            }
            f0Var.f292775d = i16;
        }
        return Integer.valueOf(f0Var.f292775d);
    }
}
