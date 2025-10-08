package vp1;

import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f385321d;

    public h(j jVar) {
        this.f385321d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f385321d;
        jVar.f385322a.dismiss();
        View view2 = jVar.f385323b;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i iVar = jVar.f385324c;
        if (iVar != null) {
            EditorUI editorUI = (EditorUI) iVar;
            int iC = b.c(editorUI.getContext());
            if (iC == 2) {
                if (b.d(editorUI)) {
                    editorUI.X6();
                } else {
                    d.q().h(false);
                    b.a();
                    qp1.l lVar = new qp1.l();
                    lVar.f338724s = "";
                    lVar.f338698b = false;
                    lVar.f338703g = false;
                    lVar.f338699c = 0;
                    lVar.f338705i = true;
                    d.q().b(lVar, false);
                    editorUI.V6();
                }
            } else if (iC == 3) {
                ArrayList arrayListB = b.b();
                if (d.q().g(arrayListB)) {
                    editorUI.X6();
                } else {
                    d.q().h(false);
                    d.q().s(arrayListB, null, false, true, false, false, false);
                    editorUI.S6();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
