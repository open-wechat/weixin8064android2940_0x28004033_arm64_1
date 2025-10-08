package l2;

import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public final Map f295175a;

    /* renamed from: b */
    public final v f295176b;

    /* renamed from: c */
    public boolean f295177c;

    public g(Map changes, v pointerInputEvent) {
        kotlin.jvm.internal.o.g(changes, "changes");
        kotlin.jvm.internal.o.g(pointerInputEvent, "pointerInputEvent");
        this.f295175a = changes;
        this.f295176b = pointerInputEvent;
    }

    public final boolean a(long j16) {
        Object obj;
        List list = this.f295176b.f295261a;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i16);
            if (r.a(((w) obj).f295267a, j16)) {
                break;
            }
            i16++;
        }
        w wVar = (w) obj;
        if (wVar != null) {
            return wVar.f295273g;
        }
        return false;
    }
}
