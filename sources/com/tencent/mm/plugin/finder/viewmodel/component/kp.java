package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class kp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f126913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f126914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(FinderImmersiveVideoUIC finderImmersiveVideoUIC, FeedDeleteEvent feedDeleteEvent) {
        super(0);
        this.f126913d = finderImmersiveVideoUIC;
        this.f126914e = feedDeleteEvent;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f126913d;
        Iterator it = finderImmersiveVideoUIC.f125580g.getDataList().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getLocalId() == this.f126914e.f51594g.f212691b) {
                finderImmersiveVideoUIC.getActivity().finish();
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
