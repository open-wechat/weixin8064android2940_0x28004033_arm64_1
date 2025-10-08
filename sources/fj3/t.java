package fj3;

import oh5.f0;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f229817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f229818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229819f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, float f16, String str) {
        super(1);
        this.f229817d = uVar;
        this.f229818e = f16;
        this.f229819f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gj3.c it = (gj3.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.f(this.f229817d, this.f229818e, this.f229819f);
        return f0.f319900a;
    }
}
