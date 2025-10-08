package de2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import com.tencent.mm.plugin.finder.live.plugin.eu;

/* loaded from: classes3.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(td2.a aVar) {
        super(0);
        this.f210507d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210507d;
        View viewFindViewById = aVar.findViewById(R.id.f6d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new eu((LinearBubbleAnimateContainer) viewFindViewById, aVar);
    }
}
