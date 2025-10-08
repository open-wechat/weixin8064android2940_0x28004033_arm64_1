package ke2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import md2.k4;
import od2.d7;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.x0;
import pp2.qa;
import s65.a1;
import wq4.p4;
import wq4.rl;
import wq4.tp1;
import wq4.y36;
import yc2.i4;
import yc2.q3;

/* loaded from: classes9.dex */
public final class j extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final k72.r0 H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public View f288875J;
    public TabLayout K;
    public ViewPager L;
    public a M;
    public x N;
    public int P;
    public ConstraintLayout Q;
    public final Set R;
    public final Map S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, k72.r0 controller, int i16) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = controller;
        this.I = i16;
        this.R = new LinkedHashSet();
        this.S = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Q(ke2.j r26, kotlin.coroutines.Continuation r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ke2.j.Q(ke2.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void R(j jVar) {
        TabLayout tabLayout = jVar.K;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(tabLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tabLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(tabLayout, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewPager viewPager = jVar.L;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewPager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewPager.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewPager, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        x xVar = jVar.N;
        if (xVar != null) {
            xVar.d();
        }
        jVar.T();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) throws JSONException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        P();
        this.f288875J = rootView;
        View viewFindViewById = rootView.findViewById(R.id.f43528s91);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.K = (TabLayout) viewFindViewById;
        View view = this.f288875J;
        if (view == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.s_w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.L = (ViewPager) viewFindViewById2;
        View view2 = this.f288875J;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        this.Q = (ConstraintLayout) view2.findViewById(R.id.rfr);
        this.N = new x(rootView, this.E, this.H, this.I, new c(this), new d(this));
        if (k4.f304092a.B1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.R1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("element", 1);
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434358i2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 1);
        jSONObject2.put("element", 1);
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void E() {
        super.E();
        x xVar = this.N;
        if (xVar != null) {
            xVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        x xVar = this.N;
        if (xVar != null) {
            xVar.d();
        }
    }

    public final void S(boolean z16) {
        View view;
        Object obj;
        d0 d0Var;
        TabLayout tabLayout = this.K;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        int tabCount = tabLayout.getTabCount();
        for (int i16 = 0; i16 < tabCount; i16++) {
            Map map = this.S;
            if (map.containsKey(Integer.valueOf(i16))) {
                view = (View) ((LinkedHashMap) map).get(Integer.valueOf(i16));
            } else {
                TabLayout tabLayout2 = this.K;
                if (tabLayout2 == null) {
                    kotlin.jvm.internal.o.o("tabLayout");
                    throw null;
                }
                ea.i iVarK = tabLayout2.k(i16);
                try {
                    Field declaredField = ea.i.class.getDeclaredField("h");
                    kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
                    declaredField.setAccessible(true);
                    obj = declaredField.get(iVarK);
                } catch (Exception unused) {
                }
                View view2 = obj instanceof View ? (View) obj : null;
                map.put(Integer.valueOf(i16), view2);
                view = view2;
            }
            if (view != null) {
                int iWidth = ah0.v.q(view).width();
                int width = view.getWidth();
                if (iWidth > width) {
                    iWidth = width;
                }
                boolean z17 = iWidth >= view.getWidth() / 3;
                Set set = this.R;
                if (!z17) {
                    set.remove(Integer.valueOf(i16));
                } else if (z16 || !set.contains(Integer.valueOf(i16))) {
                    set.add(Integer.valueOf(i16));
                    a aVar = this.M;
                    if (aVar != null && (d0Var = (d0) aVar.f288830f.get(i16)) != null) {
                        rl rlVar = d0Var.f288854q;
                        int i17 = rlVar.f409145d;
                        String board_name = rlVar.f409146e;
                        kotlin.jvm.internal.o.f(board_name, "board_name");
                        d0Var.a(1, i17, board_name, null, null);
                    }
                }
            }
        }
    }

    public final void T() {
        RecyclerView songRv;
        a aVar = this.M;
        if (aVar != null) {
            x0 it = ji5.p.l(0, aVar.getCount()).iterator();
            while (((ji5.j) it).f280347f) {
                int iB = it.b();
                d0 d0Var = (d0) aVar.f288830f.get(iB);
                if (d0Var != null && (songRv = d0Var.getSongRv()) != null) {
                    int i16 = iB == this.P ? 0 : 8;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList);
                    ie0.a.d(songRv, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    songRv.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(songRv, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongPanel", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    songRv.setNestedScrollingEnabled(iB == this.P);
                }
            }
        }
    }

    public final void U(int i16, LinkedList linkedList, int i17, tp1 tp1Var) {
        ArrayList arrayList;
        this.P = i16;
        a aVar = this.M;
        d0 d0Var = aVar != null ? (d0) aVar.f288830f.get(i16) : null;
        Object obj = linkedList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        rl rlVar = (rl) obj;
        rl rlVar2 = (rl) ph5.n0.Y(linkedList, i16);
        if (rlVar2 != null) {
            if (d0Var != null) {
                kotlinx.coroutines.x0 x0Var = this.E;
                k72.r0 controller = this.H;
                kotlin.jvm.internal.o.g(controller, "controller");
                if (!d0Var.f288847g) {
                    d0Var.f288847g = true;
                    d0Var.f288845e = controller;
                    LinkedList linkedList2 = rlVar2.f409147f;
                    Collection collection = linkedList2 == null ? ph5.p0.f327427d : linkedList2;
                    ScrollView scrollView = d0Var.f288850m;
                    boolean z16 = false;
                    int i18 = collection.isEmpty() ^ true ? 0 : 8;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i18));
                    Collections.reverse(arrayList2);
                    ie0.a.d(scrollView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongTabView", "initSubTabs", "(Ljava/util/List;ILcom/tencent/mm/protocal/protobuf/FinderLiveKtvGetMusicBoardResponse;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    scrollView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(scrollView, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongTabView", "initSubTabs", "(Ljava/util/List;ILcom/tencent/mm/protocal/protobuf/FinderLiveKtvGetMusicBoardResponse;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    int i19 = 0;
                    for (Object obj2 : collection) {
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        y36 y36Var = (y36) obj2;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(d0Var.getContext());
                        LinearLayout linearLayout = d0Var.f288851n;
                        View viewInflate = layoutInflaterFrom.inflate(R.layout.dsq, linearLayout, z16);
                        ((TextView) viewInflate.findViewById(R.id.s9r)).setText(y36Var.f414878e);
                        linearLayout.addView(viewInflate);
                        rl rlVar3 = d0Var.f288854q;
                        int i27 = rlVar3.f409145d;
                        String board_name = rlVar3.f409146e;
                        kotlin.jvm.internal.o.f(board_name, "board_name");
                        d0Var.a(1, i27, board_name, Integer.valueOf(y36Var.f414877d), y36Var.f414878e);
                        viewInflate.setOnClickListener(new y(d0Var, i19, x0Var));
                        i19 = i26;
                        z16 = false;
                    }
                    d0Var.b(i17, tp1Var, x0Var);
                    d0Var.f288849i = new bv(d0Var, controller, x0Var, null);
                    StringBuilder sb6 = new StringBuilder("init tab ");
                    sb6.append(rlVar2.f409146e);
                    sb6.append(", sub tab ");
                    if (linkedList2 != null) {
                        arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
                        Iterator it = linkedList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((y36) it.next()).f414878e);
                        }
                    } else {
                        arrayList = null;
                    }
                    sb6.append(arrayList);
                    m2.j("FinderLiveRequestSongTabView", sb6.toString(), null);
                    Context context = d0Var.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d7 d7Var = new d7(context, controller, d0Var.f288844d);
                    d0Var.f288846f = d7Var;
                    d7Var.f318087p = rlVar2;
                    d7Var.f318085n = p4.AddSongSourceType_MusicBoard;
                    RecyclerView recyclerView = d0Var.f288848h;
                    recyclerView.setAdapter(d7Var);
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    a1.g(recyclerView, new z(d0Var));
                    bv bvVar = d0Var.f288849i;
                    if (bvVar != null) {
                        a0 a0Var = new a0(controller, d0Var, null);
                        b0 b0Var = new b0(d0Var);
                        bvVar.f111376l = a0Var;
                        bvVar.f111377m = b0Var;
                    }
                }
            }
            if (d0Var != null) {
                int i28 = rlVar.f409145d;
                String board_name2 = rlVar.f409146e;
                kotlin.jvm.internal.o.f(board_name2, "board_name");
                int i29 = d0.f288843r;
                d0Var.a(2, i28, board_name2, null, null);
            }
            S(true);
        }
        T();
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        x xVar = this.N;
        if (xVar != null) {
            xVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void f() {
        kotlinx.coroutines.x0 x0Var = this.E;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new b(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dsh;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.mnb);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
