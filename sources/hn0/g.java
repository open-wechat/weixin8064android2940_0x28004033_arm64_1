package hn0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f263393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f263394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, int i16, int i17) {
        super(0);
        this.f263393d = kVar;
        this.f263394e = i16;
        this.f263395f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f263393d;
        kVar.getClass();
        pm0.c cVar = kVar.f263403h;
        if (cVar != null) {
            cVar.t(this.f263394e, this.f263395f);
        }
        return f0.f319900a;
    }
}
