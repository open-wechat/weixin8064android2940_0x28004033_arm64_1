package r33;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String authKey) {
        super(authKey);
        o.g(authKey, "authKey");
    }

    @Override // l23.c0
    public String f() {
        return "webTransfer";
    }

    @Override // r33.c
    public int t() {
        return 4;
    }
}
