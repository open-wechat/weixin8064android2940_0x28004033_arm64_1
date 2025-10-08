package ej2;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f221790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var, String str) {
        super(0);
        this.f221790d = b0Var;
        this.f221791e = str;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        ah0.v.c0(this.f221790d.f221746d, new t(this.f221791e, linkedList));
        return linkedList;
    }
}
