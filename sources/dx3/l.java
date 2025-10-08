package dx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class l implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f216979d;

    public l(LinkedList linkedList) {
        this.f216979d = linkedList;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$1");
        for (oh5.l lVar : this.f216979d) {
            g4Var.f(((Number) lVar.f319907d).intValue(), (CharSequence) lVar.f319908e);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$1");
    }
}
