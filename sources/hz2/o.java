package hz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginFirst f265837d;

    public o(KidsWatchLoginFirst kidsWatchLoginFirst) {
        this.f265837d = kidsWatchLoginFirst;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KidsWatchLoginFirst kidsWatchLoginFirst = this.f265837d;
        e1.j(kidsWatchLoginFirst.getContext(), R.string.g7d, R.string.g7e, R.string.f46329sq, R.string.f46319sg, new n(kidsWatchLoginFirst), null);
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
