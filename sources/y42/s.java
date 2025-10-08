package y42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final FinderJumpInfo f429695a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f429696b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f429697c;

    public s(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f429695a = jumpInfo;
        this.f429696b = new ArrayList();
        this.f429697c = new ArrayList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.o.b(this.f429695a, ((s) obj).f429695a);
    }

    public int hashCode() {
        return this.f429695a.hashCode();
    }

    public String toString() {
        return "FinderCombineJumpInfo(jumpInfo=" + this.f429695a + ')';
    }
}
