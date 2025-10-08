package wt0;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f417001d;

    /* renamed from: e */
    public final /* synthetic */ u f417002e;

    /* renamed from: f */
    public final /* synthetic */ c0 f417003f;

    /* renamed from: g */
    public final /* synthetic */ b f417004g;

    public c(b bVar, String str, u uVar, String str2, c0 c0Var) {
        this.f417004g = bVar;
        this.f417001d = str;
        this.f417002e = uVar;
        this.f417003f = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f417004g;
        Bitmap bitmapA = ((n) bVar.f416998e).a(this.f417001d);
        if (bitmapA == null || bitmapA.isRecycled()) {
            bitmapA = null;
        }
        u uVar = this.f417002e;
        if (bitmapA != null) {
            uVar.onBitmapLoaded(bitmapA);
            return;
        }
        c0 c0Var = this.f417003f;
        String str = c0Var.f417012n + c0Var.e();
        ((ConcurrentHashMap) bVar.f416994a).put(uVar, str);
        ((ConcurrentHashMap) bVar.f416995b).put(str, uVar);
        uVar.d();
        c0Var.f417008g.f416997d.f417039a.post(new y(c0Var));
    }
}
