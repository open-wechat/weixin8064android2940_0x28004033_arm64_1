package an3;

import android.content.Intent;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.am;

/* loaded from: classes6.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4657d;

    public f0(j0 j0Var) {
        this.f4657d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr = new Object[1];
        j0 j0Var = this.f4657d;
        am amVar = j0Var.f4668f;
        if (amVar == null) {
            kotlin.jvm.internal.o.o("homeContext");
            throw null;
        }
        objArr[0] = amVar.f394892f;
        m2.j("MicroMsg.ScanBoxDialog", "startLoadUrl %s", objArr);
        yb0.m2 m2Var = j0Var.f4670h;
        if (m2Var != null) {
            Intent intent = new Intent();
            am amVar2 = j0Var.f4668f;
            if (amVar2 == null) {
                kotlin.jvm.internal.o.o("homeContext");
                throw null;
            }
            intent.putExtra("rawUrl", amVar2.f394892f);
            intent.putExtra("useJs", true);
            ((c3) m2Var).j(intent);
        }
    }
}
