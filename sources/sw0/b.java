package sw0;

import java.util.List;
import tw0.p;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f359380a;

    public b(a aVar) {
        this.f359380a = aVar;
    }

    public final void a(String bizUsername, List toSaveList, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(toSaveList, "toSaveList");
        a aVar = this.f359380a;
        if (aVar == null) {
            return;
        }
        o.f359407a.b(aVar, new p(bizUsername, toSaveList, z16, z17, z18, aVar, null, 64, null));
    }
}
