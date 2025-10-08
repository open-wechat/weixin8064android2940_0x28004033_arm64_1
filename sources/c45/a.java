package c45;

/* loaded from: classes7.dex */
public abstract class a extends b {
    @Override // c45.b
    public boolean a(int i16, boolean z16, boolean z17) {
        if (z17) {
            return i().contains(Integer.valueOf(i16));
        }
        return false;
    }

    @Override // c45.b
    public boolean b(int i16, boolean z16, boolean z17) {
        if (z17) {
            return j().contains(Integer.valueOf(i16));
        }
        return false;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }
}
