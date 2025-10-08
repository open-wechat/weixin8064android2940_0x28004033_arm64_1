package pm1;

import android.view.View;
import com.tencent.mm.R;
import gm1.t0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f328729d;

    public a(d dVar) {
        this.f328729d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.kga) {
            d dVar = this.f328729d;
            if (dVar.f328740j.isChecked()) {
                c cVar = dVar.f328744n;
                if (cVar != null) {
                    t0.sa().b(((f) cVar).f328749a.f89315e.g(), 1, 1, 1);
                }
            } else {
                c cVar2 = dVar.f328744n;
                if (cVar2 != null) {
                    t0.sa().b(((f) cVar2).f328749a.f89315e.g(), 0, 1, 1);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
