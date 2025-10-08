package wp1;

import android.text.Editable;
import android.text.Spanned;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f394195d;

    public q(s sVar) {
        this.f394195d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Editor.EditorSelectManager", "select", null);
        s sVar = this.f394195d;
        sVar.p();
        if (!s.K) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: not init", null);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (sVar.m() != 1) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: not insert", null);
            sVar.r();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (vp1.d.q().l(sVar.f394220w.f394178a) == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: item is null", null);
            sVar.r();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        RecyclerView recyclerViewI = sVar.i();
        if (recyclerViewI == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: recyclerView is null", null);
            sVar.r();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        d dVarA = t.a(t.b(recyclerViewI, sVar.f394220w.f394178a));
        if (dVarA == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: rteInfo is null", null);
            sVar.r();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        WXRTEditText wXRTEditText = dVarA.f394175a;
        if (wXRTEditText != null) {
            Editable text = wXRTEditText.getText();
            if (text == null) {
                m2.e("MicroMsg.Editor.EditorSelectManager", "select: text is null", null);
                sVar.r();
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (text.length() > 0) {
                wXRTEditText.y(sVar.f394220w.f394179b, true);
            } else {
                qp1.a aVarL = vp1.d.q().l(sVar.f394220w.f394178a - 1);
                if (aVarL != null && aVarL.b() == -3) {
                    aVarL = null;
                }
                qp1.a aVarL2 = vp1.d.q().l(sVar.f394220w.f394178a + 1);
                if (aVarL2 != null && aVarL2.b() == -2) {
                    aVarL2 = null;
                }
                if (aVarL != null) {
                    if (aVarL.b() == 1) {
                        Spanned spannedA = tp1.a.a(((qp1.l) aVarL).f338724s);
                        if (spannedA == null) {
                            m2.e("MicroMsg.Editor.EditorSelectManager", "select: spanned is null", null);
                            sVar.r();
                            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            return;
                        }
                        sVar.v(sVar.f394220w.f394178a - 1, spannedA.length(), sVar.f394220w.f394178a, 0);
                    } else {
                        int i16 = sVar.f394220w.f394178a;
                        sVar.v(i16 - 1, 0, i16, 0);
                    }
                } else if (aVarL2 == null) {
                    m2.e("MicroMsg.Editor.EditorSelectManager", "select: no neighbor", null);
                    sVar.r();
                    ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                } else if (aVarL2.b() == 1) {
                    int i17 = sVar.f394220w.f394178a;
                    sVar.v(i17, 0, i17 + 1, 0);
                } else {
                    int i18 = sVar.f394220w.f394178a;
                    sVar.v(i18, 0, i18 + 1, 1);
                }
                sVar.b();
                sVar.A(true, true, 50L);
            }
        } else if (dVarA.f394176b == null || dVarA.f394177c == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "select: rteInfo invalid", null);
            sVar.r();
        } else {
            sVar.b();
            int i19 = sVar.f394220w.f394178a;
            sVar.v(i19, 0, i19, 1);
            sVar.A(true, true, 50L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
