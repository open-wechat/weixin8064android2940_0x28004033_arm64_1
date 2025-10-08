package x94;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class d1 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f421627d;

    public d1(l1 l1Var) {
        this.f421627d = l1Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onFocusChange onPause: ", null);
        this.f421627d.l(true);
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onFocusChange onResume: ", null);
        this.f421627d.l(false);
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onFocusChange onStop: ", null);
        this.f421627d.h();
    }
}
