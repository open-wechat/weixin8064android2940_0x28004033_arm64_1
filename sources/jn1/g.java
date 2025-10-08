package jn1;

import com.tencent.mm.feature_api.recordvideo.INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo;
import com.tencent.mm.plugin.cast.ui.CastUIC;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CastUIC f281394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CastUIC castUIC) {
        super(0);
        this.f281394d = castUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return (INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo) this.f281394d.getIntent().getParcelableExtra("params_selected_music");
    }
}
