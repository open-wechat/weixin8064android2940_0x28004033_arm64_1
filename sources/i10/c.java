package i10;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.ui.rc;
import java.util.ArrayList;
import java.util.List;
import p53.s1;
import wk5.n0;
import x25.l0;

/* loaded from: classes7.dex */
public final class c implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f266176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f266177b;

    public c(i iVar, List list) {
        this.f266176a = iVar;
        this.f266177b = list;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        ArrayList arrayList;
        l0 l0Var;
        i iVar = this.f266176a;
        ft4.f fVarD3 = iVar.D3();
        boolean z16 = (fVarD3 == null || (l0Var = (l0) fVarD3.getState()) == null || !l0Var.E) ? false : true;
        List<String> list = this.f266177b;
        if (!z16) {
            ft4.f fVarD32 = iVar.D3();
            if (fVarD32 != null) {
                fVarD32.v(new y25.d(list, intent, i16));
                return;
            }
            return;
        }
        if (i16 == -1) {
            if (intent == null || (stringExtra = intent.getStringExtra("Retr_ForwardExtraText")) == null) {
                stringExtra = "";
            }
            iVar.f266185e = !n0.K(stringExtra);
            if (iVar.I3()) {
                for (String str : list) {
                    if (!n0.K(str)) {
                        ft4.f fVarD33 = iVar.D3();
                        if (fVarD33 != null) {
                            fVarD33.v(new y25.a(str));
                        }
                        iVar.V3(str);
                        if (iVar.f266185e) {
                            ((u5) s1.a()).ma(stringExtra, str);
                        }
                    }
                }
                iVar.U3();
            }
            boolean z17 = list.size() > 1;
            boolean booleanExtra = iVar.getIntent().getBooleanExtra("msg_forward_exteral", false);
            iVar.M3(z17, booleanExtra, (!booleanExtra || z17 || (arrayList = iVar.f266184d) == null || arrayList.size() <= 0) ? null : (String) iVar.f266184d.get(0));
        }
    }
}
