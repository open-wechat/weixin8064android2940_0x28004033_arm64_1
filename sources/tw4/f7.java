package tw4;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.ui.kk;

/* loaded from: classes14.dex */
public class f7 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ h7 f367621a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(h7 h7Var, Looper looper) {
        super(looper);
        this.f367621a = h7Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        kk.c("MicroMsg.MMTipsDialog", "mTipsBuilder handleMessage", new Object[0]);
        h7 h7Var = this.f367621a;
        Context context = h7Var.f367674f;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        h7Var.dismiss();
    }
}
