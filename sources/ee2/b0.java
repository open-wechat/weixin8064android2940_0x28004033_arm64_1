package ee2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import com.tencent.mm.plugin.finder.live.plugin.eu;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220595d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(td2.b bVar) {
        super(0);
        this.f220595d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220595d;
        View viewFindViewById = bVar.findViewById(R.id.f6d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new eu((LinearBubbleAnimateContainer) viewFindViewById, bVar);
    }
}
