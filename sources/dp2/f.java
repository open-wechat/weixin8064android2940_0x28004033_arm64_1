package dp2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import ap2.r;
import ap2.s;
import ap2.w;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.m62;
import wq4.p00;

/* loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f215281d;

    public f(h hVar) {
        this.f215281d = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m62 m62Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/uic/FinderLiveAnchorEditVoteUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f215281d;
        hVar.f215289m.a();
        w wVar = hVar.f215285f;
        r rVar = null;
        if (wVar != null) {
            m62 m62Var2 = new m62();
            List dataList = wVar.f8566e;
            o.f(dataList, "dataList");
            Iterator it = dataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ?? next = it.next();
                if ((((r) next).f8558c == 0) != false) {
                    rVar = next;
                    break;
                }
            }
            r rVar2 = rVar;
            if (rVar2 != null) {
                s sVar = rVar2.f8557b;
                m62Var2.set(3, Integer.valueOf(sVar.f8560b * 60));
                m62Var2.set(1, sVar.f8561c);
                m62Var2.set(0, Integer.valueOf(!sVar.f8559a ? 1 : 0));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : dataList) {
                if ((((r) obj).f8558c == 2) != false) {
                    arrayList2.add(obj);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                r rVar3 = (r) it5.next();
                String str = rVar3.f8556a;
                if ((str == null || str.length() == 0) == false) {
                    LinkedList list = m62Var2.getList(2);
                    p00 p00Var = new p00();
                    p00Var.set(0, rVar3.f8556a);
                    list.add(p00Var);
                }
            }
            m62Var = m62Var2;
        } else {
            m62Var = null;
        }
        ma5.g gVarJ = new bp2.b(hVar.f215286g, hVar.f215287h, hVar.f215288i, m62Var, 0).j();
        gVarJ.K(new e(hVar));
        AppCompatActivity activity = hVar.getActivity();
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) activity);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/uic/FinderLiveAnchorEditVoteUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
