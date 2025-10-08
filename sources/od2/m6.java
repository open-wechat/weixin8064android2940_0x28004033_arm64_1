package od2;

import wq4.rv1;

/* loaded from: classes.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f318386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(String str) {
        super(1);
        this.f318386d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rv1 it = (rv1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.getString(4), this.f318386d));
    }
}
