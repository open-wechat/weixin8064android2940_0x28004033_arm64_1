package hw3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.y;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import o60.s;

/* loaded from: classes4.dex */
public class c implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f265454d;

    /* renamed from: e, reason: collision with root package name */
    public final int f265455e;

    public c(f fVar, int i16, a aVar) {
        this.f265454d = new WeakReference(fVar);
        this.f265455e = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd");
        if ((n1Var instanceof s) || (n1Var instanceof gr.l)) {
            if (n1Var.getType() != 30 && n1Var.getType() != 667) {
                m2.s("HalfScreenAddBrandController", "not expected scene,  type = " + n1Var.getType(), null);
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd");
                return;
            }
            if ((n1Var instanceof gr.l) && ((a3) ((gr.l) n1Var)).f178571g != 1) {
                m2.e("HalfScreenAddBrandController", "not opcode addcontact!", null);
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd");
                return;
            } else {
                y.b(this);
                m2.j("HalfScreenAddBrandController", "catch add Contact errCode: %d && errMsg: %s", Integer.valueOf(i17), str);
                x3.h(new b(this, i16, i17, n1Var, str));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneEnd");
    }
}
