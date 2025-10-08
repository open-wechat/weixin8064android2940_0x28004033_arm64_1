package th1;

import android.app.Activity;
import android.widget.ListView;
import com.tencent.mm.ui.contact.k4;
import hl.r2;

/* loaded from: classes7.dex */
public final class k1 implements k4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f364489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f364490e;

    public k1(o1 o1Var, o1 o1Var2) {
        this.f364489d = o1Var;
        this.f364490e = o1Var2;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        r2 r2Var = this.f364490e.f364514e;
        if (r2Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ListView listViewD = r2Var.d();
        kotlin.jvm.internal.o.f(listViewD, "getSearchResultLv(...)");
        return listViewD;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        return "";
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this.f364489d.getActivity();
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        b2 b2Var;
        String str = dVar != null ? dVar.f193927r : null;
        if (str == null) {
            return false;
        }
        o1 o1Var = this.f364490e;
        ft4.f fVarD3 = o1Var.f364516g;
        if (fVarD3 == null) {
            fVarD3 = o1Var.D3();
            o1Var.f364516g = fVarD3;
        }
        if (fVarD3 == null || (b2Var = (b2) fVarD3.getState()) == null) {
            return false;
        }
        return b2Var.d(str);
    }
}
