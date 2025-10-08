package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.g80;

/* loaded from: classes3.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(td2.a aVar) {
        super(0);
        this.f210391d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210391d;
        View viewFindViewById = aVar.findViewById(R.id.fm7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new g80((ViewGroup) viewFindViewById, aVar);
    }
}
