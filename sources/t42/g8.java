package t42;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import pp2.xa;
import wq4.ns0;
import wq4.oa2;

/* loaded from: classes2.dex */
public final class g8 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f360944d;

    public g8(j8 j8Var) {
        this.f360944d = j8Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        di5.p pVar;
        oa2 req = (oa2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        j8 j8Var = this.f360944d;
        j8Var.f361030d = false;
        Dialog dialog = j8Var.f361029c;
        if (dialog != null) {
            dialog.dismiss();
        }
        int integer = ret.getInteger(1);
        String string = ret.getString(2);
        if (integer == -4051) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47942f61);
        }
        if (!x8.K0(string)) {
            tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, f8.f360926a);
        }
        if (ret.getInteger(1) != 0 || (pVar = j8Var.f361028b) == null) {
            return;
        }
        pVar.invoke(req, ret);
    }
}
