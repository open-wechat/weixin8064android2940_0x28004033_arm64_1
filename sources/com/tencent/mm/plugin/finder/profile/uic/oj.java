package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingSongListLoader;

/* loaded from: classes2.dex */
public final class oj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yj f117209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj f117210e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(yj yjVar, pj pjVar) {
        super(0);
        this.f117209d = yjVar;
        this.f117210e = pjVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[updateState] state=");
        yj yjVar = this.f117209d;
        FinderProfileTingSongListLoader finderProfileTingSongListLoader = yjVar.f117533o;
        if (finderProfileTingSongListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderProfileTingSongListLoader.f101756m);
        sb6.append(" cachedState=");
        FinderProfileTingSongListLoader finderProfileTingSongListLoader2 = yjVar.f117533o;
        if (finderProfileTingSongListLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderProfileTingSongListLoader2.f101757n);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTingSongListUIC", sb6.toString(), null);
        FrameLayout frameLayout = yj.B3(yjVar).f429335c;
        frameLayout.setOnClickListener(null);
        frameLayout.setVisibility(8);
        FinderProfileTingSongListLoader finderProfileTingSongListLoader3 = yjVar.f117533o;
        if (finderProfileTingSongListLoader3 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        if (finderProfileTingSongListLoader3.f101757n == com.tencent.mm.plugin.finder.feed.model.g7.f102020e) {
            int iOrdinal = finderProfileTingSongListLoader3.f101756m.ordinal();
            if (iOrdinal == 1) {
                yj.B3(yjVar).f429335c.setVisibility(0);
                yj.B3(yjVar).f429334b.setVisibility(8);
                yj.B3(yjVar).f429338f.setVisibility(8);
                yj.B3(yjVar).f429336d.setVisibility(0);
            } else if (iOrdinal == 2) {
                yj.B3(yjVar).f429335c.setVisibility(0);
                yj.B3(yjVar).f429334b.setVisibility(0);
                yj.B3(yjVar).f429338f.setVisibility(8);
                yj.B3(yjVar).f429336d.setVisibility(8);
            } else if (iOrdinal == 3) {
                FrameLayout frameLayout2 = yj.B3(yjVar).f429335c;
                frameLayout2.setVisibility(0);
                yj.B3(yjVar).f429334b.setVisibility(8);
                yj.B3(yjVar).f429338f.setVisibility(0);
                yj.B3(yjVar).f429336d.setVisibility(8);
                frameLayout2.setOnClickListener(new nj(yjVar, this.f117210e));
            }
        }
        return oh5.f0.f319900a;
    }
}
