package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.h8;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(td2.b bVar) {
        super(0);
        this.f220732d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220732d;
        View viewFindViewById = bVar.findViewById(R.id.elf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new h8((ViewGroup) viewFindViewById, bVar);
    }
}
