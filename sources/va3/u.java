package va3;

import android.widget.ImageView;
import bv4.n0;

/* loaded from: classes3.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f380684d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f380685e;

    public u(String str, ImageView imageView) {
        this.f380684d = str;
        this.f380685e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d30.m0 m0Var = (d30.m0) n0.c(d30.m0.class);
        ((c30.i) m0Var).sa(this.f380684d, new t(this.f380685e));
    }
}
