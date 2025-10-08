package bb3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MusicMvMakerUI musicMvMakerUI) {
        super(0);
        this.f14059d = musicMvMakerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f14059d.findViewById(R.id.kax);
    }
}
