package ci3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f23904d;

    public c(d dVar) {
        this.f23904d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = mt4.c.a("jpg");
        d dVar = this.f23904d;
        w6.c(dVar.f23905d.f23908e.f146448f, strA);
        w6.h(dVar.f23905d.f23908e.f146448f);
        mt4.c.f(strA, a3.f181960a);
    }
}
