package df4;

/* loaded from: classes6.dex */
public final class m0 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f211009a;

    public m0(n0 n0Var) {
        this.f211009a = n0Var;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        this.f211009a.f211025d.postValue(Boolean.FALSE);
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        this.f211009a.f211025d.postValue((Boolean) obj);
    }
}
