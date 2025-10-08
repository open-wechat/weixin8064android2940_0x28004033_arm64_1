package jc2;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class i extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f279105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16) {
        super(1);
        this.f279105d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d it = (d) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.f279099a == this.f279105d);
    }
}
