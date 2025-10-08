package fj2;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229781e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, LinkedList linkedList) {
        super(1);
        this.f229780d = str;
        this.f229781e = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dj2.m it = (dj2.m) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = this.f229780d;
        boolean z16 = str == null || kotlin.jvm.internal.o.b(it.Z1, str);
        if (z16) {
            this.f229781e.add(it);
        }
        return Boolean.valueOf(z16);
    }
}
