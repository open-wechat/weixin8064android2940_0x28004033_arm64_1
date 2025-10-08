package dq4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.FMessageListView;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes7.dex */
public class p implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f215591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FMessageListView f215592e;

    public p(FMessageListView fMessageListView, r rVar) {
        this.f215592e = fMessageListView;
        this.f215591d = rVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/preference/FMessageListView$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        FMessageListView fMessageListView = this.f215592e;
        e1.e(fMessageListView.getContext(), null, new String[]{fMessageListView.getContext().getString(R.string.b1i)}, null, null, new o(this));
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/preference/FMessageListView$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
