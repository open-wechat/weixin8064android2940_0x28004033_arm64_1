package uj1;

import nt0.y7;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f373413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f373414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xj1.a f373415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(y7 y7Var, String str, xj1.a aVar) {
        super(0);
        this.f373413d = y7Var;
        this.f373414e = str;
        this.f373415f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        y7 y7Var = this.f373413d;
        if (y7Var != null) {
            y7Var.a(this.f373414e, this.f373415f != null);
        }
        return f0.f319900a;
    }
}
