package op0;

import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List f321279a;

    /* renamed from: b, reason: collision with root package name */
    public final e f321280b;

    /* renamed from: c, reason: collision with root package name */
    public final l f321281c;

    public d(List infoList, e selectedIndexPack, l updateState) {
        o.g(infoList, "infoList");
        o.g(selectedIndexPack, "selectedIndexPack");
        o.g(updateState, "updateState");
        this.f321279a = infoList;
        this.f321280b = selectedIndexPack;
        this.f321281c = updateState;
    }

    public static /* synthetic */ d b(d dVar, List list, e eVar, l lVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = dVar.f321279a;
        }
        if ((i16 & 2) != 0) {
            eVar = dVar.f321280b;
        }
        if ((i16 & 4) != 0) {
            lVar = dVar.f321281c;
        }
        return dVar.a(list, eVar, lVar);
    }

    public final d a(List infoList, e selectedIndexPack, l updateState) {
        o.g(infoList, "infoList");
        o.g(selectedIndexPack, "selectedIndexPack");
        o.g(updateState, "updateState");
        return new d(infoList, selectedIndexPack, updateState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f321279a, dVar.f321279a) && o.b(this.f321280b, dVar.f321280b) && o.b(this.f321281c, dVar.f321281c);
    }

    public int hashCode() {
        return (((this.f321279a.hashCode() * 31) + this.f321280b.hashCode()) * 31) + this.f321281c.hashCode();
    }

    public String toString() {
        return "TimbreMaterialInfoUiState(infoList=" + this.f321279a + ", selectedIndexPack=" + this.f321280b + ", updateState=" + this.f321281c + ')';
    }

    public /* synthetic */ d(List list, e eVar, l lVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? p0.f327427d : list, (i16 & 2) != 0 ? new e(-1, -1) : eVar, (i16 & 4) != 0 ? g.f321284a : lVar);
    }
}
