package gu;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f255890d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj;
        kotlin.jvm.internal.o.g(contact, "contact");
        k kVar = k.f255954a;
        return Boolean.valueOf(!contact.z2());
    }
}
