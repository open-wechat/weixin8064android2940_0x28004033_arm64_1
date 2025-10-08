package xx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f428168d;

    public u(w wVar) {
        this.f428168d = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        r3 r3Var;
        w wVar = this.f428168d;
        t tVar = wVar.f428171b;
        if (tVar != null && (r3Var = ((s) tVar).f428165b) != null) {
            r3Var.dismiss();
        }
        t tVar2 = wVar.f428171b;
        if (tVar2 != null) {
            s sVar = (s) tVar2;
            WeakReference weakReference = sVar.f428167a;
            if (weakReference == null || (context = (Context) weakReference.get()) == null) {
                context = a3.f181960a;
            }
            sVar.f428165b = r3.g(context, sVar.f428166c, false, 0, null);
        }
    }
}
