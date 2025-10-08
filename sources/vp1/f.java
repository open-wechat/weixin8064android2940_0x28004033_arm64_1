package vp1;

import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f385319d;

    public f(j jVar) {
        this.f385319d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f385319d;
        jVar.f385322a.dismiss();
        View view2 = jVar.f385323b;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i iVar = jVar.f385324c;
        if (iVar != null) {
            b.e(((EditorUI) iVar).getContext(), d.q().m());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/EditorOperateMenu$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
