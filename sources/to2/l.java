package to2;

import java.util.HashSet;

/* loaded from: classes2.dex */
public final class l extends d05.o0 {

    /* renamed from: e, reason: collision with root package name */
    public HashSet f366272e;

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        HashSet hashSet = this.f366272e;
        if (hashSet != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCgiEndVM", "clear extInfo!", null);
            hashSet.clear();
        }
    }
}
