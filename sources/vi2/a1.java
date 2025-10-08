package vi2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.sy4;

/* loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f382178d;

    public a1(g1 g1Var) {
        this.f382178d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkGoodsVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vm2.c cVar = vm2.m.f384655s;
        g1 g1Var = this.f382178d;
        cVar.a(g1Var.getActivity(), true, false);
        String username = g1Var.f382257m;
        kotlin.jvm.internal.o.g(username, "username");
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, username, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_extFlag : 0;
        boolean z16 = (4194304 & i16) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("LogPost.FinderPostChecker", "checkWindowProductSpam extFlag:" + i16 + ", ret " + z16, null);
        if (z16) {
            g1Var.getClass();
            sy4 sy4Var = (sy4) bVar.u1().e().getCustom(16);
            if (sy4Var == null || (string = sy4Var.getString(0)) == null) {
                string = "";
            }
            tw4.e1.D(g1Var.getActivity(), string, "", g1Var.getActivity().getString(R.string.f46425vi), true, null);
        } else {
            g1Var.E3(1);
            di5.a aVar = g1Var.f382256i;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkGoodsVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
