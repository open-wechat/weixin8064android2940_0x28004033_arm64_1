package bf3;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final List f15069a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public k f15070b = new k(this, "Priority.PriorityTaskRunner");

    public void a(kf3.a aVar) {
        k kVar = this.f15070b;
        if (kVar != null) {
            this.f15070b.sendMessage(kVar.obtainMessage(1, aVar));
        }
    }
}
