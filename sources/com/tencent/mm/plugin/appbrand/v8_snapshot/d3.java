package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f85447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f85448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(ICommLibReader iCommLibReader, String str, AtomicInteger atomicInteger) {
        super(1);
        this.f85446d = iCommLibReader;
        this.f85447e = str;
        this.f85448f = atomicInteger;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l3 it = (l3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f3 f3Var = f3.f85458d;
        String str = this.f85447e;
        k2 k2Var = k2.f85501a;
        ICommLibReader iCommLibReader = this.f85446d;
        f3Var.l(iCommLibReader, str, it, k2Var.f(iCommLibReader, it), new c3(this.f85448f, iCommLibReader));
        return oh5.f0.f319900a;
    }
}
