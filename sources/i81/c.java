package i81;

import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import j81.i;
import java.util.Vector;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f268259d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f268260e;

    /* renamed from: f */
    public final /* synthetic */ a f268261f;

    public c(a aVar, j0 j0Var, Runnable runnable) {
        this.f268261f = aVar;
        this.f268259d = j0Var;
        this.f268260e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f268261f;
        Surface surface = aVar.f268247g;
        Runnable runnable = this.f268260e;
        if (surface == null) {
            j0 j0Var = this.f268259d;
            if ((j0Var instanceof j81.g) || (j0Var instanceof i)) {
                ((Vector) aVar.f268250m).add(runnable);
                return;
            }
        }
        runnable.run();
    }
}
