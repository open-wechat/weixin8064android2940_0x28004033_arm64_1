package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.za0;

/* loaded from: classes3.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(td2.c cVar, l5 l5Var) {
        super(0);
        this.f228340d = cVar;
        this.f228341e = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228340d;
        View viewFindViewById = cVar.findViewById(R.id.f42050ig1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new za0((ViewGroup) viewFindViewById, cVar, this.f228341e.f389185e);
    }
}
