package c64;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class d {
    public static final boolean a(b64.f fVar, b64.f fVar2) {
        if (fVar == null && fVar2 == null) {
            return true;
        }
        return fVar != null && fVar2 != null && o.b(fVar.field_UserName, fVar2.field_UserName) && fVar.P0() == fVar2.P0();
    }
}
