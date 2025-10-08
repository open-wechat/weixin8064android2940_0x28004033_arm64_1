package ce3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nt0.g9;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f23247d;

    public j(l lVar, String str) {
        this.f23247d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = new i8();
        i8Var.g1(a3.f181960a.getString(R.string.ii5));
        i8Var.setType(10000);
        i8Var.p1(0);
        i8Var.G1(this.f23247d);
        i8Var.h1(System.currentTimeMillis());
        m2.j("MicroMsg.PatMsgExtension", "insert pat failed msg %d", Long.valueOf(g9.x(i8Var)));
    }
}
