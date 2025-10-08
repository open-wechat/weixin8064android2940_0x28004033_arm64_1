package tm1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes6.dex */
public class j implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ cm1.j f365798d;

    /* renamed from: e */
    public final /* synthetic */ l f365799e;

    public j(l lVar, cm1.j jVar) {
        this.f365799e = lVar;
        this.f365798d = jVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getId() == R.id.c0u) {
            l lVar = this.f365799e;
            com.tencent.mm.sdk.platformtools.b0.d(lVar.f365825b, null, this.f365798d.q0().f416322o, null);
            e1.S(lVar.f365825b, rj.v.a(R.string.st));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
