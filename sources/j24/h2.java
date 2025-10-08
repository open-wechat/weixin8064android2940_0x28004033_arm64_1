package j24;

import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import wq4.x16;

/* loaded from: classes4.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f276321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnlineVideoEvent f276322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, OnlineVideoEvent onlineVideoEvent) {
        super(0);
        this.f276321d = j2Var;
        this.f276322e = onlineVideoEvent;
    }

    @Override // di5.a
    public Object invoke() {
        j2 j2Var = this.f276321d;
        z14.h hVar = j2Var.f276336f;
        int i16 = hVar != null ? hVar.f441077c : 0;
        x16 x16Var = hVar != null ? hVar.f441080f : null;
        if (i16 > 0 && x16Var != null) {
            OnlineVideoEvent onlineVideoEvent = this.f276322e;
            String str = onlineVideoEvent.f51936g.f213292c;
            v14.k0 k0Var = v14.k0.f377867a;
            if (kotlin.jvm.internal.o.b(str, k0Var.a(i16, x16Var.f413919f))) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(onlineVideoEvent.f51936g.f213292c);
                sb6.append(" video source changed, filePath:");
                StoryVideoView storyVideoView = j2Var.f276331a;
                sb6.append(storyVideoView != null ? storyVideoView.getFilePath() : null);
                m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
                j2Var.e(false, true);
                StoryVideoView storyVideoView2 = j2Var.f276331a;
                w6.h(storyVideoView2 != null ? storyVideoView2.getFilePath() : null);
                z14.h hVar2 = j2Var.f276336f;
                if (hVar2 != null) {
                    e24.o oVarB = k0Var.b(hVar2);
                    oVarB.field_cacheSize = 0;
                    oVarB.field_totalSize = 0;
                    v14.w.f377876t.k().O0(oVarB);
                }
                j2Var.d();
            }
        }
        return oh5.f0.f319900a;
    }
}
