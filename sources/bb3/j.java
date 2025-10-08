package bb3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MusicMvMakerUI musicMvMakerUI) {
        super(0);
        this.f14031d = musicMvMakerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMRoundCornerImageView) this.f14031d.findViewById(R.id.o7);
    }
}
