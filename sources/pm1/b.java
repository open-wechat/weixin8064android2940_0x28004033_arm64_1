package pm1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes6.dex */
public class b implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f328730d;

    public b(d dVar) {
        this.f328730d = dVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeController$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getId() == R.id.c0u) {
            d dVar = this.f328730d;
            b0.d(dVar.f328732b, null, dVar.f328741k.q0().f416322o, null);
            MMActivity mMActivity = dVar.f328732b;
            e1.S(mMActivity, mMActivity.getString(R.string.f46332st));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeController$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
