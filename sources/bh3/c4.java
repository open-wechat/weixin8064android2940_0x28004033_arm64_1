package bh3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f15962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f15963e;

    public c4(ReadMailUI readMailUI, Intent intent) {
        this.f15963e = readMailUI;
        this.f15962d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        ReadMailUI readMailUI = this.f15963e;
        String string = readMailUI.getString(R.string.azq);
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(readMailUI, this.f15962d, string, null, null);
    }
}
