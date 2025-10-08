package j24;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;

/* loaded from: classes4.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j2 f276251d;

    /* renamed from: e */
    public final /* synthetic */ String f276252e;

    /* renamed from: f */
    public final /* synthetic */ long f276253f;

    /* renamed from: g */
    public final /* synthetic */ long f276254g;

    /* renamed from: h */
    public final /* synthetic */ CdnLogic.VideoInfo f276255h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(j2 j2Var, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        super(0);
        this.f276251d = j2Var;
        this.f276252e = str;
        this.f276253f = j16;
        this.f276254g = j17;
        this.f276255h = videoInfo;
    }

    @Override // di5.a
    public Object invoke() {
        StoryVideoView storyVideoView = this.f276251d.f276331a;
        if (storyVideoView != null) {
            String str = this.f276252e;
            long j16 = this.f276253f;
            long j17 = this.f276254g;
            CdnLogic.VideoInfo videoInfo = this.f276255h;
            String str2 = videoInfo != null ? videoInfo.svrFlag : null;
            if (str2 == null) {
                str2 = "";
            }
            storyVideoView.e0(str, j16, j17, str2);
        }
        return oh5.f0.f319900a;
    }
}
