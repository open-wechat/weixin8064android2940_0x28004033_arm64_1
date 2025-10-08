package h21;

import android.os.Build;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import wq4.b17;
import wq4.bg;
import wq4.cg;
import wq4.w07;

/* loaded from: classes8.dex */
public class x0 extends com.tencent.mm.plugin.appbrand.networking.d {
    public x0(List list, w0 w0Var) {
        com.tencent.mm.protobuf.g gVarR1;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        Integer numValueOf = Integer.valueOf(list.size());
        String strName = w0Var.name();
        int i16 = w0Var.f258405d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CgiBatchWxaAttrSync", "create sync request, list_size %d, scene %s(%d)", numValueOf, strName, Integer.valueOf(i16));
        bg bgVar = new bg();
        bgVar.f395533e = i16;
        bgVar.f395536h = vn.w0.m();
        bgVar.f395537i = Build.VERSION.RELEASE;
        ICommLibReader iCommLibReaderA = e7.a();
        if (iCommLibReaderA != null) {
            b17 b17Var = new b17();
            bgVar.f395535g = b17Var;
            b17Var.f395251d = iCommLibReaderA.i();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!x8.K0(str2)) {
                w07 w07Var = new w07();
                w07Var.f413043d = str2;
                b5 b5VarG1 = h9.Pa().G1(str2, g4.f258202a);
                boolean z16 = false;
                if (b5VarG1 == null) {
                    gVarR1 = new com.tencent.mm.protobuf.g(new byte[0], 0, 0);
                } else if (n4.a(b5VarG1)) {
                    gVarR1 = new com.tencent.mm.protobuf.g(new byte[0], 0, 0);
                } else if (n4.b(b5VarG1)) {
                    o11.f.INSTANCE.b(((q11.s) h9.Ma(q11.s.class)).b(b5VarG1.field_username), 199);
                    gVarR1 = new com.tencent.mm.protobuf.g(new byte[0], 0, 0);
                } else {
                    gVarR1 = p3.r1(b5VarG1);
                }
                w07Var.f413044e = gVarR1;
                bgVar.f395532d.add(w07Var);
                if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                    Object[] objArr = new Object[2];
                    objArr[0] = w07Var.f413043d;
                    com.tencent.mm.protobuf.g gVar = w07Var.f413044e;
                    if (gVar != null && gVar.f181696a.length > 0) {
                        z16 = true;
                    }
                    objArr[1] = Boolean.valueOf(z16);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CgiBatchWxaAttrSync", "create sync request, username[%s], has cache?[%b]", objArr);
                }
            }
        }
        D(bgVar);
    }

    public final void D(bg bgVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = bgVar;
        lVar.f66575b = new cg();
        lVar.f66577d = 1192;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/batchwxaattrsync";
        k(lVar.a());
    }

    public x0(String str) {
        bg bgVar = new bg();
        bgVar.f395533e = 113;
        w07 w07Var = new w07();
        w07Var.f413046g = str;
        bgVar.f395532d.add(w07Var);
        D(bgVar);
    }
}
