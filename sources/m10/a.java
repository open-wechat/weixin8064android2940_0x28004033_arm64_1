package m10;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f301926d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f301927e;

    public a(String userName, boolean z16) {
        o.g(userName, "userName");
        this.f301926d = userName;
        this.f301927e = z16;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f301926d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
