package gk;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import qe0.w0;
import qe0.z0;

/* loaded from: classes13.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f247778e;

    public f0(e0 e0Var, String str) {
        this.f247778e = e0Var;
        this.f247777d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        e0 e0Var = this.f247778e;
        if (e0Var.l() != null && (str = this.f247777d) != null) {
            w0 w0VarF = e0Var.l().f335957i.f(str);
            if (w0VarF == null) {
                m2.e("MicroMsg.MosaicArtist", "undoMosaicWithEraser edit data error", null);
                return;
            }
            z0 z0Var = z0.f336004g;
            gf0.k kVar = w0VarF.f335976d;
            if (w0VarF.f335975c == z0Var) {
                gf0.i iVar = gf0.i.TWO;
                if (kVar != null) {
                    m2.j("MicroMsg.MosaicArtist", "undoEraser single", null);
                    kVar.f237955h = false;
                    if (kVar.f237951d == iVar) {
                        kVar.f237956i = true;
                    }
                    e0Var.d().add(kVar);
                    e0Var.D(false);
                } else {
                    ArrayList arrayList = w0VarF.f335977e;
                    if (arrayList != null) {
                        m2.j("MicroMsg.MosaicArtist", "undoEraser list", null);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            gf0.k kVar2 = (gf0.k) it.next();
                            if (kVar2.f237951d == iVar) {
                                kVar2.f237956i = true;
                            }
                            kVar2.f237955h = false;
                            e0Var.d().add(kVar2);
                        }
                        e0Var.D(true);
                    }
                }
            } else {
                if (kVar != null) {
                    e0Var.d().b(kVar);
                }
                e0Var.D(true);
            }
        }
        e0Var.q();
        e0Var.f247730j = null;
    }
}
