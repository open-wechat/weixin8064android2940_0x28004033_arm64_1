package l31;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.ui.n9;
import rd1.j0;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f295519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f295520e;

    public k(o oVar, String str) {
        this.f295520e = oVar;
        this.f295519d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Window window;
        boolean z16 = j0.a(this.f295519d) == j0.BLACK;
        o oVar = this.f295520e;
        oVar.f295523b2 = z16;
        if (!(oVar.getContext() instanceof Activity) || (window = ((Activity) oVar.getContext()).getWindow()) == null) {
            return;
        }
        n9.c(window, oVar.f295523b2);
    }
}
