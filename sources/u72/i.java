package u72;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f370736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f370737e;

    public i(c0 c0Var, m mVar) {
        this.f370736d = c0Var;
        this.f370737e = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/view/LiveQuestBottomSheet$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f370736d.f292771d = true;
        m mVar = this.f370737e;
        di5.l lVar = mVar.f370748f;
        if (lVar != null) {
            lVar.invoke(mVar.a().f370726e);
        }
        i1 i1Var = mVar.f370750h;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/view/LiveQuestBottomSheet$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
