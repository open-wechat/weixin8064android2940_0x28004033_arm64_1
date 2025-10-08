package kb2;

import androidx.lifecycle.k0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class i implements k0 {

    /* renamed from: d */
    public final /* synthetic */ s f288112d;

    public i(s sVar) {
        this.f288112d = sVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        StringBuilder sb6 = new StringBuilder("receive micCloseListener ");
        sb6.append(str);
        sb6.append(" windowShow: ");
        s sVar = this.f288112d;
        sb6.append(sVar.v1().f297386r);
        m2.j("FinderLiveMicIntercomBo", sb6.toString(), null);
        if (sVar.v1().f297386r && kotlin.jvm.internal.o.b(sVar.f288135v, str) && kotlin.jvm.internal.o.b(sVar.v1().a().getValue(), Boolean.TRUE)) {
            s.s1(sVar);
            co.a.makeText(sVar.f3734d.getContext(), R.string.dva, 0).show();
        }
    }
}
