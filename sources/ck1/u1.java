package ck1;

import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizEntranceListUI;
import java.lang.ref.WeakReference;
import wq4.h23;

/* loaded from: classes7.dex */
public class u1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f24563d;

    public u1(EnterpriseBizEntranceListUI enterpriseBizEntranceListUI) {
        this.f24563d = new WeakReference(enterpriseBizEntranceListUI);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        try {
            if (this.f24563d.get() != null) {
                EnterpriseBizEntranceListUI enterpriseBizEntranceListUI = (EnterpriseBizEntranceListUI) this.f24563d.get();
                if (enterpriseBizEntranceListUI.isFinishing()) {
                    return;
                }
                t1 t1Var = new t1(this, enterpriseBizEntranceListUI, (h23) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a);
                int i18 = EnterpriseBizEntranceListUI.f88592n;
                ((rd5.t0) rd5.t0.f344539d).B(t1Var);
            }
        } catch (Throwable unused) {
        }
    }
}
