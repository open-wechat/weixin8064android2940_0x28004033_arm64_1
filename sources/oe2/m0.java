package oe2;

import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;

/* loaded from: classes2.dex */
public final class m0 extends l1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public m0(q04 mediaObj, f40 type, String str, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            str = nt0.w1.s();
            kotlin.jvm.internal.o.f(str, "getUsernameFromUserInfo(...)");
        }
        String username = str;
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        super(mediaObj, type, username, null, 8, null);
    }

    @Override // oe2.l1, sj0.c
    public String m() {
        return super.m() + "_blur";
    }
}
