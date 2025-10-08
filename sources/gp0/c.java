package gp0;

import com.tencent.maas.material.MJMaterialPack;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialPack f255101a;

    /* renamed from: b, reason: collision with root package name */
    public final a f255102b;

    /* renamed from: c, reason: collision with root package name */
    public final i f255103c;

    public c(MJMaterialPack mJMaterialPack, a aVar, i updateState) {
        o.g(updateState, "updateState");
        this.f255101a = mJMaterialPack;
        this.f255102b = aVar;
        this.f255103c = updateState;
    }

    public static c a(c cVar, MJMaterialPack mJMaterialPack, a aVar, i updateState, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            mJMaterialPack = cVar.f255101a;
        }
        if ((i16 & 2) != 0) {
            aVar = cVar.f255102b;
        }
        if ((i16 & 4) != 0) {
            updateState = cVar.f255103c;
        }
        cVar.getClass();
        o.g(updateState, "updateState");
        return new c(mJMaterialPack, aVar, updateState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f255101a, cVar.f255101a) && o.b(this.f255102b, cVar.f255102b) && o.b(this.f255103c, cVar.f255103c);
    }

    public int hashCode() {
        MJMaterialPack mJMaterialPack = this.f255101a;
        int iHashCode = (mJMaterialPack == null ? 0 : mJMaterialPack.hashCode()) * 31;
        a aVar = this.f255102b;
        return ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.f255103c.hashCode();
    }

    public String toString() {
        return "ClipUIState(materialPack=" + this.f255101a + ", selectedData=" + this.f255102b + ", updateState=" + this.f255103c + ')';
    }

    public /* synthetic */ c(MJMaterialPack mJMaterialPack, a aVar, i iVar, int i16, kotlin.jvm.internal.i iVar2) {
        this((i16 & 1) != 0 ? null : mJMaterialPack, (i16 & 2) != 0 ? null : aVar, (i16 & 4) != 0 ? d.f255104a : iVar);
    }
}
