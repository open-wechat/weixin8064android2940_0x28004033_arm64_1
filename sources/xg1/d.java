package xg1;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes5.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f423383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str) {
        super(1);
        this.f423383d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b it = (b) obj;
        o.g(it, "it");
        return Boolean.valueOf(o.b(it.f423375a, this.f423383d));
    }
}
