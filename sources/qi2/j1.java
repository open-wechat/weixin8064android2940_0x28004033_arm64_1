package qi2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.k2;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.playlist.z1;
import com.tencent.mm.plugin.finder.storage.fd0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.w6;
import gl.y4;
import j42.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import to2.e2;
import to2.f2;
import to2.i2;
import wq4.ag2;

/* loaded from: classes2.dex */
public final class j1 extends UIComponent {

    /* renamed from: d */
    public i1 f337366d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.di3;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Set set;
        Set set2;
        this.f337366d = new i1(getContext());
        Activity context = getContext();
        i1 i1Var = this.f337366d;
        if (i1Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        l1 l1Var = new l1(context, i1Var);
        i1 i1Var2 = this.f337366d;
        if (i1Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ag2 ag2Var = new ag2();
        Activity activity = i1Var2.f337336a;
        com.tencent.mm.protobuf.f from = ag2Var.parseFrom(activity.getIntent().getByteArrayExtra("paid_collection_info"));
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPaidCollectionInfo");
        m mVar = new m((ag2) from);
        i1Var2.f337341f = mVar;
        m2.j("Finder.FinderPaidCollectionPresenter", "collectionTopicId %s", ah0.v.t(mVar.m()));
        m mVar2 = i1Var2.f337341f;
        if ((mVar2 == null || mVar2.g()) ? false : true) {
            m mVar3 = i1Var2.f337341f;
            if (!kotlin.jvm.internal.o.b(mVar3 != null ? mVar3.o() : null, np2.c.e(activity))) {
                d05.z zVar = d05.z.f207384a;
                boolean z16 = activity instanceof AppCompatActivity;
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                u0 u0Var = (u0) zVar.a(appCompatActivity).e(u0.class);
                di5.a aVar = i1Var2.f337344i;
                if (u0Var != null && (set2 = u0Var.f337445m) != null) {
                    set2.remove(aVar);
                }
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                u0 u0Var2 = (u0) zVar.a(appCompatActivity).e(u0.class);
                if (u0Var2 != null && (set = u0Var2.f337445m) != null) {
                    set.add(aVar);
                }
            }
        }
        i1Var2.f337338c = l1Var;
        Activity activity2 = l1Var.f337386a;
        View viewFindViewById = activity2.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        l1Var.f337388c = (FinderRefreshLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(activity2, null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        l1Var.d().D(finderProfileLoaderMoreFooter);
        View viewFindViewById2 = activity2.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        l1Var.f337389d = (WxRecyclerView) viewFindViewById2;
        l1Var.b().setHasFixedSize(true);
        l1Var.b().setItemViewCacheSize(4);
        k2 itemAnimator = l1Var.b().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        l1Var.b().setLayoutManager(new FinderLinearLayoutManager(activity2));
        WxRecyclerView wxRecyclerViewB = l1Var.b();
        i1 i1Var3 = l1Var.f337387b;
        i1Var3.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.paidcollection.FinderPaidCollectionPresenter$getAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == a2.class.getName().hashCode()) {
                    return new z1(false, false, true, false, 11, null);
                }
                k.a("Finder.FinderPaidCollectionPresenter", type);
                return new l2();
            }
        }, i1Var3.f337337b, false);
        i1Var3.f337339d = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new w0(i1Var3);
        wxRecyclerViewB.setAdapter(wxRecyclerAdapter);
        View viewFindViewById3 = activity2.findViewById(R.id.kxr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        l1Var.f337390e = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = activity2.findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        l1Var.f337391f = viewFindViewById4;
        View viewFindViewById5 = activity2.findViewById(R.id.oao);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        l1Var.f337392g = viewFindViewById5;
        View viewFindViewById6 = activity2.findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        l1Var.f337393h = viewFindViewById6;
        l1 l1Var2 = i1Var2.f337338c;
        if (l1Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l1Var2.d().setOnSimpleAction(new z0(i1Var2));
        l1 l1Var3 = i1Var2.f337338c;
        if (l1Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l1Var3.e();
        fd0 fd0VarFe = ((w6) bv4.n0.c(w6.class)).Fe();
        m mVar4 = i1Var2.f337341f;
        long jM = mVar4 != null ? mVar4.m() : 0L;
        fd0VarFe.getClass();
        if (jM != 0) {
            lt4.i0 i0Var = y4.f253760o;
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            lt4.h0 h0VarI = y4.f253763r.i(Long.valueOf(jM));
            lt4.d0 d0VarG = y4.f253760o.g(linkedList);
            d0VarG.f300465d = h0VarI;
            d0VarG.f300467f = linkedList2;
            d0VarG.f300468g = linkedList3;
            List listK = d0VarG.a().k(fd0VarFe.f119662d, y4.class);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(i2.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            i2 i2Var = (i2) c1VarA;
            Iterator it = ((ArrayList) listK).iterator();
            while (it.hasNext()) {
                y4 y4Var = (y4) it.next();
                e2 e2VarF3 = i2Var.F3(y4Var.field_feedId, false);
                if ((e2VarF3 != null ? e2VarF3.f366203c : 0) == 0) {
                    long j16 = y4Var.field_feedId;
                    int i16 = y4Var.field_progress;
                    int i17 = y4Var.field_maxProgress;
                    i2Var.L3(j16, 0, i16 < i17 ? i17 : i16, y4Var.field_playTimeMs, y4Var.field_speedRatio, (96 & 32) != 0 ? 1 : 0, (96 & 64) != 0 ? false : false);
                }
                long j17 = y4Var.field_feedId;
                int i18 = y4Var.field_completePlayCnt;
                int i19 = y4Var.field_maxProgress;
                HashMap map = i2Var.f366260g;
                f2 f2Var = (f2) map.get(Long.valueOf(j17));
                if (f2Var == null) {
                    map.put(Long.valueOf(j17), new f2(i18, 0, i19));
                } else {
                    if (f2Var.f366214a < i18) {
                        f2Var.f366214a = i18;
                    }
                    if (f2Var.f366216c < i19) {
                        f2Var.f366216c = i19;
                    }
                }
            }
        }
        i1Var2.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        i1 i1Var = this.f337366d;
        if (i1Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        kotlinx.coroutines.y0.d(i1Var.f337340e, i1Var + " onDetach", null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        i1 i1Var = this.f337366d;
        if (i1Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = i1Var.f337339d;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemRangeChanged(0, wxRecyclerAdapter.getData().size(), new oh5.l(Integer.valueOf(z1.f115600n), 1));
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
