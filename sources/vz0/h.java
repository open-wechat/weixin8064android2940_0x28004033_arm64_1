package vz0;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f387241d;

    /* renamed from: e */
    public final /* synthetic */ j f387242e;

    public h(j jVar, int i16) {
        this.f387242e = jVar;
        this.f387241d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f387242e;
        r3 r3Var = jVar.f387248f;
        if (r3Var != null) {
            r3Var.setMessage(jVar.f387247e.getString(R.string.vy) + this.f387241d + "%");
        }
    }
}
