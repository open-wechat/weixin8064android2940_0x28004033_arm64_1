package va3;

import android.widget.ImageView;
import bv4.n0;

/* loaded from: classes3.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f380647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f380648e;

    public j0(String str, ImageView imageView) {
        this.f380647d = str;
        this.f380648e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d30.m0 m0Var = (d30.m0) n0.c(d30.m0.class);
        ((c30.i) m0Var).sa(this.f380647d, new i0(this.f380648e));
    }
}
