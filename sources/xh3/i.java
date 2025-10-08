package xh3;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fd;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f423864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f423865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f423866f;

    public i(Context context, ViewGroup viewGroup, fd fdVar) {
        this.f423864d = context;
        this.f423865e = viewGroup;
        this.f423866f = fdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = n.f423880a;
        fd it = this.f423866f;
        kotlin.jvm.internal.o.f(it, "$it");
        kj3.a0 a0Var = new kj3.a0(it);
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "fake story reshow the text item view", null);
        if (!TextUtils.isEmpty(a0Var.f290591g)) {
            kj3.b0 b0Var = new kj3.b0(this.f423864d);
            this.f423865e.addView(b0Var, new RelativeLayout.LayoutParams(-1, -1));
            b0Var.k(a0Var);
        }
    }
}
