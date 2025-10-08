package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;

/* loaded from: classes4.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j2 f276456d;

    /* renamed from: e */
    public final /* synthetic */ String f276457e;

    /* renamed from: f */
    public final /* synthetic */ long f276458f;

    /* renamed from: g */
    public final /* synthetic */ long f276459g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(j2 j2Var, String str, long j16, long j17) {
        super(0);
        this.f276456d = j2Var;
        this.f276457e = str;
        this.f276458f = j16;
        this.f276459g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        StoryVideoView storyVideoView = this.f276456d.f276331a;
        if (storyVideoView != null) {
            storyVideoView.onDataAvailable(this.f276457e, this.f276458f, this.f276459g);
        }
        return oh5.f0.f319900a;
    }
}
