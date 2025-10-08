package df2;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.megavideo.topstory.seelaterflow.SeeLaterLoader;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;
import oh5.n;
import s65.a1;
import we2.u0;

/* loaded from: classes2.dex */
public final class k extends UIComponent {

    /* renamed from: d */
    public final String f210920d;

    /* renamed from: e */
    public final oh5.g f210921e;

    /* renamed from: f */
    public final oh5.g f210922f;

    /* renamed from: g */
    public final oh5.g f210923g;

    /* renamed from: h */
    public final oh5.g f210924h;

    /* renamed from: i */
    public final oh5.g f210925i;

    /* renamed from: m */
    public boolean f210926m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f210920d = "Finder.MegaVideo.SeeLaterDetailUIC";
        this.f210921e = oh5.h.a(new h(activity));
        this.f210922f = oh5.h.a(new g(this));
        this.f210923g = oh5.h.a(new f(this));
        this.f210924h = oh5.h.a(new e(this));
        this.f210925i = oh5.h.a(new j(this));
    }

    public final SeeLaterLoader B3() {
        return (SeeLaterLoader) ((n) this.f210924h).getValue();
    }

    public final FinderRefreshLayout C3() {
        return (FinderRefreshLayout) ((n) this.f210922f).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dj8;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View view;
        MMProcessBar mMProcessBar;
        View view2;
        MMProcessBar mMProcessBar2;
        u0 u0Var = u0.f391426a;
        l lVar = u0.f391431f;
        String str = this.f210920d;
        if (lVar != null && ((Number) lVar.f319907d).longValue() == getIntent().getLongExtra("key_see_later_data_key", 0L)) {
            AbstractCollection dataListJustForAdapter = B3().getDataListJustForAdapter();
            Object obj = lVar.f319908e;
            dataListJustForAdapter.addAll((Collection) obj);
            m2.j(str, "get cache data size=" + ((List) obj).size(), null);
            u0.f391431f = null;
        }
        Dispatcher.register$default(B3(), (i) ((n) this.f210925i).getValue(), false, 2, null);
        int size = B3().getDataListJustForAdapter().size();
        u0Var.l(str, "initView data list size=" + size);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((n) this.f210923g).getValue();
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.k kVar = new com.tencent.mm.plugin.finder.megavideo.topstory.flow.k(B3().getDataListJustForAdapter(), false, null);
        kVar.f20416o = new a(this, wxRecyclerView);
        kVar.f20415n = new b(this);
        wxRecyclerView.setAdapter(kVar);
        a1.g(wxRecyclerView, new c(this));
        FinderRefreshLayout finderRefreshLayoutC3 = C3();
        i75.d refreshHeader = finderRefreshLayoutC3.getRefreshHeader();
        if (refreshHeader != null && (view2 = refreshHeader.getView()) != null && (mMProcessBar2 = (MMProcessBar) view2.findViewById(R.id.lr5)) != null) {
            mMProcessBar2.setBackgroundResource(R.drawable.akq);
        }
        i75.c loadMoreFooter = finderRefreshLayoutC3.getLoadMoreFooter();
        if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null && (mMProcessBar = (MMProcessBar) view.findViewById(R.id.ilh)) != null) {
            mMProcessBar.setBackgroundResource(R.drawable.akq);
        }
        finderRefreshLayoutC3.setOnSimpleAction(new d(this));
        if (size <= 0) {
            BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((i) ((n) this.f210925i).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f210926m) {
            ((i) ((n) this.f210925i).getValue()).onChanged();
        }
        this.f210926m = false;
    }
}
