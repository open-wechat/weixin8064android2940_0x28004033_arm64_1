package ga2;

import kotlin.jvm.internal.o;
import wq4.th1;

/* loaded from: classes3.dex */
public class i implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public h f236970d;

    /* renamed from: e, reason: collision with root package name */
    public final th1 f236971e;

    public i(h inviteState, th1 contact) {
        o.g(inviteState, "inviteState");
        o.g(contact, "contact");
        this.f236970d = inviteState;
        this.f236971e = contact;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f236971e.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 4;
    }
}
