package wt0;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f417050d;

    /* renamed from: e */
    public final /* synthetic */ c0 f417051e;

    public z(c0 c0Var, Bitmap bitmap) {
        this.f417051e = c0Var;
        this.f417050d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f417051e;
        Bitmap bitmap = this.f417050d;
        if (bitmap != null) {
            c0Var.getClass();
            if (!bitmap.isRecycled()) {
                c0Var.g(bitmap);
                return;
            }
        }
        b bVar = c0Var.f417008g;
        u uVar = (u) ((ConcurrentHashMap) bVar.f416995b).remove(c0Var.f417012n + c0Var.e());
        if (uVar != null) {
            uVar.b();
            ((ConcurrentHashMap) bVar.f416994a).remove(uVar);
        }
    }
}
