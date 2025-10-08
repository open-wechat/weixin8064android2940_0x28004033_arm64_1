package ie2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import md2.k4;
import oe2.m1;
import oe2.o1;
import oe2.p1;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import qb2.fd;
import qb2.nc;
import wq4.kw3;
import wq4.lw3;
import wq4.sc1;

/* loaded from: classes3.dex */
public final class x implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269593a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269594b;

    /* renamed from: c, reason: collision with root package name */
    public int f269595c;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        String string;
        String str;
        boolean z16;
        ?? r142;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269593a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269594b = (TextView) viewFindViewById2;
        oh5.g gVarA = oh5.h.a(new w(rootView));
        View viewFindViewById3 = rootView.findViewById(R.id.f40211b23);
        TextView textView = this.f269594b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view = this.f269593a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        Object objB = liveMsg.B();
        sc1 sc1Var = objB instanceof sc1 ? (sc1) objB : null;
        if (sc1Var != null) {
            m2.j("Finder.LiveCommentPlugin_BulletNew_View", "like bullet msg: " + ah0.b0.g(sc1Var), null);
            LinkedList list = sc1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getMerged_msg_list(...)");
            int i16 = 0;
            int i17 = 0;
            for (Object obj : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (((kw3) obj).getInteger(0) == this.f269595c) {
                    i16 = i18;
                }
                i17 = i18;
            }
            kw3 kw3Var = (kw3) sc1Var.getCustom(0);
            this.f269595c = kw3Var != null ? kw3Var.getInteger(0) : 0;
            kw3 kw3Var2 = i16 >= 0 && i16 < sc1Var.getList(1).size() ? (kw3) sc1Var.getList(1).get(i16) : (kw3) sc1Var.getCustom(0);
            if (kw3Var2 != null) {
                m2.j("Finder.LiveCommentPlugin_BulletNew_View", "like bullet chosen msg: " + ah0.b0.g(kw3Var2), null);
                LinkedList list2 = kw3Var2.getList(1);
                kotlin.jvm.internal.o.f(list2, "getUser_info_list(...)");
                lw3 lw3Var = (lw3) ph5.n0.X(list2);
                if (lw3Var == null || (string = lw3Var.getString(0)) == null) {
                    string = "";
                }
                String str2 = string;
                nc ncVar = nc.f334681a;
                tb2.e eVar = nc.E;
                if (eVar != null ? k4.f304092a.C1(eVar) : false) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    str = str2;
                    z16 = false;
                    ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    oh5.n nVar = (oh5.n) gVarA;
                    for (ImageView imageView : (ImageView[]) nVar.getValue()) {
                        imageView.setVisibility(8);
                    }
                    r142 = 1;
                    LinkedList list3 = kw3Var2.getList(1);
                    kotlin.jvm.internal.o.f(list3, "getUser_info_list(...)");
                    int i19 = 0;
                    for (Object obj2 : ph5.n0.J0(list3, 3)) {
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        lw3 lw3Var2 = (lw3) obj2;
                        ImageView imageView2 = ((ImageView[]) nVar.getValue())[i19];
                        imageView2.setVisibility(0);
                        int integer = lw3Var2.getInteger(2);
                        d05.u uVar = d05.u.f207372a;
                        oh5.l lVar = integer == 3 ? new oh5.l(new m1((ij0.e) ((oh5.n) ((p3) ((r4) uVar.e(f5.class).c(r4.class))).K).getValue()), o1.f319029h) : new oh5.l(new m1((ij0.e) ((oh5.n) ((p3) ((r4) uVar.e(f5.class).c(r4.class))).L).getValue()), o1.f319033o);
                        ((fj0.d) lVar.f319907d).c(new oe2.w(lw3Var2.getString(1), f40.X), imageView2, p1.f319052a.h((o1) lVar.f319908e));
                        i19 = i26;
                    }
                } else {
                    str = str2;
                    z16 = false;
                    r142 = 1;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                String strG1 = k4.f304092a.g1(str, 6, r142);
                if (kw3Var2.getInteger(2) > r142) {
                    TextView textView2 = this.f269594b;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("bulletContentTv");
                        throw null;
                    }
                    View view2 = this.f269593a;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("bulletContent");
                        throw null;
                    }
                    textView2.setText(view2.getContext().getString(R.string.f47491dm1, strG1, Integer.valueOf(kw3Var2.getInteger(2))));
                    he2.l.f260848a.c(r142, r142);
                } else {
                    TextView textView3 = this.f269594b;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("bulletContentTv");
                        throw null;
                    }
                    View view3 = this.f269593a;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("bulletContent");
                        throw null;
                    }
                    textView3.setText(view3.getContext().getString(R.string.f47492dm2, strG1));
                    he2.l.f260848a.c(r142, z16);
                }
            }
        }
        return rootView;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dex;
    }
}
