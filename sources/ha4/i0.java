package ha4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class i0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ j0 f260305d;

    public i0(j0 j0Var) {
        this.f260305d = j0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        j0 j0Var = this.f260305d;
        if (j0Var.f260311e) {
            m2.e("MicroMsg.WorkingTranslate", "this work is time out, index: %s", Integer.valueOf(j0Var.f260314h));
            j0Var.f260312f = null;
            j0Var.f260311e = false;
            ((g0) j0Var.f260313g).b(j0Var.f260314h, 1, -1, null, j0Var.f260310d, null);
        }
        return false;
    }
}
