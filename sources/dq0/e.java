package dq0;

import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f215432a;

    /* renamed from: b, reason: collision with root package name */
    public final g f215433b;

    /* renamed from: c, reason: collision with root package name */
    public final m f215434c;

    public e(List infoList, g selectedIndexPack, m updateState) {
        o.g(infoList, "infoList");
        o.g(selectedIndexPack, "selectedIndexPack");
        o.g(updateState, "updateState");
        this.f215432a = infoList;
        this.f215433b = selectedIndexPack;
        this.f215434c = updateState;
    }

    public static /* synthetic */ e b(e eVar, List list, g gVar, m mVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = eVar.f215432a;
        }
        if ((i16 & 2) != 0) {
            gVar = eVar.f215433b;
        }
        if ((i16 & 4) != 0) {
            mVar = eVar.f215434c;
        }
        return eVar.a(list, gVar, mVar);
    }

    public final e a(List infoList, g selectedIndexPack, m updateState) {
        o.g(infoList, "infoList");
        o.g(selectedIndexPack, "selectedIndexPack");
        o.g(updateState, "updateState");
        return new e(infoList, selectedIndexPack, updateState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f215432a, eVar.f215432a) && o.b(this.f215433b, eVar.f215433b) && o.b(this.f215434c, eVar.f215434c);
    }

    public int hashCode() {
        return (((this.f215432a.hashCode() * 31) + this.f215433b.hashCode()) * 31) + this.f215434c.hashCode();
    }

    public String toString() {
        return "TextMaterialInfoUiState(infoList=" + this.f215432a + ", selectedIndexPack=" + this.f215433b + ", updateState=" + this.f215434c + ')';
    }

    public /* synthetic */ e(List list, g gVar, m mVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? p0.f327427d : list, (i16 & 2) != 0 ? new g(-1, -1) : gVar, (i16 & 4) != 0 ? h.f215442a : mVar);
    }
}
