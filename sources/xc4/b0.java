package xc4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class b0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ c0 f422383a;

    public b0(c0 c0Var, d0 d0Var) {
        this.f422383a = c0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        d0 d0Var = this.f422383a.f422387e;
        if (d0Var.f422394d <= 0) {
            return;
        }
        d0Var.f422394d = 2;
    }
}
