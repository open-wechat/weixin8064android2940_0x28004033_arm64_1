package mo;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import lv0.k;
import ox0.c0;
import rg0.j1;
import s53.i0;
import tw4.e1;

/* loaded from: classes7.dex */
public class c extends a {

    /* renamed from: f */
    public n1 f306023f;

    /* renamed from: g */
    public final u0 f306024g = new b(this);

    public c(boolean z16) {
        this.f306020d = z16;
    }

    public void a(i0 i0Var) {
        if (this.f306020d) {
            this.f306023f = new c0(i0Var);
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(i0Var);
        this.f306023f = new k(linkedList);
    }

    public void b(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        if (this.f306023f == null) {
            return;
        }
        this.f306021e = e1.P(context, str, str2, z16, z17, onCancelListener);
        n1 n1Var = this.f306023f;
        if (n1Var == null) {
            return;
        }
        m2.j("MicroMsg.ContactSyncOpLogCallbackFactory", "request scene %s", n1Var);
        if (this.f306021e != null || !((ArrayList) this.f306017a).isEmpty() || !((ArrayList) this.f306018b).isEmpty() || !((ArrayList) this.f306019c).isEmpty()) {
            j1.i();
            j1.n().f345592b.a(this.f306023f.getType(), this.f306024g);
        }
        j1.i();
        j1.n().f345592b.g(this.f306023f);
    }
}
