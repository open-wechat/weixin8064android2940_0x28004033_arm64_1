package b45;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e2 f12020d;

    public d2(e2 e2Var) {
        this.f12020d = e2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = this.f12020d;
        if (e2Var.f12050k) {
            Context context = e2Var.f12041b;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }
}
