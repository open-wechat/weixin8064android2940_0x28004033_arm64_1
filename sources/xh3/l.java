package xh3;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fd;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f423873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f423874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f423875f;

    public l(Context context, ViewGroup viewGroup, fd fdVar) {
        this.f423873d = context;
        this.f423874e = viewGroup;
        this.f423875f = fdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = n.f423880a;
        fd it = this.f423875f;
        kotlin.jvm.internal.o.f(it, "$it");
        kj3.a0 a0Var = new kj3.a0(it);
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "fake story reshow the text item view", null);
        if (!TextUtils.isEmpty(a0Var.f290591g)) {
            kj3.c0 c0Var = new kj3.c0(this.f423873d);
            this.f423874e.addView(c0Var, new RelativeLayout.LayoutParams(-1, -1));
            c0Var.setText(a0Var);
            c0Var.setViewMatrix(a0Var.f290590f);
            c0Var.setSourceDataType(kj3.e.f290626h);
        }
    }
}
