package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.q9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class y0 implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276794a;

    public y0(MassSendHistoryUI massSendHistoryUI) {
        this.f276794a = massSendHistoryUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        MassSendHistoryUI massSendHistoryUI = this.f276794a;
        MMPullDownView mMPullDownView = massSendHistoryUI.f139753h;
        k0 k0Var = massSendHistoryUI.f139752g;
        mMPullDownView.setIsTopShowAll(k0Var.f276710r >= k0Var.f276711s);
        massSendHistoryUI.f139753h.setVisibility(0);
        View view = massSendHistoryUI.f139756n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/masssend/ui/MassSendHistoryUI$6", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryUI$6", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        massSendHistoryUI.f139757o.setVisibility(0);
    }
}
