package bh3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f15990d;

    public f4(ReadMailUI readMailUI) {
        this.f15990d = readMailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReadMailUI readMailUI = this.f15990d;
        Intent launchIntentForPackage = readMailUI.getPackageManager().getLaunchIntentForPackage("com.tencent.androidqqmail");
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String string = readMailUI.getString(R.string.azq);
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(readMailUI, launchIntentForPackage, string, null, null);
    }
}
