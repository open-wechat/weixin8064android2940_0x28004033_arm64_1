package ia4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.ui.chat.w1;
import com.tencent.mm.pluginsdk.ui.chat.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes7.dex */
public final class u implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f269000d;

    public u(l0 l0Var) {
        this.f269000d = l0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        l0 l0Var = this.f269000d;
        if (l0Var.W) {
            l0Var.W = false;
            if (x8.K0(l0Var.X)) {
                return;
            }
            o oVar = l0Var.f268986y0;
            if (oVar != null) {
                x1 x1Var = (x1) oVar;
                x1Var.f180321a.postDelayed(new w1(x1Var, l0Var.X), 200L);
            }
            String str = l0Var.X;
            Object[] objArr = new Object[1];
            List list = l0Var.Z;
            objArr[0] = list != null ? Integer.valueOf(list.size()) : null;
            m2.j("MicroMsg.TransVoiceDialog", "cgiReport size = %s", objArr);
            m2.j("MicroMsg.TransVoiceDialog", "cgiReport: abTestFlag = [%s]", 0);
            List list2 = l0Var.Z;
            String strValueOf = String.valueOf(0);
            jw0.d dVar = l0Var.Y;
            dVar.getClass();
            j1.e().j(new jw0.c(dVar, new ArrayList(list2), str, strValueOf, 10));
            List list3 = l0Var.Z;
            if (list3 != null) {
                list3.clear();
            }
        }
    }
}
