package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331352d;

    public z0(TestUI testUI) {
        this.f331352d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iw2.t tVarYa = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya();
        for (int i16 = 0; i16 < 51; i16++) {
            iw2.i iVar = new iw2.i();
            iVar.field_sessionId = "test" + i16;
            iVar.field_digest = "digest" + i16;
            iVar.field_updateTime = System.currentTimeMillis();
            iVar.field_talker = "talker" + i16;
            iVar.field_selfUserName = this.f331352d.f133546f;
            tVarYa.insert(iVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
