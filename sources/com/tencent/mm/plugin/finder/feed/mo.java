package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class mo extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f101521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f101522e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(FinderFullSeekBarLayout finderFullSeekBarLayout, gp gpVar) {
        super(1);
        this.f101521d = finderFullSeekBarLayout;
        this.f101522e = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f101521d.v(this.f101522e.f100974r);
        return oh5.f0.f319900a;
    }
}
