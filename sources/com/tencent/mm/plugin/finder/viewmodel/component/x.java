package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;

/* loaded from: classes2.dex */
public final class x implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final FinderContact f128233d;

    /* renamed from: e, reason: collision with root package name */
    public final String f128234e;

    /* renamed from: f, reason: collision with root package name */
    public final List f128235f;

    public x(FinderContact contact, String friend_follow_count_text, List objects) {
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(friend_follow_count_text, "friend_follow_count_text");
        kotlin.jvm.internal.o.g(objects, "objects");
        this.f128233d = contact;
        this.f128234e = friend_follow_count_text;
        this.f128235f = objects;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof x)) {
            return 0;
        }
        String username = this.f128233d.getUsername();
        int iHashCode = username != null ? username.hashCode() : 0;
        String username2 = ((x) obj).f128233d.getUsername();
        return kotlin.jvm.internal.o.i(iHashCode, username2 != null ? username2.hashCode() : 0);
    }

    @Override // c75.c
    public long getItemId() {
        return this.f128233d.getUsername() != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
