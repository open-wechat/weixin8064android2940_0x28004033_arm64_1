package l31;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.ui.n9;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f295521d;

    public l(o oVar) {
        this.f295521d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Window window;
        o oVar = this.f295521d;
        if (!(oVar.getContext() instanceof Activity) || (window = ((Activity) oVar.getContext()).getWindow()) == null) {
            return;
        }
        n9.c(window, oVar.f295523b2);
    }
}
