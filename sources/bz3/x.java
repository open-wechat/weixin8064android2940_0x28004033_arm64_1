package bz3;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.u7;

/* loaded from: classes4.dex */
public final class x implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18825d;

    public x(ImproveHeaderUIC improveHeaderUIC) {
        this.f18825d = improveHeaderUIC;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadNickName$2$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/header/ImproveHeaderUIC$loadNickName$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Activity context = this.f18825d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ImproveDataUIC improveDataUIC = (ImproveDataUIC) zVar.a((AppCompatActivity) context).a(ImproveDataUIC.class);
        improveDataUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("debugInsertToList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        boolean z16 = false;
        nz3.p pVarK = ((pz3.a) improveDataUIC.F3().f143239o.get(0)).k();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 1; i16 < 5; i16++) {
            arrayList2.add(((pz3.a) improveDataUIC.F3().f143239o.get(0)).k());
        }
        int i17 = 0;
        for (Iterator it = arrayList2.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            nz3.p pVar = new nz3.p();
            pVar.convertFrom(((nz3.p) next).y0(), z16);
            long j16 = i17;
            pVar.setSnsId(pVarK.G0() + j16 + 1);
            pVar.systemRowid = pVarK.systemRowid + j16 + 1;
            pVar.setCreateTime(pVarK.getCreateTime());
            MvvmList.p(improveDataUIC.F3(), new pz3.a(pVar, true), false, 2, null);
            z16 = false;
            i17 = i18;
        }
        u7.makeText(improveDataUIC.getContext(), "Debug Mock:InsertToList", z16 ? 1 : 0).show();
        SnsMethodCalculate.markEndTimeMs("debugInsertToList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/component/header/ImproveHeaderUIC$loadNickName$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadNickName$2$2");
        return true;
    }
}
