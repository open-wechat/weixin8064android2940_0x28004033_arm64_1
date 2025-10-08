package ko1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;

/* loaded from: classes7.dex */
public final /* synthetic */ class r4$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f292424d;

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4Var = this.f292424d;
        CleanChattingOldUI cleanChattingOldUI = r4Var.f292422r;
        cleanChattingOldUI.f90353q.setMessage(cleanChattingOldUI.getString(R.string.b8w, Integer.valueOf(Math.min(100, ((r4Var.f292418n + r4Var.f292419o) * 100) / r4Var.f292420p))));
    }
}
