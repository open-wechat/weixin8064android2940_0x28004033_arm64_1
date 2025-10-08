package df2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.ph;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import kotlin.jvm.internal.o;
import s65.q3;

/* loaded from: classes2.dex */
public final class i extends ph {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f210918e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, FinderRefreshLayout finderRefreshLayout) {
        super(finderRefreshLayout);
        this.f210918e = kVar;
        o.d(finderRefreshLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public void b() {
        m2.j(this.f210918e.f210920d, "updateState", null);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishLoadMore(q3 reason) {
        View view;
        o.g(reason, "reason");
        super.onPreFinishLoadMore(reason);
        if (reason.f352595h > 0 || reason.f352588a != 2) {
            return;
        }
        k kVar = this.f210918e;
        MMProcessBar mMProcessBar = null;
        m2.j(kVar.f210920d, "no more loadMore data!", null);
        i75.c loadMoreFooter = kVar.C3().getLoadMoreFooter();
        if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null) {
            mMProcessBar = (MMProcessBar) view.findViewById(R.id.ilh);
        }
        if (mMProcessBar == null) {
            return;
        }
        mMProcessBar.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishRefresh(q3 reason) {
        View view;
        o.g(reason, "reason");
        super.onPreFinishRefresh(reason);
        if (reason.f352595h <= 0) {
            k kVar = this.f210918e;
            MMProcessBar mMProcessBar = null;
            m2.j(kVar.f210920d, "no more refresh data!", null);
            i75.d refreshHeader = kVar.C3().getRefreshHeader();
            if (refreshHeader != null && (view = refreshHeader.getView()) != null) {
                mMProcessBar = (MMProcessBar) view.findViewById(R.id.lr5);
            }
            if (mMProcessBar == null) {
                return;
            }
            mMProcessBar.setVisibility(8);
        }
    }
}
