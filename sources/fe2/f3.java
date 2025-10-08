package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(td2.c cVar) {
        super(0);
        this.f228084d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228084d;
        View viewFindViewById = cVar.findViewById(R.id.ej9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new com.tencent.mm.plugin.finder.live.plugin.a1((ViewGroup) viewFindViewById, cVar);
    }
}
