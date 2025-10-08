package wp1;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f394184d;

    public h(s sVar) {
        this.f394184d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Editor.EditorSelectManager", "copy", null);
        boolean z16 = s.K;
        s sVar = this.f394184d;
        if (!z16) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "copy: not init", null);
            sVar.p();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (s.a(sVar)) {
            up1.a aVar = sVar.f394219v;
            if (aVar != null) {
                ((EditorUI) aVar).Z6();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        sVar.p();
        int iM = sVar.m();
        if (iM == 2) {
            SpannableStringBuilder spannableStringBuilderF = sVar.f(false, null, "");
            if (x8.J0(spannableStringBuilderF)) {
                m2.e("MicroMsg.Editor.EditorSelectManager", "copy: selectedSpan is null or empty", null);
                sVar.r();
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                qp1.l lVar = new qp1.l();
                lVar.f338724s = tp1.c.a(spannableStringBuilderF);
                lVar.f338699c = -1;
                lVar.f338698b = false;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(lVar);
                vp1.b.e(a3.f181960a, arrayList2);
            }
        } else if (iM == 3) {
            ArrayList arrayListE = sVar.e(false, null, "");
            if (arrayListE == null || arrayListE.size() <= 0) {
                m2.e("MicroMsg.Editor.EditorSelectManager", "copy: dataList is null or empty", null);
                sVar.r();
            } else {
                vp1.b.e(a3.f181960a, arrayListE);
            }
        } else {
            m2.e("MicroMsg.Editor.EditorSelectManager", "copy: not in select", null);
            sVar.r();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
