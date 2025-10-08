package hz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.model.KidsWatchAcctInfo;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchCardLayout;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;
import java.util.ArrayList;
import tw4.e1;
import wq4.pu3;

/* loaded from: classes12.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265827d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f265828e;

    /* renamed from: f */
    public final /* synthetic */ int f265829f;

    public g(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI, ArrayList arrayList, int i16) {
        this.f265827d = kidsWatchLoginCardChooseUI;
        this.f265828e = arrayList;
        this.f265829f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object obj = this.f265828e.get(this.f265829f);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        KidsWatchAcctInfo kidsWatchAcctInfo = (KidsWatchAcctInfo) obj;
        int i16 = KidsWatchLoginCardChooseUI.f134636p;
        KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI = this.f265827d;
        kidsWatchLoginCardChooseUI.getClass();
        pu3 pu3Var = new pu3();
        pu3Var.f407647d = kidsWatchAcctInfo.f134625g;
        pu3Var.f407648e = kidsWatchAcctInfo.f134623e;
        pu3Var.f407649f = kidsWatchAcctInfo.f134624f;
        pu3Var.f407650g = kidsWatchAcctInfo.f134626h;
        pu3Var.f407651h = kidsWatchAcctInfo.f134622d;
        kidsWatchLoginCardChooseUI.f134643n = pu3Var;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchCardLayout");
        if (((KidsWatchCardLayout) view).f134627d) {
            e1.z(kidsWatchLoginCardChooseUI.getContext(), kidsWatchLoginCardChooseUI.getString(R.string.g7i), "", kidsWatchLoginCardChooseUI.getString(R.string.g7h), kidsWatchLoginCardChooseUI.getString(R.string.g7g), new f(kidsWatchLoginCardChooseUI), null);
        } else {
            pu3 pu3Var2 = kidsWatchLoginCardChooseUI.f134643n;
            kotlin.jvm.internal.o.d(pu3Var2);
            kidsWatchLoginCardChooseUI.L6(pu3Var2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
