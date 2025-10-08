package do0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.vfs.r6;
import java.util.Map;
import ph5.q0;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f215122a;

    /* renamed from: b, reason: collision with root package name */
    public final String f215123b;

    /* renamed from: c, reason: collision with root package name */
    public final String f215124c;

    /* renamed from: d, reason: collision with root package name */
    public final r6 f215125d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f215126e;

    public e(MJID segmentID, String roleID, String roleName, r6 r6Var, Map textDurationMap) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        kotlin.jvm.internal.o.g(roleName, "roleName");
        kotlin.jvm.internal.o.g(textDurationMap, "textDurationMap");
        this.f215122a = segmentID;
        this.f215123b = roleID;
        this.f215124c = roleName;
        this.f215125d = r6Var;
        this.f215126e = textDurationMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f215122a, eVar.f215122a) && kotlin.jvm.internal.o.b(this.f215123b, eVar.f215123b) && kotlin.jvm.internal.o.b(this.f215124c, eVar.f215124c) && kotlin.jvm.internal.o.b(this.f215125d, eVar.f215125d) && kotlin.jvm.internal.o.b(this.f215126e, eVar.f215126e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f215122a.hashCode() * 31) + this.f215123b.hashCode()) * 31) + this.f215124c.hashCode()) * 31;
        r6 r6Var = this.f215125d;
        return ((iHashCode + (r6Var == null ? 0 : r6Var.hashCode())) * 31) + this.f215126e.hashCode();
    }

    public String toString() {
        return "RoleResult(segmentID=" + this.f215122a + ", roleID=" + this.f215123b + ", roleName=" + this.f215124c + ", roleFile=" + this.f215125d + ", textDurationMap=" + this.f215126e + ')';
    }

    public /* synthetic */ e(MJID mjid, String str, String str2, r6 r6Var, Map map, int i16, kotlin.jvm.internal.i iVar) {
        this(mjid, str, str2, r6Var, (i16 & 16) != 0 ? q0.f327432d : map);
    }
}
