package od2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f5 f318019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5 f318020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f6 f318021f;

    public b6(f5 f5Var, u5 u5Var, f6 f6Var) {
        this.f318019d = f5Var;
        this.f318020e = u5Var;
        this.f318021f = f6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        LinkedList list;
        f5 f5Var = this.f318019d;
        th1 th1Var = f5Var.f318127a;
        boolean z16 = (th1Var == null || (list = th1Var.getList(11)) == null || list.isEmpty()) ? false : true;
        u5 u5Var = this.f318020e;
        if (!z16) {
            u5Var.f318614g.setText("");
            u5Var.f318614g.setVisibility(8);
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        View view = u5Var.f318611d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        TextView textView = u5Var.f318614g;
        int iZ0 = k4Var.Z0((ViewGroup) view, new int[]{textView.getId()});
        ud2.c1 c1Var = ud2.c1.f372194a;
        TextView textView2 = u5Var.f318614g;
        Context context = u5Var.itemView.getContext();
        th1 th1Var2 = f5Var.f318127a;
        LinkedList list2 = th1Var2.getList(11);
        int[] iArr = {2, 4, 5, 13, 14, 17, 15, 16, 19};
        int iOrdinal = this.f318021f.f318135d.ordinal();
        ud2.g2 g2Var = iOrdinal != 1 ? iOrdinal != 2 ? ud2.g2.f372234i : ud2.g2.f372233h : ud2.g2.f372232g;
        kotlin.jvm.internal.o.d(context);
        oh5.l lVarC = ud2.c1.c(c1Var, textView2, context, " ", list2, iArr, g2Var, null, 3, Integer.valueOf(iZ0), null, 576, null);
        textView.setText((CharSequence) lVarC.f319907d);
        textView.setVisibility(0);
        if (((List) lVarC.f319908e).isEmpty()) {
            zd2.p0 p0Var = zd2.v0.f444116j6;
            LinkedList list3 = th1Var2.getList(11);
            StringBuilder sb6 = new StringBuilder();
            FinderContact finderContact = (FinderContact) th1Var2.getCustom(0);
            sb6.append(finderContact != null ? finderContact.getNickname() : null);
            sb6.append(",setRewardMember");
            p0Var.b(list3, sb6.toString());
        }
    }
}
