package y00;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.ra;

/* loaded from: classes4.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f428592a;

    /* renamed from: b, reason: collision with root package name */
    public final View f428593b;

    /* renamed from: c, reason: collision with root package name */
    public final ra f428594c;

    /* renamed from: d, reason: collision with root package name */
    public final String f428595d;

    public p0(int i16, View view, ra raVar, String finderContextId) {
        kotlin.jvm.internal.o.g(finderContextId, "finderContextId");
        this.f428592a = i16;
        this.f428593b = view;
        this.f428594c = raVar;
        this.f428595d = finderContextId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f428592a == p0Var.f428592a && kotlin.jvm.internal.o.b(this.f428593b, p0Var.f428593b) && kotlin.jvm.internal.o.b(this.f428594c, p0Var.f428594c) && kotlin.jvm.internal.o.b(this.f428595d, p0Var.f428595d);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f428592a) * 31;
        View view = this.f428593b;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        ra raVar = this.f428594c;
        return ((iHashCode2 + (raVar != null ? raVar.hashCode() : 0)) * 31) + this.f428595d.hashCode();
    }

    public String toString() {
        return "Ret(errCode=" + this.f428592a + ", view=" + this.f428593b + ", ctrlInfo=" + this.f428594c + ", finderContextId=" + this.f428595d + ')';
    }

    public /* synthetic */ p0(int i16, View view, ra raVar, String str, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, view, (i17 & 4) != 0 ? null : raVar, (i17 & 8) != 0 ? "" : str);
    }
}
