package ai;

import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final ub.m f3614a;

    public x0(File file) {
        Object obj;
        ci.b.a(file, "hprofFile");
        ub.i iVar = new ub.i(new vb.b(file));
        vb.a aVar = iVar.f371722a;
        ub.m mVar = new ub.m(aVar);
        iVar.f371724c = mVar;
        do {
        } while (((vb.b) aVar).c() != 0);
        int iD = ((vb.b) aVar).d();
        iVar.f371723b = iD;
        iVar.f371724c.k(iD);
        ((vb.b) aVar).e();
        while (true) {
            vb.b bVar = (vb.b) aVar;
            if (!(bVar.f380739d < bVar.f380738c)) {
                break;
            }
            int i16 = iVar.i();
            ((vb.b) aVar).d();
            long jD = ((vb.b) aVar).d() & KeyboardMap.kValueMask;
            if (i16 == 1) {
                iVar.g(((int) jD) - iVar.f371723b);
            } else if (i16 == 2) {
                iVar.b();
            } else if (i16 == 4) {
                iVar.e();
            } else if (i16 == 5) {
                iVar.f();
            } else if (i16 == 12) {
                iVar.c(jD);
                iVar.f371724c.j(0, "default");
            } else if (i16 != 28) {
                iVar.k(jD);
            } else {
                iVar.c(jD);
                iVar.f371724c.j(0, "default");
            }
        }
        iVar.f371724c.h();
        iVar.f371724c.i();
        iVar.f371726e.clear();
        iVar.f371725d.clear();
        wb.k kVar = new wb.k();
        ArrayList arrayList = ((ub.h) mVar.f371751b.get(0)).f371716d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ub.k kVar2 = (ub.k) it.next();
            String str = String.format("%s@0x%08x", kVar2.f371731h.f371749d, Long.valueOf(kVar2.f371727d));
            if (!kVar.contains(str)) {
                kVar.put(str, kVar2);
            }
        }
        arrayList.clear();
        Object[] objArr = kVar.f390305i;
        int length = objArr.length;
        while (true) {
            int i17 = length - 1;
            if (length <= 0 || !((obj = objArr[i17]) == null || obj == wb.s.f390303n || arrayList.add(kVar.get((String) obj)))) {
                break;
            } else {
                length = i17;
            }
        }
        this.f3614a = mVar;
    }
}
