package km3;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import nt0.w1;
import r53.i3;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class c extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f291489d;

    public c() {
        oh5.h.a(b.f291488d);
        this.f291489d = new ArrayList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int size;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f291489d;
        int size2 = arrayList.size();
        int i16 = request.f335199b;
        if (i16 < size2) {
            int size3 = arrayList.size();
            int i17 = request.f335200c;
            if (size3 > i16 + i17) {
                dVar.f335203b = true;
                size = i17 + i16;
            } else {
                size = arrayList.size();
            }
            ArrayList arrayList2 = new ArrayList();
            while (i16 < size) {
                arrayList2.add(arrayList.get(i16));
                i16++;
            }
            for (d3 d3Var : zu4.e.f447591a.f(arrayList2)) {
                if (((int) d3Var.f61774x2) != 0) {
                    dVar.f335204c.add(new p(0, d3Var, 2, null, 8, null));
                }
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return -1;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f291489d;
        arrayList.clear();
        Cursor cursorK = ((u1) ((i3) j1.s(i3.class))).fa().K();
        if (cursorK != null) {
            d3 d3Var = new d3();
            while (cursorK.moveToNext()) {
                d3Var.convertFrom(cursorK);
                arrayList.add(d3Var.h1());
            }
            cursorK.close();
        }
        arrayList.remove(w1.s());
        arrayList.remove("blogapp");
        arrayList.remove("tmessage");
        arrayList.remove("officialaccounts");
        arrayList.remove("service_officialaccounts");
        arrayList.remove("BrandEcsTemplateMsg@fakeuser");
        arrayList.remove("helper_entry");
        arrayList.remove("filehelper");
        arrayList.remove("weixin");
    }
}
