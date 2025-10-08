package ol4;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final List f320586a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f320587b;

    public q() {
        this.f320586a = new LinkedList();
    }

    public String toString() {
        return "Struct{dataItems=" + this.f320586a.size() + ", isSmallPicMode=" + this.f320587b + '}';
    }

    public q(List list, boolean z16) {
        this.f320586a = list;
        this.f320587b = z16;
    }
}
