package bd2;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f14485d;

    public o(q qVar) {
        this.f14485d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f14485d;
        Context context = qVar.c().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i42.a aVar = new i42.a(context);
        aVar.f7684a = qVar.f14496j;
        RecyclerView.LayoutManager layoutManager = qVar.c().getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(aVar);
        }
    }
}
