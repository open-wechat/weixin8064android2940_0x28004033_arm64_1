package ko1;

import android.os.CancellationSignal;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheProgressUI f291867d;

    public c1(CleanCacheProgressUI cleanCacheProgressUI) {
        this.f291867d = cleanCacheProgressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        view.setEnabled(false);
        ho1.v vVar = this.f291867d.f90284e.f263650d;
        if (vVar != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CleanService", "Cancel clean tasks triggered", null);
            vVar.f263737d.cancel();
            io1.l0 l0Var = io1.l0.f271564a;
            synchronized (l0Var) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "stopCompressOriginalMediaTaskAsync", null);
                if (io1.l0.f271570g) {
                    l0Var.e(false);
                    CancellationSignal cancellationSignal = io1.l0.f271573j;
                    if (cancellationSignal != null) {
                        cancellationSignal.cancel();
                    }
                    io1.l0.f271573j = null;
                    mu0.d dVar = io1.l0.f271584u;
                    if (dVar == null) {
                        kotlin.jvm.internal.o.o("videoTransController");
                        throw null;
                    }
                    dVar.f306921a.a();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "stopCompressOriginalMediaTaskAsync, done", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "stopCompressOriginalMediaTaskAsync task not running", null);
                }
            }
            jo1.f fVar = vVar.f263736c;
            if (fVar != null) {
                fVar.a(oh5.f0.f319900a);
            }
            vVar.c(true, false);
        }
        vl1.x.q(35, 0L, new Long[0]);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
