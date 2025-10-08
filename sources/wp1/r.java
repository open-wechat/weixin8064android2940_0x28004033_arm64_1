package wp1;

import android.text.Spanned;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f394196d;

    public r(s sVar) {
        this.f394196d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int length;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Editor.EditorSelectManager", "select all", null);
        s sVar = this.f394196d;
        sVar.p();
        if (!s.K) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select all: not init", null);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iN = vp1.d.q().n();
        int iP = vp1.d.q().p();
        qp1.a aVarL = vp1.d.q().l(iN);
        qp1.a aVarL2 = vp1.d.q().l(iP);
        if (aVarL == null || aVarL2 == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select all: item is null", null);
            sVar.r();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (aVarL2.b() == 1) {
            Spanned spannedA = tp1.a.a(((qp1.l) aVarL2).f338724s);
            if (spannedA == null) {
                m2.e("MicroMsg.Editor.EditorSelectManager", "select all: spanned is null", null);
                sVar.r();
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            length = spannedA.length();
        } else {
            length = 1;
        }
        sVar.b();
        sVar.v(iN, 0, iP, length);
        sVar.n();
        sVar.p();
        sVar.E(true, 300L);
        sVar.x(false);
        sVar.A.postDelayed(new k(sVar, false), 50L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
