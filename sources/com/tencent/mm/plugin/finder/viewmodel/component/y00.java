package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f128345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y00(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(1);
        this.f128345d = finderFullSeekBarLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f128345d.v(d05.o.TAG);
        return oh5.f0.f319900a;
    }
}
