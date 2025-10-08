package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.l0;

/* loaded from: classes12.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f293303a = new l0("UNLOCK_FAIL");

    /* renamed from: b, reason: collision with root package name */
    public static final l0 f293304b;

    /* renamed from: c, reason: collision with root package name */
    public static final l0 f293305c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f293306d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f293307e;

    static {
        l0 l0Var = new l0("LOCKED");
        f293304b = l0Var;
        l0 l0Var2 = new l0("UNLOCKED");
        f293305c = l0Var2;
        f293306d = new b(l0Var);
        f293307e = new b(l0Var2);
    }

    public static d a(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return new k(z16);
    }
}
