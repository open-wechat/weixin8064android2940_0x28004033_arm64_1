package op1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorImageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f321294d;

    public c(d dVar) {
        this.f321294d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorImageItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f321294d;
        Intent intent = new Intent(dVar.f321304f.getContext(), (Class<?>) EditorImageUI.class);
        String str = dVar.f321303e.f338697a;
        if (str != null) {
            intent.putExtra("key_detail_data_id", str);
        }
        Context context = dVar.f321304f.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorImageItemHolder$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorImageItemHolder$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorImageItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
