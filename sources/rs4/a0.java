package rs4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import wq4.yf5;

/* loaded from: classes11.dex */
public class a0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f349243a;

    public a0(g0 g0Var) {
        this.f349243a = g0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (1 == message.what) {
            g0 g0Var = this.f349243a;
            if (g0Var.f349275n) {
                return;
            }
            w6.h(g0Var.d());
            int i16 = message.arg1;
            if (i16 == 0) {
                g0Var.f349270i.d(200, 0, (yf5) message.obj);
            } else if (i16 == 3) {
                g0Var.f349270i.d(3, -1, (yf5) message.obj);
            } else if (i16 == 4) {
                g0Var.f349270i.d(4, -1, (yf5) message.obj);
            }
        }
    }
}
