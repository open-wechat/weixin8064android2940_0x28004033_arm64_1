package to2;

/* loaded from: classes9.dex */
public final class a2 extends d05.o0 {

    /* renamed from: e, reason: collision with root package name */
    public final rj0.f f366169e = new rj0.f(6);

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        rj.j jVar = this.f366169e.f346458a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        ((on0.f) jVar).c(-1);
    }
}
