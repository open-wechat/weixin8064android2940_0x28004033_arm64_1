package c24;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f19130d;

    public d(g gVar) {
        this.f19130d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("loadNpData username=");
        g gVar = this.f19130d;
        sb6.append(gVar.f19148e);
        sb6.append(" maxId=");
        sb6.append(gVar.f19150g);
        m2.j("MicroMsg.AlbumPresenter", sb6.toString(), null);
        int i16 = gVar.f19153m;
        if (i16 != 0 || gVar.f19154n) {
            return;
        }
        gVar.f19153m = i16 + 1;
        s1 s1Var = rg0.j1.n().f345592b;
        String str = gVar.f19148e;
        s1Var.g(new w14.d(str, gVar.f19150g, x8.D0(str, v14.w.f377876t.e())));
    }
}
