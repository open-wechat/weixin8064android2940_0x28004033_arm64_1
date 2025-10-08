package wp1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.w0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f394182d;

    public f(s sVar) {
        this.f394182d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Editor.EditorSelectManager", "delete", null);
        boolean z16 = s.K;
        s sVar = this.f394182d;
        if (!z16 || !sVar.f394198a) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "delete: not init or not editable", null);
            sVar.p();
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            if (s.a(sVar)) {
                up1.a aVar = sVar.f394219v;
                if (aVar != null) {
                    ((EditorUI) aVar).Z6();
                }
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            up1.a aVar2 = sVar.f394219v;
            if (aVar2 != null) {
                EditorUI editorUI = (EditorUI) aVar2;
                e1.z(editorUI, editorUI.getString(R.string.boi), "", editorUI.getString(R.string.boh), editorUI.getString(R.string.bog), new w0(editorUI), null);
            } else {
                sVar.d();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
