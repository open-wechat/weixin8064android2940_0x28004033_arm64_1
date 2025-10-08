package vj4;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f383550a = new ArrayList();

    public final void a(p info) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = this.f383550a;
        if (arrayList.size() > 0) {
            info.f383549d = info.f383547b - ((p) arrayList.get(arrayList.size() - 1)).f383547b;
        }
        arrayList.add(info);
    }
}
