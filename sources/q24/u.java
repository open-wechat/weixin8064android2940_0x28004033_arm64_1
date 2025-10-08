package q24;

import android.os.Message;
import com.tencent.mm.modelbase.f1;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class u extends q3 {

    /* renamed from: a */
    public final /* synthetic */ v f332718a;

    public u(v vVar, w wVar) {
        this.f332718a = vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        w wVar = this.f332718a.f332720e;
        if (wVar.f332727f <= 0) {
            return;
        }
        f1 f1Var = wVar.f332723b;
        wVar.f332727f = 2;
        if (f1Var != null) {
            f1Var.a();
        }
    }
}
