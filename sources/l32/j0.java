package l32;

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
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import j42.k;
import kotlinx.coroutines.y0;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class j0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public i0 f295563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e2a;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f295563d = new i0(getContext());
        Activity context = getContext();
        i0 i0Var = this.f295563d;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        l0 l0Var = new l0(context, i0Var);
        i0 i0Var2 = this.f295563d;
        if (i0Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ss0 ss0Var = new ss0();
        Activity activity = i0Var2.f295554a;
        com.tencent.mm.protobuf.f from = ss0Var.parseFrom(activity.getIntent().getByteArrayExtra("collection_info"));
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCollectionInfo");
        i0Var2.f295559f = (ss0) from;
        activity.getIntent().getStringExtra("collection_author_username");
        Object[] objArr = new Object[1];
        ss0 ss0Var2 = i0Var2.f295559f;
        objArr[0] = ah0.v.t(ss0Var2 != null ? ss0Var2.getLong(0) : 0L);
        m2.j("Finder.FinderCollectionPresenter", "collectionTopicId %s", objArr);
        i0Var2.f295556c = l0Var;
        Activity activity2 = l0Var.f295568a;
        View viewFindViewById = activity2.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        l0Var.f295570c = (FinderRefreshLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(activity2, null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        l0Var.d().D(finderProfileLoaderMoreFooter);
        View viewFindViewById2 = activity2.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        l0Var.f295571d = (WxRecyclerView) viewFindViewById2;
        l0Var.b().setHasFixedSize(true);
        l0Var.b().setItemViewCacheSize(4);
        k2 itemAnimator = l0Var.b().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        l0Var.b().setLayoutManager(new FinderLinearLayoutManager(activity2));
        WxRecyclerView wxRecyclerViewB = l0Var.b();
        i0 i0Var3 = l0Var.f295569b;
        i0Var3.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.collection.FinderCollectionPresenter$getAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == a2.class.getName().hashCode()) {
                    return new z1(false, false, true, false, 11, null);
                }
                k.a("Finder.FinderPaidCollectionPresenter", type);
                return new l2();
            }
        }, i0Var3.f295555b, false);
        i0Var3.f295557d = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new y(i0Var3);
        wxRecyclerViewB.setAdapter(wxRecyclerAdapter);
        View viewFindViewById3 = activity2.findViewById(R.id.sm7);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        l0Var.f295572e = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = activity2.findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        l0Var.f295573f = viewFindViewById4;
        View viewFindViewById5 = activity2.findViewById(R.id.oao);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        l0Var.f295574g = viewFindViewById5;
        View viewFindViewById6 = activity2.findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        l0Var.f295575h = viewFindViewById6;
        l0 l0Var2 = i0Var2.f295556c;
        if (l0Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l0Var2.d().setOnSimpleAction(new z(i0Var2));
        l0 l0Var3 = i0Var2.f295556c;
        if (l0Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l0Var3.e();
        i0Var2.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        i0 i0Var = this.f295563d;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        y0.d(i0Var.f295558e, i0Var + " onDetach", null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        i0 i0Var = this.f295563d;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = i0Var.f295557d;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemRangeChanged(0, wxRecyclerAdapter.getData().size(), new oh5.l(Integer.valueOf(z1.f115600n), 1));
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
