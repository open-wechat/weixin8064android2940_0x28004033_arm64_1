package wn5;

/* loaded from: classes14.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f394037d;

    public f(g gVar) {
        this.f394037d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f394037d;
        int size = gVar.f394038d.size();
        int i16 = 0;
        if (size < gVar.f394039e) {
            int i17 = gVar.f394040f - size;
            while (i16 < i17) {
                gVar.f394038d.add(gVar.a());
                i16++;
            }
            return;
        }
        int i18 = gVar.f394040f;
        if (size > i18) {
            int i19 = size - i18;
            while (i16 < i19) {
                gVar.f394038d.poll();
                i16++;
            }
        }
    }
}
