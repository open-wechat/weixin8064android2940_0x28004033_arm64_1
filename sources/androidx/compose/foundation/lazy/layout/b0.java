package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class b0 implements d {

    /* renamed from: a, reason: collision with root package name */
    public final List f6068a;

    /* renamed from: b, reason: collision with root package name */
    public final List f6069b;

    /* renamed from: c, reason: collision with root package name */
    public int f6070c;

    public b0() {
        ArrayList arrayList = new ArrayList();
        this.f6068a = arrayList;
        this.f6069b = arrayList;
    }

    public final void a(int i16, Object obj) {
        if (i16 == 0) {
            return;
        }
        c cVar = new c(this.f6070c, i16, obj);
        this.f6070c += i16;
        ((ArrayList) this.f6068a).add(cVar);
    }
}
