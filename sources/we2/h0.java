package we2;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f391341d;

    public h0(Activity activity) {
        this.f391341d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.f391341d;
        com.tencent.mm.ui.widget.snackbar.j.b(activity.getResources().getString(R.string.dtq), "", activity, g0.f391321a, null);
    }
}
