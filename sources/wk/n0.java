package wk;

import android.os.Message;
import com.tencent.mm.modelbase.f1;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class n0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ o0 f392589a;

    public n0(o0 o0Var, p0 p0Var) {
        this.f392589a = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        p0 p0Var = this.f392589a.f392592e;
        if (p0Var.f392608n <= 0) {
            return;
        }
        f1 f1Var = p0Var.f392610p;
        p0Var.f392608n = 2;
        if (f1Var != null) {
            f1Var.a();
        }
    }
}
