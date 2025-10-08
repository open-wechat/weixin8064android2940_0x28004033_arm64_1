package ko1;

import android.os.Message;

/* loaded from: classes10.dex */
public class y2 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f292557a;

    public y2(w2 w2Var) {
        this.f292557a = w2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        w2 w2Var = this.f292557a;
        if (w2Var.f292518n) {
            return;
        }
        w2Var.notifyDataSetChanged();
    }
}
