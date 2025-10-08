package cy0;

import ah0.v;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f206768d;

    /* renamed from: e */
    public final /* synthetic */ String f206769e;

    /* renamed from: f */
    public final /* synthetic */ String f206770f;

    /* renamed from: g */
    public final /* synthetic */ View f206771g;

    public g(m mVar, String str, String str2, View view) {
        this.f206768d = mVar;
        this.f206769e = str;
        this.f206770f = str2;
        this.f206771g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f206768d;
        String str = this.f206769e;
        String strG = mVar.g(str);
        StringBuilder sb6 = new StringBuilder("[load-execute] tag:");
        String str2 = this.f206770f;
        sb6.append(str2);
        sb6.append(", url:");
        sb6.append(str);
        sb6.append(", path:");
        sb6.append(strG);
        String string = sb6.toString();
        String str3 = mVar.f206793a;
        m2.j(str3, string, null);
        dy0.g gVar = new dy0.g(new ey0.b(this.f206769e, strG, this.f206771g, this.f206770f, mVar.f206797e), (u) ((oh5.n) mVar.f206799g).getValue());
        if (m.e(mVar, strG)) {
            gVar.e(new dy0.b(strG));
            m2.j(str3, "[load-return-cache] tag:" + str2 + ", url:" + str + ", path:" + strG, null);
            return;
        }
        v.V(new f(mVar, this.f206771g));
        ((pj0.o) ((oh5.n) mVar.f206800h).getValue()).a(gVar);
        m2.j(str3, "[load-return-async] tag:" + str2 + ", url:" + str + ", path:" + strG, null);
    }
}
