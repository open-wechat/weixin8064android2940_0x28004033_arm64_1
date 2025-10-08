package o35;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.q3;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f316431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f316432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f316433f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q3 f316434g;

    public u(RecyclerView recyclerView, c0 c0Var, h0 h0Var, q3 q3Var) {
        this.f316431d = recyclerView;
        this.f316432e = c0Var;
        this.f316433f = h0Var;
        this.f316434g = q3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakHashMap weakHashMap = o1.f235921a;
        RecyclerView recyclerView = this.f316431d;
        boolean zB = a1.b(recyclerView);
        c0 c0Var = this.f316432e;
        h0 h0Var = this.f316433f;
        q3 q3Var = this.f316434g;
        if (zB) {
            recyclerView.addOnAttachStateChangeListener(new t(recyclerView, c0Var, h0Var, q3Var));
            return;
        }
        c0Var.f292771d = true;
        Runnable runnable = (Runnable) h0Var.f292782d;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
        }
    }
}
