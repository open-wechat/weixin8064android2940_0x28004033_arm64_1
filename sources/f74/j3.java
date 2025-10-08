package f74;

import gf5.ru;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class j3 extends u01.i0 {

    /* renamed from: e, reason: collision with root package name */
    public final Map f226767e;

    public j3(Map map, int i16, kotlin.jvm.internal.i iVar) {
        this.f226767e = (i16 & 1) != 0 ? new LinkedHashMap() : map;
    }

    @Override // u01.g0
    public ru D0() {
        Map map = this.f226767e;
        ru ruVarA = map != null ? c94.f.a(map) : null;
        return ruVarA == null ? new ru() : ruVarA;
    }

    @Override // u01.g0
    public String i() {
        return "java";
    }
}
