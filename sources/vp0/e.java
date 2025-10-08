package vp0;

import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f385298a;

    /* renamed from: b, reason: collision with root package name */
    public final int f385299b;

    /* renamed from: c, reason: collision with root package name */
    public final k f385300c;

    public e(List infoList, int i16, k updateState) {
        o.g(infoList, "infoList");
        o.g(updateState, "updateState");
        this.f385298a = infoList;
        this.f385299b = i16;
        this.f385300c = updateState;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f385298a, eVar.f385298a) && this.f385299b == eVar.f385299b && o.b(this.f385300c, eVar.f385300c);
    }

    public int hashCode() {
        return (((this.f385298a.hashCode() * 31) + Integer.hashCode(this.f385299b)) * 31) + this.f385300c.hashCode();
    }

    public String toString() {
        return "StickerUiState(infoList=" + this.f385298a + ", selectedIndex=" + this.f385299b + ", updateState=" + this.f385300c + ')';
    }

    public /* synthetic */ e(List list, int i16, k kVar, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? p0.f327427d : list, (i17 & 2) != 0 ? -1 : i16, (i17 & 4) != 0 ? f.f385301a : kVar);
    }
}
