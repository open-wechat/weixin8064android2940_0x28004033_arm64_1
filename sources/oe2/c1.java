package oe2;

import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;

/* loaded from: classes2.dex */
public final class c1 extends a4 {
    /* JADX WARN: Illegal instructions before constructor call */
    public c1(q04 mediaObj, f40 type, String username, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            username = nt0.w1.s();
            kotlin.jvm.internal.o.f(username, "getUsernameFromUserInfo(...)");
        }
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        super(mediaObj, type, username);
    }

    @Override // oe2.a4, oe2.q3
    public String M() {
        String string = this.f318888e.getString(25);
        return string == null ? "" : string;
    }

    @Override // oe2.a4, oe2.q3
    public String getUrl() {
        String string = this.f318888e.getString(25);
        return string == null ? "" : string;
    }

    @Override // oe2.a4, oe2.q3
    public String i() {
        String string = this.f318888e.getString(26);
        return string == null ? "" : string;
    }

    @Override // oe2.a4, oe2.q3
    public String l() {
        String string = this.f318888e.getString(26);
        return string == null ? "" : string;
    }

    @Override // oe2.a4, sj0.c
    public String m() {
        return super.m() + "_cover_full_thumb";
    }
}
