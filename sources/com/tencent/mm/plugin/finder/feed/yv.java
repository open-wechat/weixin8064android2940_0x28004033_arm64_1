package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class yv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f105310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f105311e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(FinderFullSeekBarLayout finderFullSeekBarLayout, yx yxVar) {
        super(1);
        this.f105310d = finderFullSeekBarLayout;
        this.f105311e = yxVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f105310d.v(this.f105311e.T);
        return oh5.f0.f319900a;
    }
}
