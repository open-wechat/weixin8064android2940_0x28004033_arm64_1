package ox0;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f323001d;

    public z0(c1 c1Var) {
        this.f323001d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f323001d;
        boolean z16 = ((String) ((oh5.n) c1Var.f322852q).getValue()).length() > 0;
        Activity activity = c1Var.f322836a;
        if (z16) {
            co.a.makeText(activity, (String) ((oh5.n) c1Var.f322852q).getValue(), 0).show();
        } else {
            co.a.makeText(activity, activity.getString(R.string.hew), 0).show();
        }
    }
}
