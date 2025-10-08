package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class tc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f127913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeedLoader f127914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127916g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(xc xcVar, BaseFinderFeedLoader baseFinderFeedLoader, FinderObject finderObject, int i16) {
        super(0);
        this.f127913d = xcVar;
        this.f127914e = baseFinderFeedLoader;
        this.f127915f = finderObject;
        this.f127916g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        xc xcVar = this.f127913d;
        if (!xcVar.f128295o.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            BaseFinderFeedLoader baseFinderFeedLoader = this.f127914e;
            Iterator it = baseFinderFeedLoader.getDataList().iterator();
            boolean z16 = false;
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var = (sf2.j5) next;
                if (j5Var instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    if (!baseFinderFeed.getHasExposed() && baseFinderFeed.getEnhanceFromFeedId() == this.f127915f.getId() && baseFinderFeed.getEnhanceFromEventType() == this.f127916g) {
                        arrayList.add(0, Integer.valueOf(i16));
                    }
                }
                i16 = i17;
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                int iIntValue = ((Number) it5.next()).intValue();
                baseFinderFeedLoader.getDataList().remove(iIntValue);
                RecyclerView recyclerView = xcVar.f128291h;
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyItemRemoved(iIntValue);
                }
            }
            if (arrayList.size() != 0) {
                if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
                    z16 = true;
                } else {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
                if (z16) {
                    Activity context = xcVar.getContext();
                    int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                    b4Var.f198353c = "\u7531\u4e8e\u53d6\u6d88\u4e92\u52a8\u64cd\u4f5c\uff0c\u5220\u9664 " + arrayList.size() + " \u6761\u5df2\u88ab\u63d2\u5165\u7684\u672a\u8bfb\u5f3a\u5316\u6d41Feed";
                    b4Var.c();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
