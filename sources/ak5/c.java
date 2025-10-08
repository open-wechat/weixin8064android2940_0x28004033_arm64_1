package ak5;

import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.o;
import ti5.l2;
import wi5.s1;

/* loaded from: classes14.dex */
public final /* synthetic */ class c extends l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f4101d = new c();

    public c() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "declaresDefaultValue";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return i0.a(l2.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "declaresDefaultValue()Z";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l2 p06 = (l2) obj;
        o.g(p06, "p0");
        return Boolean.valueOf(((s1) p06).s0());
    }
}
