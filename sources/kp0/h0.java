package kp0;

import java.util.List;
import ph5.p0;

/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f293402a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f293403b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f293404c;

    public h0(List infoList, g0 selectedIndexPack, n0 updateState) {
        kotlin.jvm.internal.o.g(infoList, "infoList");
        kotlin.jvm.internal.o.g(selectedIndexPack, "selectedIndexPack");
        kotlin.jvm.internal.o.g(updateState, "updateState");
        this.f293402a = infoList;
        this.f293403b = selectedIndexPack;
        this.f293404c = updateState;
    }

    public static /* synthetic */ h0 b(h0 h0Var, List list, g0 g0Var, n0 n0Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = h0Var.f293402a;
        }
        if ((i16 & 2) != 0) {
            g0Var = h0Var.f293403b;
        }
        if ((i16 & 4) != 0) {
            n0Var = h0Var.f293404c;
        }
        return h0Var.a(list, g0Var, n0Var);
    }

    public final h0 a(List infoList, g0 selectedIndexPack, n0 updateState) {
        kotlin.jvm.internal.o.g(infoList, "infoList");
        kotlin.jvm.internal.o.g(selectedIndexPack, "selectedIndexPack");
        kotlin.jvm.internal.o.g(updateState, "updateState");
        return new h0(infoList, selectedIndexPack, updateState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.o.b(this.f293402a, h0Var.f293402a) && kotlin.jvm.internal.o.b(this.f293403b, h0Var.f293403b) && kotlin.jvm.internal.o.b(this.f293404c, h0Var.f293404c);
    }

    public int hashCode() {
        return (((this.f293402a.hashCode() * 31) + this.f293403b.hashCode()) * 31) + this.f293404c.hashCode();
    }

    public String toString() {
        return "TransitionUiState(infoList=" + this.f293402a + ", selectedIndexPack=" + this.f293403b + ", updateState=" + this.f293404c + ')';
    }

    public /* synthetic */ h0(List list, g0 g0Var, n0 n0Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? p0.f327427d : list, (i16 & 2) != 0 ? new g0(-1, -1) : g0Var, (i16 & 4) != 0 ? i0.f293410a : n0Var);
    }
}
