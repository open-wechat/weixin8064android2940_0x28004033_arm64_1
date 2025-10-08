package com.tencent.mm.ui.chatting.component;

/* loaded from: classes13.dex */
public final class ii extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f187549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ji f187550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f187551f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f187552g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f187553h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f187554i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(kotlin.jvm.internal.c0 c0Var, ji jiVar, nx4.c cVar, long j16, long j17, String str) {
        super(1);
        this.f187549d = c0Var;
        this.f187550e = jiVar;
        this.f187551f = cVar;
        this.f187552g = j16;
        this.f187553h = j17;
        this.f187554i = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ha4.k newState = (ha4.k) obj;
        kotlin.jvm.internal.o.g(newState, "newState");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "trans state to " + newState, null);
        if (newState == ha4.k.f260319g) {
            kotlin.jvm.internal.c0 c0Var = this.f187549d;
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                fw0.h.a(this.f187550e.f187618h, false, false, 3, null);
                ah0.v.V(new hi(this.f187550e, this.f187551f, this.f187552g, this.f187553h, this.f187554i));
            }
        }
        return oh5.f0.f319900a;
    }
}
