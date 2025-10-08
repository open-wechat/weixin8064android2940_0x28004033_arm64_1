package tu3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import ph5.c0;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f367063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a0 a0Var) {
        super(0);
        this.f367063d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$mListOfSubImages$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$mListOfSubImages$2");
        ViewGroup[] viewGroupArr = new ViewGroup[3];
        a0 a0Var = this.f367063d;
        ViewGroup viewGroupJ = a0Var.j();
        viewGroupArr[0] = viewGroupJ != null ? (ViewGroup) viewGroupJ.findViewById(R.id.n3q) : null;
        ViewGroup viewGroupJ2 = a0Var.j();
        viewGroupArr[1] = viewGroupJ2 != null ? (ViewGroup) viewGroupJ2.findViewById(R.id.n3r) : null;
        ViewGroup viewGroupJ3 = a0Var.j();
        viewGroupArr[2] = viewGroupJ3 != null ? (ViewGroup) viewGroupJ3.findViewById(R.id.n3s) : null;
        List listI = c0.i(viewGroupArr);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$mListOfSubImages$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$mListOfSubImages$2");
        return listI;
    }
}
