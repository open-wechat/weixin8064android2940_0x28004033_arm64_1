package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class to extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f103240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f103241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(FinderFullSeekBarLayout finderFullSeekBarLayout, gp gpVar) {
        super(1);
        this.f103240d = finderFullSeekBarLayout;
        this.f103241e = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f103240d.v(this.f103241e.f100974r);
        return oh5.f0.f319900a;
    }
}
