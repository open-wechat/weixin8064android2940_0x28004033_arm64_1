package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShadeView;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(td2.a aVar) {
        super(0);
        this.f210390d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210390d;
        View viewFindViewById = aVar.findViewById(R.id.f_t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = aVar.findViewById(R.id.f41338fl0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new ka2.w((ViewGroup) viewFindViewById, aVar, (FinderLiveShadeView) viewFindViewById2, (ViewGroup) aVar.findViewById(R.id.f_x));
    }
}
