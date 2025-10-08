package x03;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class q0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f419265a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(v0 v0Var, Looper looper) {
        super(looper);
        this.f419265a = v0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        v0 v0Var = this.f419265a;
        v0Var.getClass();
        if (message.what != 1) {
            return;
        }
        v0Var.d();
    }
}
