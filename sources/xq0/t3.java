package xq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes12.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerMaasRecommendFragment f426738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingMusicPickerComponentLayout f426739e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment, ShootComposingMusicPickerComponentLayout shootComposingMusicPickerComponentLayout) {
        super(1);
        this.f426738d = musicPickerMaasRecommendFragment;
        this.f426739e = shootComposingMusicPickerComponentLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WxRecyclerView wxRecyclerView = this.f426738d.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setItemAnimator(null);
        }
        this.f426739e.getClass();
        return oh5.f0.f319900a;
    }
}
