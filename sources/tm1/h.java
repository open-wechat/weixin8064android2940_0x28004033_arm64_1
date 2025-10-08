package tm1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes13.dex */
public class h implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f365783d;

    public h(i iVar) {
        this.f365783d = iVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardBaseCodeView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getId() == R.id.c0u) {
            i iVar = this.f365783d;
            com.tencent.mm.sdk.platformtools.b0.d(iVar.f365787b, null, iVar.f365789d.q0().f416322o, null);
            e1.S(iVar.f365787b, ((com.tencent.mm.plugin.card.ui.b0) iVar.f365826a).g(R.string.f46332st));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/card/ui/view/CardBaseCodeView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
