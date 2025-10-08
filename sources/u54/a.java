package u54;

import b64.f;
import e64.n1;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final n1 f370156d;

    /* renamed from: e, reason: collision with root package name */
    public final f f370157e;

    /* renamed from: f, reason: collision with root package name */
    public String f370158f;

    /* renamed from: g, reason: collision with root package name */
    public String f370159g;

    public a(n1 history) {
        o.g(history, "history");
        this.f370156d = history;
        this.f370157e = b.a(history);
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
