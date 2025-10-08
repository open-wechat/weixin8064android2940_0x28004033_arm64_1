package wy;

import bv4.n0;
import com.tencent.mm.ui.widget.dialog.y0;
import lq1.v;
import org.json.JSONException;
import ox.y1;
import ph5.b1;

/* loaded from: classes.dex */
public final class l implements y0 {

    /* renamed from: d */
    public final /* synthetic */ Object f418098d;

    /* renamed from: e */
    public final /* synthetic */ a f418099e;

    public l(Object obj, a aVar) {
        this.f418098d = obj;
        this.f418099e = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() throws JSONException {
        v vVar = (v) n0.c(v.class);
        if (vVar != null) {
            ((kq1.a) vVar).gc("ecs_share_dialog", "page_exit", b1.d(new oh5.l("source_report_data", this.f418098d)), 12, false);
        }
        zx.v vVar2 = (zx.v) this.f418099e;
        vVar2.getClass();
        gy.b[] bVarArr = gy.b.f256997d;
        vVar2.a(1001, null);
        y1 y1Var = vVar2.f447867b;
        if (y1Var != null) {
            y1Var.onCancel();
        }
    }
}
