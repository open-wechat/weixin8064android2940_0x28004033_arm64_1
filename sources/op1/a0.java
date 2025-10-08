package op1;

import android.os.Message;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class a0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ b0 f321292a;

    public a0(b0 b0Var) {
        this.f321292a = b0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        b0 b0Var = this.f321292a;
        if (b0Var.G.f338714q) {
            b0Var.H.removeMessages(4096);
            return;
        }
        b0Var.F.setText(" " + ((String) t1.m(a3.f181960a, b0Var.G.f338729t)).toString());
        sendEmptyMessageDelayed(4096, 500L);
    }
}
