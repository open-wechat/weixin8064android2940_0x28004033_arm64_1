package aa4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.ma6;

/* loaded from: classes9.dex */
public class n implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f2109d;

    /* renamed from: e */
    public final /* synthetic */ ma6 f2110e;

    public n(q qVar, p pVar, ma6 ma6Var) {
        this.f2109d = pVar;
        this.f2110e = ma6Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        m2.j("MicroMsg.TopStory.MorePopupWindow", "onLongClick favorite", null);
        p pVar = this.f2109d;
        if (pVar != null) {
            pVar.b(this.f2110e);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
