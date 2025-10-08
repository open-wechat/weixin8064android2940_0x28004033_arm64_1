package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;

/* loaded from: classes3.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(ViewGroup viewGroup, td2.c cVar) {
        super(0);
        this.f228144d = viewGroup;
        this.f228145e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup parent = this.f228144d;
        kotlin.jvm.internal.o.f(parent, "$parent");
        return new ev(parent, (FinderLiveLogoGroupView) parent.findViewById(R.id.awr), this.f228145e, false, k3.f228134d);
    }
}
