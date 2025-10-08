package r55;

import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f342626d;

    public l(t tVar) {
        this.f342626d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/textview/SelectableTextHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk.a("SelectableTextHelper", "onClick", new Object[0]);
        t tVar = this.f342626d;
        View.OnClickListener onClickListener = tVar.f342669k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        tVar.H = true;
        tVar.I = true;
        tVar.f();
        tVar.h();
        r rVar = tVar.f342665g;
        if (rVar != null) {
            rVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/textview/SelectableTextHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
