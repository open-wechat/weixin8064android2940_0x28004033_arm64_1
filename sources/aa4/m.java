package aa4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.ma6;

/* loaded from: classes9.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f2107d;

    /* renamed from: e */
    public final /* synthetic */ ma6 f2108e;

    public m(q qVar, p pVar, ma6 ma6Var) {
        this.f2107d = pVar;
        this.f2108e = ma6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.TopStory.MorePopupWindow", "onClick favorite", null);
        p pVar = this.f2107d;
        if (pVar != null) {
            pVar.c(this.f2108e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/MorePopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
