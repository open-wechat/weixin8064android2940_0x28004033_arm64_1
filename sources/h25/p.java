package h25;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.vfs.w6;
import n70.d0;
import wq4.zk0;
import yy0.x0;

/* loaded from: classes3.dex */
public final class p extends y43.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // y43.e
    public void K3(l43.k mediaInfo, String destPath) throws Throwable {
        zk0 zk0Var;
        String str;
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        super.K3(mediaInfo, destPath);
        String strQ = w6.q(destPath);
        e25.c cVar = mediaInfo instanceof e25.c ? (e25.c) mediaInfo : null;
        if (cVar == null || (zk0Var = cVar.f218074a) == null || (str = zk0Var.f416086h2) == null) {
            return;
        }
        ((m70.g) ((d0) n0.c(d0.class))).getClass();
        x0.f440511a.b(strQ, str);
    }
}
