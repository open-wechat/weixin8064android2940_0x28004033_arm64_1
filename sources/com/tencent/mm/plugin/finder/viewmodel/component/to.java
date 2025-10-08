package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class to extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f127935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f127936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(FinderImmersiveImageUIC finderImmersiveImageUIC, FeedDeleteEvent feedDeleteEvent) {
        super(0);
        this.f127935d = finderImmersiveImageUIC;
        this.f127936e = feedDeleteEvent;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f127935d;
        Iterator it = finderImmersiveImageUIC.f125566f.getDataList().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getLocalId() == this.f127936e.f51594g.f212691b) {
                finderImmersiveImageUIC.getActivity().finish();
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
