package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z8 f105103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f105104e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(z8 z8Var, FeedUpdateEvent feedUpdateEvent) {
        super(0);
        this.f105103d = z8Var;
        this.f105104e = feedUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var;
        r0 r0Var2;
        z8 z8Var = this.f105103d;
        String strS = z8Var.s();
        StringBuilder sb6 = new StringBuilder("feedChangeListener ");
        FeedUpdateEvent feedUpdateEvent = this.f105104e;
        sb6.append(feedUpdateEvent.f51600g.f213389a);
        com.tencent.mm.sdk.platformtools.m2.j(strS, sb6.toString(), null);
        ArrayList arrayList = z8Var.f105374t;
        if (arrayList.size() > 0) {
            long itemId = ((sf2.j5) arrayList.get(0)).getItemId();
            dl.ka kaVar = feedUpdateEvent.f51600g;
            long j16 = kaVar.f213389a;
            if (itemId == j16 && j16 != 0) {
                int i16 = kaVar.f213390b;
                if (i16 == 0) {
                    r0 r0Var3 = z8Var.f101373g;
                    if (r0Var3 != null) {
                        r0Var3.e().notifyItemRangeChanged(0, 1, 1);
                    }
                } else if (i16 == 4) {
                    r0 r0Var4 = z8Var.f101373g;
                    if (r0Var4 != null) {
                        r0Var4.e().notifyItemRangeChanged(0, 1, new oh5.l(3, 1));
                    }
                    if (kaVar.f213399k > 0 && (r0Var = z8Var.f101373g) != null) {
                        r0Var.e().notifyItemRangeChanged(0, 1, new oh5.l(35, feedUpdateEvent));
                    }
                } else if (i16 == 5) {
                    r0 r0Var5 = z8Var.f101373g;
                    if (r0Var5 != null) {
                        r0Var5.e().notifyItemRangeChanged(0, 1, new oh5.l(4, 1));
                    }
                    if (kaVar.f213399k > 0 && (r0Var2 = z8Var.f101373g) != null) {
                        r0Var2.e().notifyItemRangeChanged(0, 1, new oh5.l(35, feedUpdateEvent));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
