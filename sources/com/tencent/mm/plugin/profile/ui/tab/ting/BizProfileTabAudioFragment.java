package com.tencent.mm.plugin.profile.ui.tab.ting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mg3.g;
import mg3.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioFragment;", "Lcom/tencent/mm/plugin/profile/ui/tab/ting/BaseAudioFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileTabAudioFragment extends BaseAudioFragment {

    /* renamed from: i, reason: collision with root package name */
    public g f145340i;

    /* renamed from: m, reason: collision with root package name */
    public volatile List f145341m = new ArrayList();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.a1a, viewGroup, false);
        this.f145340i = new g(this.f145341m, this.f145337e, this.f145336d, N().f261479d);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.a7q);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        g gVar = this.f145340i;
        if (gVar != null) {
            wxRecyclerView.setAdapter(gVar);
            return viewInflate;
        }
        o.o("mAudioAdapter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        g gVar = this.f145340i;
        if (gVar != null) {
            gVar.f304896i = new h(this);
        } else {
            o.o("mAudioAdapter");
            throw null;
        }
    }
}
