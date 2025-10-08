package com.tencent.mm.plugin.finder.convert;

import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l0 implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ al2 f98233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f98234c;

    public l0(sf2.f1 f1Var, al2 al2Var, m0 m0Var) {
        this.f98232a = f1Var;
        this.f98233b = al2Var;
        this.f98234c = m0Var;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        ah0.v.V(new k0(str, this.f98232a, this.f98233b, this.f98234c));
    }
}
