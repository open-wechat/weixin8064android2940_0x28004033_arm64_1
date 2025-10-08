package fj2;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f229782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(g0 g0Var, String str) {
        super(0);
        this.f229782d = g0Var;
        this.f229783e = str;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        ah0.v.c0(this.f229782d.f229740e, new u(this.f229783e, linkedList));
        return linkedList;
    }
}
