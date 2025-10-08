package w63;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class d1 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ e1 f389233a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, Looper looper) {
        super(looper);
        this.f389233a = e1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (257 != i16) {
            if (258 == i16) {
                s.e.a(message.obj);
                return;
            } else {
                if (259 == i16) {
                    s.e.a(message.obj);
                    return;
                }
                return;
            }
        }
        int i17 = 0;
        while (true) {
            e1 e1Var = this.f389233a;
            if (i17 >= e1Var.f389238b.size()) {
                return;
            }
            s.e.a(((WeakReference) e1Var.f389238b.valueAt(i17)).get());
            i17++;
        }
    }
}
