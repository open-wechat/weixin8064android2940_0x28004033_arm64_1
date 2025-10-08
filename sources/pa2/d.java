package pa2;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f326136d;

    public d(j jVar) {
        this.f326136d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget$initSearchLogin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f326136d;
        EditText editText = jVar.f326146e;
        if (editText != null) {
            editText.setText("");
        }
        jVar.f326154m.clear();
        jVar.getClass();
        jVar.a().notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget$initSearchLogin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
