package s63;

import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f352258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352259e;

    public b(int i16, String str) {
        this.f352258d = i16;
        this.f352259e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = d.f352262c;
        while (true) {
            int i17 = this.f352258d;
            if (i16 >= i17) {
                d.f352262c = Math.max(i17, 0);
                return;
            }
            r6 r6Var = new r6(String.format("%s/tempvideo%s.mp4", this.f352259e, Integer.valueOf(i16)));
            if (r6Var.m()) {
                r6Var.l();
            }
            r6 r6Var2 = new r6(r6Var.o() + ".remux");
            if (r6Var2.m()) {
                r6Var2.l();
            }
            r6 r6Var3 = new r6(r6Var.n() + ".thumb");
            if (r6Var3.m()) {
                r6Var3.l();
            }
            i16++;
        }
    }
}
