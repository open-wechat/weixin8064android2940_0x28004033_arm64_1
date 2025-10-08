package ee2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;

/* loaded from: classes3.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f220725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(ViewGroup viewGroup, td2.b bVar) {
        super(0);
        this.f220725d = viewGroup;
        this.f220726e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup parent = this.f220725d;
        kotlin.jvm.internal.o.f(parent, "$parent");
        return new ev(parent, (FinderLiveLogoGroupView) parent.findViewById(R.id.kwh), this.f220726e, true, s1.f220722d);
    }
}
