package ok;

/* loaded from: classes13.dex */
public abstract class n implements Runnable, Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f320323d;

    /* renamed from: e, reason: collision with root package name */
    public final int f320324e;

    /* renamed from: f, reason: collision with root package name */
    public long f320325f = System.currentTimeMillis();

    public n(String str, int i16) {
        this.f320323d = "";
        this.f320323d = str;
        this.f320324e = i16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        n nVar = (n) obj;
        int iAbs = (int) (Math.abs(System.currentTimeMillis() - this.f320325f) / 1000);
        int i16 = this.f320324e;
        if (iAbs > 0) {
            i16 += iAbs;
        }
        return nVar.f320324e - i16;
    }

    public void h() {
    }
}
