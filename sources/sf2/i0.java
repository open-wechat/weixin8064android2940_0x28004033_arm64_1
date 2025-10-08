package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes.dex */
public final class i0 implements c75.c, com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final FinderContact f355403d;

    public i0(FinderContact contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f355403d = contact;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355403d.getUsername() != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return i0.class.getName().hashCode();
    }
}
