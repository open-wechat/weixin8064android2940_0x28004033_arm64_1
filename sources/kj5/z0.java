package kj5;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes14.dex */
public final class z0 {

    /* renamed from: a */
    public final String f290795a;

    /* renamed from: b */
    public final List f290796b;

    /* renamed from: c */
    public oh5.l f290797c;

    /* renamed from: d */
    public final /* synthetic */ a1 f290798d;

    public z0(a1 a1Var, String functionName) {
        kotlin.jvm.internal.o.g(functionName, "functionName");
        this.f290798d = a1Var;
        this.f290795a = functionName;
        this.f290796b = new ArrayList();
        this.f290797c = new oh5.l(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, null);
    }

    public final void a(String type, k... qualifiers) {
        e1 e1Var;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(qualifiers, "qualifiers");
        List list = this.f290796b;
        if (qualifiers.length == 0) {
            e1Var = null;
        } else {
            ph5.v0 v0Var = new ph5.v0(new ph5.y(qualifiers));
            int iC = ph5.b1.c(ph5.d0.q(v0Var, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            Iterator it = v0Var.iterator();
            while (true) {
                ph5.w0 w0Var = (ph5.w0) it;
                if (!w0Var.hasNext()) {
                    break;
                }
                ph5.u0 u0Var = (ph5.u0) w0Var.next();
                linkedHashMap.put(Integer.valueOf(u0Var.f327446a), (k) u0Var.f327447b);
            }
            e1Var = new e1(linkedHashMap);
        }
        ((ArrayList) list).add(new oh5.l(type, e1Var));
    }

    public final void b(bk5.e type) {
        kotlin.jvm.internal.o.g(type, "type");
        String strH = type.h();
        kotlin.jvm.internal.o.f(strH, "getDesc(...)");
        this.f290797c = new oh5.l(strH, null);
    }

    public final void c(String type, k... qualifiers) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(qualifiers, "qualifiers");
        ph5.v0 v0Var = new ph5.v0(new ph5.y(qualifiers));
        int iC = ph5.b1.c(ph5.d0.q(v0Var, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = v0Var.iterator();
        while (true) {
            ph5.w0 w0Var = (ph5.w0) it;
            if (!w0Var.hasNext()) {
                this.f290797c = new oh5.l(type, new e1(linkedHashMap));
                return;
            } else {
                ph5.u0 u0Var = (ph5.u0) w0Var.next();
                linkedHashMap.put(Integer.valueOf(u0Var.f327446a), (k) u0Var.f327447b);
            }
        }
    }
}
