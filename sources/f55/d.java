package f55;

import android.view.View;
import java.util.ArrayList;
import k55.t;

/* loaded from: classes12.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f226036d;

    public d(f fVar) {
        this.f226036d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/cedit/menu/OperateWindow$MyRecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null || (view.getTag() instanceof t)) {
            t tVar = (t) view.getTag();
            f fVar = this.f226036d;
            int selectionStart = fVar.f226040f.f226049i.getSelectionStart();
            int selectionEnd = fVar.f226040f.f226049i.getSelectionEnd();
            fVar.f226039e.a(view, tVar, fVar.f226040f.f226049i.getText().subSequence(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd)).toString());
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/cedit/menu/OperateWindow$MyRecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
