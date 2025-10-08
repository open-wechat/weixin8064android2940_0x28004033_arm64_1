package uy1;

import ht4.o0;
import ht4.u0;

/* loaded from: classes6.dex */
public class h implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f376856d;

    public h(k kVar) {
        this.f376856d = kVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        k kVar = this.f376856d;
        if (!kVar.f376867n.contains(str)) {
            kVar.f376867n.add(str);
        }
        kVar.f376868o.removeMessages(0);
        kVar.f376868o.sendEmptyMessageDelayed(0, 60L);
    }
}
