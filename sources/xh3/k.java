package xh3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fd;

/* loaded from: classes10.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f423870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f423871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f423872f;

    public k(Context context, ViewGroup viewGroup, fd fdVar) {
        this.f423870d = context;
        this.f423871e = viewGroup;
        this.f423872f = fdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = n.f423880a;
        fd it = this.f423872f;
        kotlin.jvm.internal.o.f(it, "$it");
        kj3.s sVar = new kj3.s(it);
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "fake story reshow the position item view", null);
        kj3.z zVar = new kj3.z(this.f423870d);
        this.f423871e.addView(zVar, new RelativeLayout.LayoutParams(-1, -1));
        zVar.d(sVar);
    }
}
