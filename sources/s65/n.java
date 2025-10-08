package s65;

/* loaded from: classes13.dex */
public class n implements x65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f352563a;

    public n(h hVar) {
        this.f352563a = hVar;
    }

    @Override // x65.f
    public void a(int i16) {
        h hVar = this.f352563a;
        if (hVar.f352473u.getCurMode() != 3) {
            hVar.f352472t.setTextColor(i16);
        } else {
            hVar.f352473u.setTag(Integer.valueOf(i16));
            hVar.f352472t.setTextBackground(i16);
        }
    }
}
