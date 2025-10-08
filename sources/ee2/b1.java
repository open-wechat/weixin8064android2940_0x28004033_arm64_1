package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShadeView;

/* loaded from: classes3.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(td2.b bVar) {
        super(0);
        this.f220596d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220596d;
        View viewFindViewById = bVar.findViewById(R.id.f_t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = bVar.findViewById(R.id.f41338fl0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new ka2.w((ViewGroup) viewFindViewById, bVar, (FinderLiveShadeView) viewFindViewById2, (ViewGroup) bVar.findViewById(R.id.f_x));
    }
}
