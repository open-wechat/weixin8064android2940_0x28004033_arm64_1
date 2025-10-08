package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;

/* loaded from: classes2.dex */
public final class ce extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImgFeedMusicTag f97515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderImageBanner f97516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(FinderImgFeedMusicTag finderImgFeedMusicTag, FinderImageBanner finderImageBanner) {
        super(0);
        this.f97515d = finderImgFeedMusicTag;
        this.f97516e = finderImageBanner;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean bool = Boolean.TRUE;
        FinderImgFeedMusicTag finderImgFeedMusicTag = this.f97515d;
        finderImgFeedMusicTag.setTag(R.id.fun, bool);
        finderImgFeedMusicTag.e();
        this.f97516e.k();
        return oh5.f0.f319900a;
    }
}
