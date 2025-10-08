package mg3;

import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import java.util.Map;
import ph5.c1;
import wq4.ss0;

/* loaded from: classes13.dex */
public final class n implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ss0 f304908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304909b;

    public n(ss0 ss0Var, BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment) {
        this.f304908a = ss0Var;
        this.f304909b = bizProfileTabAudioWithAlbumFragment;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l lVar = new oh5.l("action_category_id", this.f304908a.getString(14));
        BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment = this.f304909b;
        return c1.j(lVar, new oh5.l("action_category_type", bizProfileTabAudioWithAlbumFragment.N().f261479d), new oh5.l("bizusername", bizProfileTabAudioWithAlbumFragment.f145337e));
    }
}
