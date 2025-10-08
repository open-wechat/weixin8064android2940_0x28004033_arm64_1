package com.tencent.luggage.sdk.processes;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f29185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f29187f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LuggageServiceType f29188g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, String str, w wVar, LuggageServiceType luggageServiceType) {
        super(0);
        this.f29185d = rVar;
        this.f29186e = str;
        this.f29187f = wVar;
        this.f29188g = luggageServiceType;
    }

    @Override // di5.a
    public Object invoke() {
        return new oh5.l(x.f29215d, this.f29185d.m(this.f29186e, this.f29187f, this.f29188g));
    }
}
