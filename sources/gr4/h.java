package gr4;

import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import java.io.File;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RecoveryToolsUI f255516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(RecoveryToolsUI recoveryToolsUI) {
        super(0);
        this.f255516d = recoveryToolsUI;
    }

    @Override // di5.a
    public Object invoke() {
        File cacheDir = this.f255516d.getCacheDir();
        kotlin.jvm.internal.o.f(cacheDir, "getCacheDir(...)");
        return ai5.q.g(cacheDir, "recovery-packed-logs");
    }
}
