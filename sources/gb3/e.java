package gb3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.open.text_status.MusicMvView;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvView f237145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MusicMvView musicMvView) {
        super(0);
        this.f237145d = musicMvView;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f237145d.findViewById(R.id.oy7);
    }
}
