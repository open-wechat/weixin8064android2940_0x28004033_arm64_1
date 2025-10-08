package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class uc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f128007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeedLoader f128008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f128009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(xc xcVar, BaseFinderFeedLoader baseFinderFeedLoader, FinderObject finderObject) {
        super(0);
        this.f128007d = xcVar;
        this.f128008e = baseFinderFeedLoader;
        this.f128009f = finderObject;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        xc xcVar = this.f128007d;
        if (!xcVar.f128295o.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            BaseFinderFeedLoader baseFinderFeedLoader = this.f128008e;
            Iterator it = baseFinderFeedLoader.getDataList().iterator();
            boolean z16 = false;
            int i16 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                FinderObject finderObject = this.f128009f;
                if (zHasNext) {
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sf2.j5 j5Var = (sf2.j5) next;
                    if (j5Var instanceof BaseFinderFeed) {
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                        if (!baseFinderFeed.getHasExposed() && baseFinderFeed.getEnhanceFromFeedId() != 0 && baseFinderFeed.getEnhanceFromFeedId() != finderObject.getId()) {
                            arrayList.add(0, new oh5.l(Integer.valueOf(i16), j5Var));
                        }
                    }
                    i16 = i17;
                } else if (arrayList.size() != 0) {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        oh5.l lVar = (oh5.l) it5.next();
                        baseFinderFeedLoader.getDataList().remove(((Number) lVar.f319907d).intValue());
                        RecyclerView recyclerView = xcVar.f128291h;
                        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyItemRemoved(((Number) lVar.f319907d).intValue());
                        }
                    }
                    if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
                        z16 = true;
                    } else {
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                    if (z16) {
                        Activity context = xcVar.getContext();
                        int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                        b4Var.f198353c = "\u4ea7\u751f\u4e86\u65b0\u7684\u4e92\u52a8\u5f3a\u5316\u64cd\u4f5c\uff0c\u5220\u9664 " + arrayList.size() + " \u6761\u5220\u9664\u65e7\u7684\u5f3a\u5316\u6d41Feed";
                        b4Var.c();
                    }
                    xc xcVar2 = this.f128007d;
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        oh5.l lVar2 = (oh5.l) it6.next();
                        xc.D3(xcVar2, finderObject.getId(), ((BaseFinderFeed) lVar2.f319908e).getItemId(), ((BaseFinderFeed) lVar2.f319908e).getFeedObject().getFeedObject().getSessionBuffer());
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
