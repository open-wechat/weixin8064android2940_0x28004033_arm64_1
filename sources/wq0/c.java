package wq0;

import kotlin.jvm.internal.i;
import oh5.j;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f394268a;

    public c(int i16, int i17, i iVar) {
        this.f394268a = (i17 & 1) != 0 ? 131 : i16;
    }

    public final int a(int i16) {
        boolean z16 = i16 < 100;
        if (z16) {
            return i16;
        }
        if (z16) {
            throw new j();
        }
        return ((i16 - 100) * 10) + 100;
    }
}
