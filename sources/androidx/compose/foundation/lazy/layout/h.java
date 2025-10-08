package androidx.compose.foundation.lazy.layout;

import j1.a2;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f6079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(1);
        this.f6079d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new g(this.f6079d);
    }
}
