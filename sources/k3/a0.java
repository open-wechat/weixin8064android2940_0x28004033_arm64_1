package k3;

import j1.a2;
import q2.y1;

/* loaded from: classes10.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1.s f285853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f285854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f285855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(s1.s sVar, String str, y1 y1Var) {
        super(1);
        this.f285853d = sVar;
        this.f285854e = str;
        this.f285855f = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new y(this.f285853d.d(this.f285854e, new z(this.f285855f)));
    }
}
