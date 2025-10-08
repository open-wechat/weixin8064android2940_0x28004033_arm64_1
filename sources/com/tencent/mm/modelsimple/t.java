package com.tencent.mm.modelsimple;

import com.tencent.mm.plugin.appbrand.service.p5;
import com.tencent.mm.plugin.appbrand.service.v4;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.n8;

@cv4.b
/* loaded from: classes6.dex */
public class t extends bv4.w implements v4 {
    public List aa() {
        ArrayList arrayList = new ArrayList();
        int i16 = q53.i.f333332n;
        if (i16 == 9) {
            Iterator it = q53.i.N().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((q53.k) it.next()).f400920n));
            }
        } else {
            arrayList.add(Integer.valueOf(i16));
        }
        return arrayList;
    }

    public List da() {
        ArrayList arrayList = new ArrayList();
        if (!n8.b().G()) {
            return arrayList;
        }
        Iterator it = q53.i.N().iterator();
        while (it.hasNext()) {
            q53.k kVar = (q53.k) it.next();
            if ((kVar.f400917h & 1) != 0) {
                p5 p5Var = new p5();
                p5Var.f83561a = kVar.f400920n;
                p5Var.f83563c = kVar.f400913d;
                p5Var.f83562b = kVar.f400919m & KeyboardMap.kValueMask;
                arrayList.add(p5Var);
            }
        }
        return arrayList;
    }

    public boolean fa() {
        Iterator it = ((ArrayList) da()).iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            int i16 = p5Var.f83563c;
            long j16 = p5Var.f83562b;
            if (i16 == 38 && j16 >= 4066640128L) {
                return true;
            }
            if (i16 == 37 && j16 >= 4065591552L) {
                return true;
            }
            if (i16 == 43 && j16 >= 4071883008L) {
                return true;
            }
            if (i16 == 39 && j16 >= 4067688704L) {
                return true;
            }
        }
        return false;
    }

    public boolean ga() {
        if (fa()) {
            return true;
        }
        Iterator it = ((ArrayList) da()).iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            int i16 = p5Var.f83563c;
            long j16 = p5Var.f83562b;
            if (i16 == 14 && j16 >= 318898176) {
                return true;
            }
            if (i16 == 15 && j16 >= 1661009920) {
                return true;
            }
        }
        return false;
    }
}
