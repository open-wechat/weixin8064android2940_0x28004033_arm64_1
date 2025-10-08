package ul4;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f374087d;

    public g(u uVar) {
        this.f374087d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("NoteSelectManager", "cut", null);
        boolean z16 = u.M;
        u uVar = this.f374087d;
        if (!z16 || !uVar.f374104a) {
            m2.e("NoteSelectManager", "cut: not init or not editable", null);
            uVar.p();
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (u.a(uVar)) {
            sl4.a aVar = uVar.f374125v;
            if (aVar != null) {
                ((NoteEditorUI) aVar).k7();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        uVar.p();
        int iM = uVar.m();
        if (iM == 2) {
            SpannableStringBuilder spannableStringBuilderF = uVar.f(true, null, "");
            if (x8.J0(spannableStringBuilderF)) {
                m2.e("NoteSelectManager", "cut: selectedSpan is null or empty", null);
                uVar.s();
                ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                pl4.i iVar = new pl4.i();
                iVar.f328407s = rl4.c.b(spannableStringBuilderF);
                iVar.f328357c = -1;
                iVar.f328356b = false;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(iVar);
                tl4.u.e(a3.f181960a, arrayList2);
            }
        } else if (iM == 3) {
            ArrayList arrayListE = uVar.e(true, null, "");
            if (arrayListE == null || arrayListE.size() <= 0) {
                m2.e("NoteSelectManager", "cut: dataList is null or empty", null);
                uVar.s();
            } else {
                tl4.u.e(a3.f181960a, arrayListE);
            }
        } else {
            m2.e("NoteSelectManager", "cut: not in select", null);
            uVar.s();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
