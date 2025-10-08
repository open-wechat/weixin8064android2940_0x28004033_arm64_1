package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorRoleUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.ay2;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class e8 extends UIComponent implements pp2.q7 {

    /* renamed from: d, reason: collision with root package name */
    public FinderRecyclerView f110628d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f110629e;

    /* renamed from: f, reason: collision with root package name */
    public ay2 f110630f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f110631g;

    /* renamed from: h, reason: collision with root package name */
    public long f110632h;

    /* renamed from: i, reason: collision with root package name */
    public long f110633i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f110634m;

    /* renamed from: n, reason: collision with root package name */
    public final di5.p f110635n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110631g = new ArrayList();
        this.f110635n = new d8(this, activity);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        ArrayList arrayList;
        LinkedList list;
        LinkedList<zx2> list2;
        this.f110634m = getActivity() instanceof FinderLiveVisitorRoleUI;
        ay2 ay2Var = (ay2) k12.b.f285577e.u1().e().getCustom(11);
        String strL = com.tencent.mm.sdk.platformtools.x8.l(ay2Var != null ? ay2Var.toByteArray() : null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            ay2 ay2Var2 = new ay2();
            try {
                ay2Var2.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strL));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                ay2Var2 = null;
            }
            this.f110630f = ay2Var2;
            if (ay2Var2 != null && (list2 = ay2Var2.getList(0)) != null) {
                for (zx2 zx2Var : list2) {
                    if (zx2Var != null) {
                        md2.m.f304115a.a(zx2Var, "SimpleUIComponent_get");
                    }
                }
            }
        }
        this.f110632h = getActivity().getIntent().getLongExtra("LIVE_ID", 0L);
        this.f110633i = getActivity().getIntent().getLongExtra("OBJECT_ID", 0L);
        this.f110628d = (FinderRecyclerView) getActivity().findViewById(R.id.i_l);
        this.f110629e = (ProgressBar) findViewById(R.id.imc);
        ay2 ay2Var3 = this.f110630f;
        if (ay2Var3 != null) {
            if ((ay2Var3 == null || (list = ay2Var3.getList(0)) == null || list.isEmpty()) ? false : true) {
                ay2 ay2Var4 = this.f110630f;
                LinkedList list3 = ay2Var4 != null ? ay2Var4.getList(0) : null;
                FinderRecyclerView finderRecyclerView = this.f110628d;
                if (list3 != null && finderRecyclerView != null) {
                    Iterator it = list3.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        arrayList = this.f110631g;
                        if (!zHasNext) {
                            break;
                        }
                        zx2 zx2Var2 = (zx2) it.next();
                        kotlin.jvm.internal.o.d(zx2Var2);
                        arrayList.add(new a8(zx2Var2));
                    }
                    finderRecyclerView.setLayoutManager(new FinderLinearLayoutManager(getActivity()));
                    finderRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.viewmodel.FinderLiveVisitorGameRankSwitchUIC$onCreate$1$2
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            if (type == a8.class.hashCode()) {
                                return new z7(this.this$0.f110635n);
                            }
                            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
                            return new com.tencent.mm.plugin.finder.convert.l2();
                        }
                    }, arrayList, false));
                    androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(getActivity(), 1);
                    i0Var.h(getActivity().getResources().getDrawable(R.drawable.f38449z1));
                    finderRecyclerView.N(i0Var);
                }
            }
        }
        if (this.f110634m) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.jd((yc2.p0) mVarC, 4, null, 0, 6, null);
        }
    }
}
