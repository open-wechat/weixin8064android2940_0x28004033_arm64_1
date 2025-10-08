package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f118281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(1);
        this.f118281d = finderFullSeekBarLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f118281d.v("Finder.FinderFeedSearchUI");
        return oh5.f0.f319900a;
    }
}
