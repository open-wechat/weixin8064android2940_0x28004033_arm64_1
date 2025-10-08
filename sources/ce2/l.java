package ce2;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSelectContactUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;
import wq4.s62;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23205d;

    public l(t tVar) {
        this.f23205d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f23205d;
        tVar.getClass();
        Intent intent = new Intent(tVar.getActivity(), (Class<?>) FinderLivePostSelectContactUI.class);
        intent.putExtra("KEY_PARAMS_MAX_USER_COUNT", tVar.getIntent().getIntExtra("KEY_PARAMS_MAX_USER_COUNT", 0));
        s62 s62Var = (s62) tVar.C.getCustom(2);
        if (s62Var != null) {
            intent.putExtra("KEY_PARAMS_WHITE_LIST", s62Var.toByteArray());
        }
        AppCompatActivity activity = tVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        ((tc) ((FinderLiveVisitorWhiteListUI) activity).startActivityForResult(intent)).f196675a = new g(tVar);
        tVar.getActivity().overridePendingTransition(R.anim.f34723e0, R.anim.f34573p);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
