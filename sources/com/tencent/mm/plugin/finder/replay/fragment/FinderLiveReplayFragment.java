package com.tencent.mm.plugin.finder.replay.fragment;

import android.content.Context;
import ck2.h;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveReplayUI;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.o1;
import xj2.m1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/fragment/FinderLiveReplayFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveReplayFragment extends MMFinderFragment {

    /* renamed from: n, reason: collision with root package name */
    public final String f118020n = "FinderLiveReplayFragment";

    /* renamed from: o, reason: collision with root package name */
    public int f118021o;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        m2.j(this.f118020n, "importUIComponents sourceType:" + this.f118021o, null);
        return o1.a(this.f118021o == 3 ? h.class : m1.class);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        o.g(context, "context");
        FinderLiveReplayUI finderLiveReplayUI = context instanceof FinderLiveReplayUI ? (FinderLiveReplayUI) context : null;
        this.f118021o = finderLiveReplayUI != null ? finderLiveReplayUI.f103624s : 0;
        m2.j(this.f118020n, "onAttach sourceType:" + this.f118021o, null);
        super.onAttach(context);
    }
}
