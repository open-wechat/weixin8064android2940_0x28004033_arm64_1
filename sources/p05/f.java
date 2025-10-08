package p05;

import bu0.x2;
import com.tencent.mm.storage.q3;
import nt0.n8;
import nt0.n9;

/* loaded from: classes7.dex */
public class f implements n9 {

    /* renamed from: d */
    public final /* synthetic */ long f323594d;

    /* renamed from: e */
    public final /* synthetic */ g f323595e;

    public f(g gVar, long j16) {
        this.f323595e = gVar;
        this.f323594d = j16;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f323595e.f323598f;
    }

    @Override // nt0.n9
    public void c() {
        g gVar = this.f323595e;
        if (gVar.f323599g != null) {
            cu0.m mVarYa = x2.ya();
            long j16 = this.f323594d;
            mVarYa.x0(j16);
            x2.Fa().O0(j16);
            if (x2.Fa().d1(gVar.f323601i) <= 0) {
                ((q3) n8.b().s()).k(gVar.f323601i);
            }
            gVar.f323599g.dismiss();
        }
    }
}
