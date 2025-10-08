package bb3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(MusicMvMakerUI musicMvMakerUI) {
        super(0);
        this.f14043d = musicMvMakerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MusicMVCardChooseView) this.f14043d.findViewById(R.id.k16);
    }
}
