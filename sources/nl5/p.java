package nl5;

/* loaded from: classes11.dex */
public class p extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312702f = 0;

    public p() {
        this.f312700e = 282;
    }

    @Override // nl5.m0
    public Boolean h() {
        int i16 = this.f312698c;
        if (i16 < 5) {
            return Boolean.FALSE;
        }
        int i17 = this.f312699d[8] & 255;
        if (i16 < i17 + 5) {
            return Boolean.FALSE;
        }
        this.f312702f = i17;
        return Boolean.TRUE;
    }
}
