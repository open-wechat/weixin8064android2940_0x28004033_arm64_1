package j43;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.r9;
import nt0.n8;

/* loaded from: classes7.dex */
public class c extends q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f276654a;

    /* renamed from: b */
    public final /* synthetic */ r9 f276655b;

    public c(boolean z16, r9 r9Var) {
        this.f276654a = z16;
        this.f276655b = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = nt0.w1.o();
        boolean z16 = this.f276654a;
        int i16 = z16 ? iO & (-65537) : iO | 65536;
        n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            e.a();
        }
        r9 r9Var = this.f276655b;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
