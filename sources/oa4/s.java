package oa4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes9.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TinkerSyncResponse f317579d;

    public s(TinkerSyncResponse tinkerSyncResponse) {
        this.f317579d = tinkerSyncResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1 r1Var = new r1(a3.f181960a);
        x xVar = x.f317587a;
        String strG0 = x8.g0(this.f317579d.f133945n);
        kotlin.jvm.internal.o.f(strG0, "getSizeMB(...)");
        String string = a3.f181960a.getString(R.string.k3x, new Object[]{strG0});
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r1Var.g(string);
        r1Var.b(q.f317577a);
        r1Var.e(r.f317578d);
        r1Var.a(true);
        r1Var.o();
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "hotPatchInstallSuccessDialog show", null);
    }
}
