package xp0;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ReplaceStyleView f425784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ReplaceStyleView replaceStyleView) {
        super(0);
        this.f425784d = replaceStyleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f425784d.findViewById(R.id.q_p);
    }
}
