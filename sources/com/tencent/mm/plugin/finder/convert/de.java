package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;

/* loaded from: classes2.dex */
public final class de extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImageBanner f97619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f97620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderImgFeedMusicTag f97621f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f97622g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ sf2.c1 f97623h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(FinderImageBanner finderImageBanner, FinderFullSeekBarLayout finderFullSeekBarLayout, FinderImgFeedMusicTag finderImgFeedMusicTag, FinderFullSeekBarLayout finderFullSeekBarLayout2, sf2.c1 c1Var) {
        super(0);
        this.f97619d = finderImageBanner;
        this.f97620e = finderFullSeekBarLayout;
        this.f97621f = finderImgFeedMusicTag;
        this.f97622g = finderFullSeekBarLayout2;
        this.f97623h = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImageBanner finderImageBanner = this.f97619d;
        boolean z16 = finderImageBanner.f124380y || this.f97620e.f122776r1;
        FinderImgFeedMusicTag musicPlayer = this.f97621f;
        if (z16) {
            kotlin.jvm.internal.o.f(musicPlayer, "$musicPlayer");
            int i16 = FinderImgFeedMusicTag.f114515r;
            musicPlayer.d(false);
            finderImageBanner.l();
            fk2.c4 c4Var = (fk2.c4) ph5.n0.i0(finderImageBanner.getViewInfos());
            if (c4Var != null) {
                c4Var.f230232f = 1;
            }
            musicPlayer.setTag(R.id.fun, Boolean.FALSE);
        } else {
            musicPlayer.setTag(R.id.fun, Boolean.TRUE);
            musicPlayer.e();
            finderImageBanner.k();
        }
        this.f97622g.setPlayingStatus(!z16);
        this.f97623h.f355285d = z16;
        return Boolean.valueOf(z16);
    }
}
