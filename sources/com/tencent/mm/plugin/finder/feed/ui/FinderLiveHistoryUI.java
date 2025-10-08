package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveHistoryUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/ca", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes9.dex */
public final class FinderLiveHistoryUI extends MMLiveFinderUI {

    /* renamed from: z */
    public static final /* synthetic */ int f103581z = 0;

    /* renamed from: s */
    public final int f103582s;

    /* renamed from: t */
    public final int f103583t;

    /* renamed from: u */
    public com.tencent.mm.protobuf.g f103584u;

    /* renamed from: v */
    public final List f103585v;

    /* renamed from: w */
    public FinderRefreshLayout f103586w;

    /* renamed from: x */
    public RecyclerView f103587x;

    /* renamed from: y */
    public ca f103588y;

    public FinderLiveHistoryUI() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        this.f103582s = iCurrentTimeMillis;
        this.f103583t = iCurrentTimeMillis - MMKV.ExpireInMonth;
        this.f103585v = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.asn;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.e_s);
        setBackBtn(new ga(this));
        this.f103588y = new ca(this);
        this.f103586w = (FinderRefreshLayout) findViewById(R.id.lr1);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.lq8);
        this.f103587x = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.f103587x;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f103588y);
        }
        FinderRefreshLayout finderRefreshLayout = this.f103586w;
        if (finderRefreshLayout != null) {
            finderRefreshLayout.setOnSimpleAction(new ha(this));
        }
        FinderRefreshLayout finderRefreshLayout2 = this.f103586w;
        if (finderRefreshLayout2 != null) {
            finderRefreshLayout2.post(new ia(this));
        }
    }
}
