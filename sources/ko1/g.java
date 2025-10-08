package ko1;

import java.util.HashSet;

/* loaded from: classes10.dex */
public final class g implements j65.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashSet f292011a;

    public g(HashSet hashSet) {
        this.f292011a = hashSet;
    }

    @Override // j65.d
    public boolean b(Object obj) {
        xl1.h hVar = (xl1.h) obj;
        if (!this.f292011a.contains(Long.valueOf(hVar.field_msgId))) {
            return false;
        }
        hVar.field_flags |= 1;
        return false;
    }
}
