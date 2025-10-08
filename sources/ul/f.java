package ul;

import java.util.HashMap;
import java.util.Stack;
import vj.k6;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f373953c = new f();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f373954a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public Stack f373955b = new Stack();

    public k6 a() {
        return this.f373955b.empty() ? k6.DEFAULT : (k6) this.f373955b.pop();
    }

    public void b(String str) {
        HashMap map = this.f373954a;
        if (map.containsKey(str)) {
            this.f373955b = (Stack) map.get(str);
        } else {
            map.put(str, new Stack());
        }
    }
}
