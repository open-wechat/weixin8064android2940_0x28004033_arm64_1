package od2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f5 f318079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j5 f318080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f6 f318081f;

    public d6(f5 f5Var, j5 j5Var, f6 f6Var) {
        this.f318079d = f5Var;
        this.f318080e = j5Var;
        this.f318081f = f6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderContact finderContact;
        FinderContact finderContact2;
        LinkedList list;
        f5 f5Var = this.f318079d;
        th1 th1Var = f5Var.f318127a;
        boolean z16 = (th1Var == null || (list = th1Var.getList(11)) == null || list.isEmpty()) ? false : true;
        th1 th1Var2 = f5Var.f318127a;
        f6 f6Var = this.f318081f;
        String nickname = null;
        j5 j5Var = this.f318080e;
        if (!z16) {
            j5Var.f318300p.setText("");
            j5Var.f318300p.setVisibility(8);
            String str = f6Var.f318143o;
            StringBuilder sb6 = new StringBuilder();
            sb6.append((th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact.getNickname());
            sb6.append(" badge_infos is empty!");
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            j5Var.itemView.setTag(R.id.e6j, "");
            return;
        }
        ViewParent parent = j5Var.f318300p.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        TextView textView = j5Var.f318300p;
        Integer numValueOf = viewGroup != null ? Integer.valueOf(md2.k4.f304092a.Z0(viewGroup, new int[]{textView.getId(), j5Var.f318302r.getId()})) : null;
        ud2.c1 c1Var = ud2.c1.f372194a;
        TextView textView2 = j5Var.f318300p;
        Context context = j5Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        LinkedList list2 = th1Var2.getList(11);
        int[] iArr = {2, 4, 5, 10, 13, 14, 17, 15, 16, 9, 12, 19};
        int iOrdinal = f6Var.f318135d.ordinal();
        oh5.l lVarC = ud2.c1.c(c1Var, textView2, context, " ", list2, iArr, iOrdinal != 1 ? iOrdinal != 2 ? ud2.g2.f372234i : ud2.g2.f372233h : ud2.g2.f372232g, null, 4, numValueOf, null, 576, null);
        Object obj = lVarC.f319907d;
        textView.setText((CharSequence) obj);
        textView.setVisibility(0);
        if (((List) lVarC.f319908e).isEmpty()) {
            zd2.p0 p0Var = zd2.v0.f444116j6;
            LinkedList list3 = th1Var2.getList(11);
            StringBuilder sb7 = new StringBuilder();
            if (th1Var2 != null && (finderContact2 = (FinderContact) th1Var2.getCustom(0)) != null) {
                nickname = finderContact2.getNickname();
            }
            sb7.append(nickname);
            sb7.append(",setUserItem");
            p0Var.b(list3, sb7.toString());
        }
        j5Var.itemView.setTag(R.id.e6j, obj);
    }
}
