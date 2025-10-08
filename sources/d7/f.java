package d7;

/* loaded from: classes15.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public int f208466a;

    /* renamed from: b, reason: collision with root package name */
    public e[] f208467b;

    public f(i iVar) {
    }

    public int a() {
        int i16 = 0;
        for (e eVar : this.f208467b) {
            int i17 = eVar.f208459a;
            if (i17 == 4096) {
                i16 += (((d) eVar).f208457h * 3) + 8;
            } else if (i17 == 4097) {
                i16 += 7;
            }
        }
        return i16 + 3;
    }
}
