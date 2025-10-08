package sf2;

/* loaded from: classes2.dex */
public final class t1 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final b32.s1 f355602d;

    public t1(b32.s1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f355602d = contact;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return t1.class.getName().hashCode();
    }
}
