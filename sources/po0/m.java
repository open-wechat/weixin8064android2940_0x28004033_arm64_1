package po0;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerRecommendDataFragment f329158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        super(1);
        this.f329158d = musicPickerRecommendDataFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WxRecyclerView wxRecyclerView = this.f329158d.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setItemAnimator(null);
        }
        return oh5.f0.f319900a;
    }
}
