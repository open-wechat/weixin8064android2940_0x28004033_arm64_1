package bb3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MusicMvMakerUI musicMvMakerUI) {
        super(0);
        this.f14048d = musicMvMakerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f14048d.findViewById(R.id.k1g);
    }
}
