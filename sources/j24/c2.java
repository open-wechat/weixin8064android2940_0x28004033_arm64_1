package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j2 f276260d;

    /* renamed from: e */
    public final /* synthetic */ String f276261e;

    /* renamed from: f */
    public final /* synthetic */ long f276262f;

    /* renamed from: g */
    public final /* synthetic */ long f276263g;

    /* renamed from: h */
    public final /* synthetic */ d2 f276264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(j2 j2Var, String str, long j16, long j17, d2 d2Var) {
        super(0);
        this.f276260d = j2Var;
        this.f276261e = str;
        this.f276262f = j16;
        this.f276263g = j17;
        this.f276264h = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        d2 d2Var;
        boolean z16;
        String str;
        boolean z17;
        StringBuilder sb6 = new StringBuilder("checkPauseOnProgress, isVideoPause:false, ");
        j2 j2Var = this.f276260d;
        j2Var.getClass();
        StoryVideoView storyVideoView = j2Var.f276331a;
        sb6.append(storyVideoView != null ? storyVideoView.getSessionId() : null);
        sb6.append(", ");
        sb6.append(j2Var.f276334d);
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
        StoryVideoView storyVideoView2 = j2Var.f276331a;
        if (storyVideoView2 != null) {
            storyVideoView2.f(this.f276261e, this.f276262f, this.f276263g);
        }
        d2 d2Var2 = this.f276264h;
        e24.o oVar = d2Var2.f276282f;
        long j16 = this.f276263g;
        if (oVar != null) {
            oVar.field_totalSize = (int) j16;
        }
        long j17 = this.f276262f;
        if (oVar != null) {
            oVar.field_cacheSize = (int) j17;
        }
        v14.v vVar = v14.w.f377876t;
        boolean zUpdate = vVar.k().update(d2Var2.f276282f, new String[0]);
        z14.h hVar = d2Var2.f276283g;
        String str2 = this.f276261e;
        if (hVar != null) {
            e24.f fVarX0 = vVar.g().x0(hVar.f441078d);
            z16 = zUpdate;
            long j18 = fVarX0.field_syncId;
            long j19 = hVar.f441076b;
            if (j18 == j19 && fVarX0.isValid() && d2Var2.f276282f != null) {
                String Id = hVar.f441080f.f413917d;
                kotlin.jvm.internal.o.f(Id, "Id");
                e24.o oVar2 = d2Var2.f276282f;
                int i16 = oVar2 != null ? oVar2.field_cacheSize : 0;
                d2Var = d2Var2;
                if (j19 == fVarX0.field_syncId) {
                    fVarX0.field_preloadStoryId = j19;
                    fVarX0.field_preloadMediaId = Id;
                    fVarX0.field_preLoadResource = i16;
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z17) {
                    str = "MicroMsg.VideoPlayProxy";
                    m2.j(str, "markPreloadCompleted onProgress, mediaId:" + str2 + ", offset:" + j17 + ", total:" + j16 + " this:" + d2Var, null);
                    e24.g gVarG = vVar.g();
                    if (gVarG.m1((int) fVarX0.systemRowid, fVarX0) >= 0) {
                        gVarG.doNotify("notify_story_preload", 3, fVarX0);
                    }
                }
            } else {
                d2Var = d2Var2;
            }
            str = "MicroMsg.VideoPlayProxy";
        } else {
            d2Var = d2Var2;
            z16 = zUpdate;
            str = "MicroMsg.VideoPlayProxy";
        }
        m2.j(str, "onProgress, update ret " + z16 + " mediaId:" + str2 + ", offset:" + j17 + ", total:" + j16 + " this:" + d2Var, null);
        return oh5.f0.f319900a;
    }
}
