package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;

/* loaded from: classes7.dex */
public final class b3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c3 f356171d;

    /* renamed from: e */
    public final /* synthetic */ SelectContactUI f356172e;

    public b3(c3 c3Var, SelectContactUI selectContactUI) {
        this.f356171d = c3Var;
        this.f356172e = selectContactUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        d3 d3Var;
        while (!this.f356171d.f356188e) {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
            if (this.f356171d.f356188e) {
                return;
            }
            String str = this.f356171d.f356187d;
            if (!(str.length() == 0) && (d3Var = this.f356172e.f87442u) != null) {
                d3Var.s(str, SelectContactUI.f87428y, false);
            }
        }
    }
}
