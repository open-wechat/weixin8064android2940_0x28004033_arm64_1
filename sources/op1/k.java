package op1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorFileUI;
import com.tencent.mm.plugin.component.editor.EditorUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.zk0;

/* loaded from: classes13.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f321300d;

    public k(l lVar) {
        this.f321300d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f321300d;
        EditorUI editorUI = (EditorUI) lVar.f321291d.f385362b;
        editorUI.getClass();
        yp1.q qVar = editorUI.f91079h;
        if (qVar != null) {
            qVar.d(null);
        }
        Context context = lVar.f321304f.getContext();
        if (lVar.h() == 5) {
            qp1.b bVar = (qp1.b) lVar.f321303e;
            Intent intent = new Intent(context, (Class<?>) EditorFileUI.class);
            try {
                zk0 zk0Var = bVar.f338710m;
                if (zk0Var == null) {
                    zk0Var = bVar.f338711n;
                }
                intent.putExtra("data_item_key", zk0Var.toByteArray());
            } catch (IOException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorOtherItemHolder$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorOtherItemHolder$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            lVar.h();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
