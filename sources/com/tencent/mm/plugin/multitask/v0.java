package com.tencent.mm.plugin.multitask;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f141794a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f141795b;

    static {
        v0 v0Var = new v0();
        String str = v0Var.a() + "coverimg/";
        f141794a = str;
        String str2 = q7.b("multitask") + "/coverimg/";
        f141795b = str2;
        if (!w6.k(v0Var.a())) {
            w6.v(v0Var.a());
        }
        if (!w6.k(str)) {
            w6.v(str);
        }
        if (w6.k(str2)) {
            return;
        }
        w6.v(str2);
    }

    public final String a() {
        String strE;
        StringBuilder sb6 = new StringBuilder();
        ((i1) ((j0) bv4.n0.c(j0.class))).getClass();
        if (a3.q()) {
            strE = rg0.j1.u().e();
            kotlin.jvm.internal.o.d(strE);
        } else {
            IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, IPCVoid.f64407d, d0.class);
            strE = iPCString != null ? iPCString.f64406d : null;
            if (strE == null) {
                strE = "";
            }
        }
        sb6.append(strE);
        sb6.append("multitask/");
        return sb6.toString();
    }
}
