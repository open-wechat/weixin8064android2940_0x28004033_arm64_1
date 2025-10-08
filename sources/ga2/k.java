package ga2;

import xd2.p;

/* loaded from: classes3.dex */
public class k implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final p f236972d;

    public k(p pVar) {
        this.f236972d = pVar;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f236972d != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
