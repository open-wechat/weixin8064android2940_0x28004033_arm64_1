package bb3;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MusicMvMakerUI musicMvMakerUI) {
        super(0);
        this.f14036d = musicMvMakerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f14036d.findViewById(R.id.g70);
    }
}
