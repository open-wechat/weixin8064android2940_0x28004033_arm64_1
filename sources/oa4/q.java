package oa4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes9.dex */
public final class q implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public static final q f317577a = new q();

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        x xVar = x.f317587a;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "hotPatchInstallSuccessDialog click " + z16, null);
        if (!z16 || qp4.p.f338844a == null) {
            return;
        }
        nb.c(a3.f181960a);
    }
}
