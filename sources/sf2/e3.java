package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import nt0.kc;
import wq4.y72;

/* loaded from: classes2.dex */
public final class e3 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final y72 f355329d;

    /* renamed from: e, reason: collision with root package name */
    public p42.h f355330e;

    public e3(y72 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f355329d = contact;
    }

    public final boolean a() {
        return this.f355329d.f414974g * ((long) 1000) < kc.c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        FinderContact finderContact;
        String username;
        String username2;
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof e3) || (finderContact = ((e3) obj).f355329d.f414971d) == null || (username = finderContact.getUsername()) == null) {
            return -1;
        }
        FinderContact finderContact2 = this.f355329d.f414971d;
        if (finderContact2 == null || (username2 = finderContact2.getUsername()) == null) {
            username2 = "";
        }
        return username.compareTo(username2);
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return e3.class.getName().hashCode();
    }
}
