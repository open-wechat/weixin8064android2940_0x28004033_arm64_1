package fe2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ei;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameInfoView;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(td2.c cVar) {
        super(0);
        this.f228387d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228387d;
        View viewFindViewById = cVar.findViewById(R.id.f42052ig3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ei((FinderLiveGameInfoView) viewFindViewById, cVar);
    }
}
