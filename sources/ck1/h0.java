package ck1;

import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListUI;
import java.lang.ref.WeakReference;
import wq4.h23;

/* loaded from: classes7.dex */
public class h0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f24477d;

    public h0(EnterpriseBizContactListUI enterpriseBizContactListUI) {
        this.f24477d = new WeakReference(enterpriseBizContactListUI);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        try {
            if (this.f24477d.get() != null) {
                EnterpriseBizContactListUI enterpriseBizContactListUI = (EnterpriseBizContactListUI) this.f24477d.get();
                if (enterpriseBizContactListUI.isFinishing()) {
                    return;
                }
                h23 h23Var = (h23) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                ((rd5.t0) rd5.t0.f344539d).B(new g0(this, enterpriseBizContactListUI, h23Var));
            }
        } catch (Throwable unused) {
        }
    }
}
