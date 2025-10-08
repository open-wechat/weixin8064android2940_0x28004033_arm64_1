package vb1;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import wk5.i0;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f380779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar) {
        super(0);
        this.f380779d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f380779d;
        t tVar = yVar.f380792l;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgReader");
            throw null;
        }
        InputStream inputStreamI = tVar.f380778b.i("/app-config.json");
        String strD = inputStreamI != null ? wm5.d.d(inputStreamI, StandardCharsets.UTF_8) : null;
        boolean z16 = true;
        if (strD == null || strD.length() == 0) {
            String strConcat = yVar.f380783c.f79373h;
            if (strConcat != null && strConcat.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                if (!i0.m(strConcat, "/", false, 2, null)) {
                    strConcat = strConcat.concat("/");
                }
                t tVar2 = yVar.f380792l;
                if (tVar2 == null) {
                    kotlin.jvm.internal.o.o("pkgReader");
                    throw null;
                }
                InputStream inputStreamI2 = tVar2.f380778b.i(strConcat + "app-config.json");
                strD = inputStreamI2 != null ? wm5.d.d(inputStreamI2, StandardCharsets.UTF_8) : null;
            }
        }
        String str = yVar.f380786f;
        if (str == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        if (strD == null) {
            strD = "";
        }
        String strC = yVar.c();
        ue.z zVar = ue.y.f372556b;
        return h21.r.h(str, strD, "", false, zVar != null ? zVar.i(strC) : false);
    }
}
