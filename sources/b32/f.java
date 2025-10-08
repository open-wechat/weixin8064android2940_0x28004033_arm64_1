package b32;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11548d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16) {
        super(1);
        this.f11548d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s1 contact = (s1) obj;
        kotlin.jvm.internal.o.g(contact, "contact");
        contact.field_follow_Flag = this.f11548d;
        return contact;
    }
}
