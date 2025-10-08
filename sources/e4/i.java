package e4;

/* loaded from: classes12.dex */
public abstract class i implements f {

    /* renamed from: a, reason: collision with root package name */
    public final h f218378a;

    public i(h hVar) {
        this.f218378a = hVar;
    }

    public abstract boolean a();

    public boolean b(CharSequence charSequence, int i16, int i17) {
        if (charSequence == null || i16 < 0 || i17 < 0 || charSequence.length() - i17 < i16) {
            throw new IllegalArgumentException();
        }
        h hVar = this.f218378a;
        if (hVar == null) {
            return a();
        }
        int iA = hVar.a(charSequence, i16, i17);
        if (iA == 0) {
            return true;
        }
        if (iA != 1) {
            return a();
        }
        return false;
    }
}
