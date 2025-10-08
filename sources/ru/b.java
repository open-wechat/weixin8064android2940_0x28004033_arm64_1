package ru;

import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import ou.c0;
import ou.y;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "getFrameSetPosition";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("frameSetName");
        c0 c0Var = (c0) this.f295323a;
        if (c0Var != null) {
            o.d(strOptString);
            a aVar = new a(strOptString, this);
            com.tencent.mm.flutter.plugin.proto.a0 a0VarH = com.tencent.mm.flutter.plugin.proto.b0.h();
            a0VarH.g(strOptString);
            c0Var.f322371x.g("getFrameSetPosition", a0VarH.build().toByteArray(), new y(aVar));
        }
    }
}
