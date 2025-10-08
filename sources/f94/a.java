package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.MusicView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicView f227533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MusicView musicView) {
        super(0);
        this.f227533d = musicView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227533d.getContext().getResources().getDimensionPixelSize(R.dimen.br));
    }
}
