package i52;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import java.util.ArrayList;
import wq4.yd6;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yd6 f267055d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileCardFragment f267056e;

    public d0(yd6 yd6Var, FinderProfileCardFragment finderProfileCardFragment) {
        this.f267055d = yd6Var;
        this.f267056e = finderProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$needCompleteAccountUi$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yd6 yd6Var = this.f267055d;
        if (yd6Var == null || (string = yd6Var.getString(3)) == null) {
            string = "";
        }
        if (string.length() > 0) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            oq4.l.n(this.f267056e.getActivity(), "webview", ".ui.tools.WebViewUI", intent, 31121);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$needCompleteAccountUi$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
