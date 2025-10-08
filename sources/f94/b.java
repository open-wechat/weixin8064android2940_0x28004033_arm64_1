package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.MusicView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicView f227534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MusicView musicView) {
        super(0);
        this.f227534d = musicView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227534d.getContext().getResources().getDimensionPixelSize(R.dimen.f36485c4));
    }
}
