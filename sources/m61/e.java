package m61;

import com.tencent.mm.plugin.appbrand.widget.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes6.dex */
public class e implements y0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f302780d;

    /* renamed from: e */
    public final /* synthetic */ f f302781e;

    public e(f fVar, k0 k0Var) {
        this.f302781e = fVar;
        this.f302780d = k0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        f fVar = this.f302781e;
        int i16 = fVar.f302784f;
        k0 k0Var = this.f302780d;
        k0Var.getClass();
        m2.j("Luggage.ActionSheetManager", "removeBottomSheet id:" + i16, null);
        k0Var.f86488a.remove(i16);
        fVar.f302782d.a(fVar.f302788m, fVar.f302789n.o("fail cancel"));
    }
}
