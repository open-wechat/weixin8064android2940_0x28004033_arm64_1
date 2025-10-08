package vz1;

import android.os.Looper;
import android.os.Message;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class u1 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ w1 f387445a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(w1 w1Var, Looper looper) {
        super(looper);
        this.f387445a = w1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        w1 w1Var = this.f387445a;
        Iterator it = w1Var.f387461b.iterator();
        while (it.hasNext()) {
            v1 v1Var = (v1) it.next();
            if (v1Var != null) {
                ((com.tencent.mm.plugin.fav.ui.u0) v1Var).a();
            }
        }
        w1Var.f387461b.clear();
    }
}
