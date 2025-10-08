package sf2;

import pp2.xa;

/* loaded from: classes9.dex */
public final class w5 extends d05.e {

    /* renamed from: d, reason: collision with root package name */
    public final String f355647d;

    /* renamed from: e, reason: collision with root package name */
    public xa f355648e;

    public w5(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f355647d = username;
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        kotlinx.coroutines.y0.d(getLifecycleScope(), this + " onCleared.", null, 2, null);
        kotlinx.coroutines.y0.d(getMainScope(), this + " onCleared.", null, 2, null);
        this.f355648e = null;
    }
}
