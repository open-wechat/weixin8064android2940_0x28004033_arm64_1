package k22;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f285833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f285834e;

    public t(EditText editText, s0 s0Var) {
        this.f285833d = editText;
        this.f285834e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Editable editableNewEditable = Editable.Factory.getInstance().newEditable("");
        EditText editText = this.f285833d;
        editText.setText(editableNewEditable);
        editText.setHint(this.f285834e.f20431e.getString(R.string.f47861m13));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
