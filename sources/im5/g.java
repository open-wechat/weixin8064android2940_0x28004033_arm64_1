package im5;

/* loaded from: classes15.dex */
public class g extends d {
    public g(b bVar) {
        super(null);
    }

    @Override // im5.d
    public int a() {
        return 0;
    }

    @Override // im5.d
    public boolean b() {
        return false;
    }

    @Override // im5.d
    public int c(byte[] bArr, int i16, int i17) {
        if (i17 == 0) {
            return 0;
        }
        throw new IllegalStateException("Cannot read in this state");
    }

    @Override // im5.d
    public j d() {
        return j.INITIAL;
    }
}
