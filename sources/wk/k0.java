package wk;

import com.tencent.mm.sdk.platformtools.d4;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class k0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f392584d;

    public k0(p0 p0Var) {
        this.f392584d = p0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        p0 p0Var = this.f392584d;
        String str = p0Var.f392599e;
        if (str == null) {
            HashMap map = dw0.x0.f216760a;
        } else {
            dw0.w0 w0VarJ = dw0.x0.j(str);
            if (w0VarJ != null && w0VarJ.f216741i == 1) {
                w0VarJ.f216741i = 2;
                w0VarJ.f216733a = 64;
                HashMap map2 = dw0.x0.f216760a;
                synchronized (map2) {
                    map2.put(str, new WeakReference(p0Var));
                }
                dw0.x0.w(w0VarJ);
            }
        }
        dw0.r0.fa().e();
        String str2 = this.f392584d.f392599e;
        return false;
    }
}
