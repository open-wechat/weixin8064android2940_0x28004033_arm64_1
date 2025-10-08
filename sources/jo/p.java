package jo;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d */
    public int f281549d = 0;

    /* renamed from: e */
    public final /* synthetic */ int f281550e;

    public p(q qVar, int i16) {
        this.f281550e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f281549d;
        this.f281549d = i16 + 1;
        if (i16 >= this.f281550e) {
            throw new StackOverflowError("Just for test !!");
        }
        run();
    }
}
