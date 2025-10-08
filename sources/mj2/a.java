package mj2;

import kotlin.jvm.internal.o;
import y42.l0;

/* loaded from: classes2.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f305602d;

    public a(l0 finderJumpInfo) {
        o.g(finderJumpInfo, "finderJumpInfo");
        this.f305602d = finderJumpInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
