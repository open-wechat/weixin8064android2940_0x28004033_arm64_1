package ce3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import nt0.g9;
import wq4.rt4;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ rt4 f23248d;

    public k(l lVar, rt4 rt4Var) {
        this.f23248d = rt4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = new i8();
        i8Var.g1(a3.f181960a.getString(R.string.i2f));
        i8Var.setType(10000);
        i8Var.p1(0);
        i8Var.G1(this.f23248d.f409276d);
        i8Var.h1(System.currentTimeMillis());
        g9.x(i8Var);
    }
}
