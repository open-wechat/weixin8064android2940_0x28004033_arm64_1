package u22;

import c75.c;
import kotlin.jvm.internal.o;
import wq4.qa6;

/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: d, reason: collision with root package name */
    public final qa6 f369185d;

    /* renamed from: e, reason: collision with root package name */
    public final a f369186e;

    public b(qa6 tab, a commonInfo) {
        o.g(tab, "tab");
        o.g(commonInfo, "commonInfo");
        this.f369185d = tab;
        this.f369186e = commonInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f369185d.getInteger(1);
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
