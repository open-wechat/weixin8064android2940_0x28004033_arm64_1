package xh3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fd;
import wq4.te0;

/* loaded from: classes10.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ te0 f423876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fd f423877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f423878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f423879g;

    public m(te0 te0Var, fd fdVar, Context context, ViewGroup viewGroup) {
        this.f423876d = te0Var;
        this.f423877e = fdVar;
        this.f423878f = context;
        this.f423879g = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        te0 te0Var = this.f423876d;
        long j16 = te0Var.f410700f - te0Var.f410699e;
        fd it = this.f423877e;
        kotlin.jvm.internal.o.f(it, "$it");
        kj3.t tVar = new kj3.t(it);
        tVar.i(j16);
        n nVar = n.f423880a;
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "fake story reshow the position item view", null);
        kj3.v vVar = new kj3.v(this.f423878f);
        this.f423879g.addView(vVar, new RelativeLayout.LayoutParams(-1, -1));
        vVar.R = tVar;
        vVar.setViewMatrix(tVar.f290590f);
        vVar.q(tVar.f290657g);
        vVar.c();
        vVar.I = kj3.e.f290627i;
    }
}
