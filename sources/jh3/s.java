package jh3;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes13.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f280058d;

    public s(y yVar) {
        this.f280058d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hh3.e.da().ma(null);
        y yVar = this.f280058d;
        EditText editText = yVar.f280072n.f145946f;
        if (editText != null) {
            editText.setText("");
        }
        LinkedList linkedList = new LinkedList();
        synchronized (yVar) {
            yVar.f280067f = linkedList;
            yVar.notifyDataSetChanged();
        }
        if (yVar.f280074p != null) {
            j1.d().g(new ih3.g("", 1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
