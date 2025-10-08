package n12;

import c75.c;
import kotlin.jvm.internal.o;
import q12.b;
import wq4.xb5;

/* loaded from: classes2.dex */
public final class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final b f308193d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f308194e;

    /* renamed from: f, reason: collision with root package name */
    public xb5 f308195f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f308196g;

    public a(b account, boolean z16) {
        o.g(account, "account");
        this.f308193d = account;
        this.f308194e = z16;
        this.f308196g = true;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return a.class.getName().hashCode();
    }
}
