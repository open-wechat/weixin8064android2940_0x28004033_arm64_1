package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class x9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f99230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f99230d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        this.f99230d.v("SelectPlaySpeed");
        return oh5.f0.f319900a;
    }
}
