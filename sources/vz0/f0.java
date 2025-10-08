package vz0;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class f0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ i0 f387238a;

    public f0(i0 i0Var) {
        this.f387238a = i0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        h0 h0Var;
        int i16 = message.what;
        i0 i0Var = this.f387238a;
        if (i16 != 1) {
            if (i16 == 2 && (h0Var = i0Var.f387244b) != null) {
                h0Var.b(message.getData());
                return;
            }
            return;
        }
        h0 h0Var2 = i0Var.f387244b;
        if (h0Var2 != null) {
            h0Var2.a(message.arg1, (String) message.obj);
        }
    }
}
