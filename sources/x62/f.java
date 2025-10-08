package x62;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes3.dex */
public class f implements m3 {

    /* renamed from: a */
    public final /* synthetic */ h f421020a;

    public f(h hVar) {
        this.f421020a = hVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        m2.j("NoticeCancelEditTipsDialog", "#dismiss", null);
        z3 z3Var = this.f421020a.S;
        if (z3Var != null) {
            z3Var.d();
        }
    }
}
