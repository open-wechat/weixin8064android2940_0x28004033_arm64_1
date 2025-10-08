package gr4;

import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import java.io.File;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RecoveryToolsUI f255522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(RecoveryToolsUI recoveryToolsUI) {
        super(0);
        this.f255522d = recoveryToolsUI;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar;
        RecoveryToolsUI recoveryToolsUI = this.f255522d;
        h0 h0Var = new h0();
        h0Var.f292782d = null;
        try {
            File fileA = tr4.b.a((File) ((oh5.n) recoveryToolsUI.f181722e).getValue());
            h0Var.f292782d = fileA;
            if (fileA != null) {
                eo.r.a(recoveryToolsUI, fileA, "wechat-logs.zip", "application/zip");
            }
            recoveryToolsUI.runOnUiThread(new i(recoveryToolsUI, h0Var));
            Object obj = h0Var.f292782d;
            if (obj != null && ((File) obj).exists()) {
                ((File) h0Var.f292782d).delete();
            }
            kVar = new k(recoveryToolsUI);
        } catch (Throwable th6) {
            try {
                recoveryToolsUI.runOnUiThread(new j(recoveryToolsUI, oh5.a.b(th6)));
                Object obj2 = h0Var.f292782d;
                if (obj2 != null && ((File) obj2).exists()) {
                    ((File) h0Var.f292782d).delete();
                }
                kVar = new k(recoveryToolsUI);
            } catch (Throwable th7) {
                Object obj3 = h0Var.f292782d;
                if (obj3 != null && ((File) obj3).exists()) {
                    ((File) h0Var.f292782d).delete();
                }
                recoveryToolsUI.runOnUiThread(new k(recoveryToolsUI));
                throw th7;
            }
        }
        recoveryToolsUI.runOnUiThread(kVar);
        return f0.f319900a;
    }
}
