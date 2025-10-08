package j72;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import tw4.u7;
import wq4.hb4;
import wq4.xs1;
import y62.fl;

/* loaded from: classes3.dex */
public final class o1 {

    /* renamed from: a */
    public final View f278288a;

    /* renamed from: b */
    public final fl f278289b;

    /* renamed from: c */
    public final String f278290c;

    /* renamed from: d */
    public boolean f278291d;

    /* renamed from: e */
    public final ArrayList f278292e;

    /* renamed from: f */
    public TextView f278293f;

    /* renamed from: g */
    public TextView f278294g;

    /* renamed from: h */
    public ImageView f278295h;

    /* renamed from: i */
    public RecyclerView f278296i;

    public o1(View root, fl controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278288a = root;
        this.f278289b = controller;
        this.f278290c = "Finder.MileStoneMainWidget";
        this.f278292e = new ArrayList();
    }

    public static final boolean a(o1 o1Var) {
        o1Var.getClass();
        if (!k4.f304092a.A1()) {
            return true;
        }
        View view = o1Var.f278288a;
        u7.m(view.getContext(), view.getContext().getResources().getString(R.string.dw9));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    public final void b(xs1 metaInfo, boolean z16, boolean z17) {
        Integer num;
        View view;
        kotlin.jvm.internal.o.g(metaInfo, "metaInfo");
        View view2 = this.f278288a;
        View viewFindViewById = view2.findViewById(R.id.j8w);
        View viewFindViewById2 = view2.findViewById(R.id.r3i);
        View viewFindViewById3 = view2.findViewById(R.id.p_0);
        ?? r132 = 0;
        if (viewFindViewById == null) {
            num = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            num = 0;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 == null) {
            view = viewFindViewById3;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            viewFindViewById2 = viewFindViewById2;
            view = viewFindViewById3;
            r132 = 0;
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (view != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(r132)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z17) {
            kotlin.jvm.internal.o.d(viewFindViewById2);
            kotlin.jvm.internal.o.d(viewFindViewById);
            this.f278289b.Q3(viewFindViewById2, viewFindViewById, r132);
        }
        String str = "initViews " + this.f278291d;
        String str2 = this.f278290c;
        m2.j(str2, str, null);
        if (!this.f278291d) {
            this.f278291d = true;
            View viewFindViewById4 = view2.findViewById(R.id.bys);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(new x0(this));
            }
            View viewFindViewById5 = view2.findViewById(R.id.j8w);
            this.f278293f = viewFindViewById5 != null ? (TextView) viewFindViewById5.findViewById(R.id.odf) : null;
            this.f278294g = viewFindViewById5 != null ? (TextView) viewFindViewById5.findViewById(R.id.cut) : null;
            this.f278296i = viewFindViewById5 != null ? (RecyclerView) viewFindViewById5.findViewById(R.id.iry) : null;
            this.f278295h = (ImageView) view2.findViewById(R.id.fgx);
            TextView textView = this.f278293f;
            if (textView != null) {
                sj.a(textView);
            }
            RecyclerView recyclerView = this.f278296i;
            if (recyclerView != 0) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                recyclerView.setNestedScrollingEnabled(r132);
                recyclerView.setAdapter(new h1(this));
            }
        }
        d(metaInfo);
        if (z16) {
            LinkedList infos = metaInfo.f414607d;
            kotlin.jvm.internal.o.f(infos, "infos");
            Iterator it = infos.iterator();
            int i16 = r132;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                int i17 = ((hb4) it.next()).f400710g;
                if ((i17 == 2 || i17 == 3) ? true : r132) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0) {
                m2.j(str2, "autoScroll index:" + i16, null);
                RecyclerView recyclerView2 = this.f278296i;
                Object layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(num);
                    arrayList4.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList4);
                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                    ie0.a.d(linearLayoutManager2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    linearLayoutManager.P(((Integer) arrayList4.get(r132)).intValue(), ((Integer) arrayList4.get(1)).intValue());
                    ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget", "refreshMainContent", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryMetaInfo;ZZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                }
            } else {
                m2.j(str2, "autoScroll index:" + i16 + " invalid", null);
            }
        }
        TextView textView2 = this.f278293f;
        if (textView2 != null) {
            ld2.d2.e(textView2, 3);
        }
        TextView textView3 = this.f278294g;
        if (textView3 != null) {
            ld2.d2.e(textView3, 4);
        }
        View viewFindViewById6 = view2.findViewById(R.id.df6);
        if (viewFindViewById6 != null) {
            ld2.d2.f(viewFindViewById6, 1, r132);
        }
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.bys);
        if (weImageView != null) {
            ld2.d2.c(weImageView, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(wq4.hb4 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.o1.c(wq4.hb4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(xs1 metaInfo) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(metaInfo, "metaInfo");
        TextView textView = this.f278293f;
        if (textView != null) {
            String str = metaInfo.f414611h;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        TextView textView2 = this.f278294g;
        if (textView2 != null) {
            String str2 = metaInfo.f414612i;
            textView2.setText(str2 != null ? str2 : "");
        }
        ImageView imageView = this.f278295h;
        if (imageView != null) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(metaInfo.f414613m, f40.f119621e));
            n1 n1Var = new n1(this, imageView);
            cVarA.getClass();
            cVarA.f247285d = n1Var;
            cVarA.f();
        }
        ArrayList arrayList = this.f278292e;
        arrayList.clear();
        arrayList.addAll(metaInfo.f414607d);
        RecyclerView recyclerView = this.f278296i;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}
