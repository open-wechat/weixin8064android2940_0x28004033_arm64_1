package mg0;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    public final Map f304853a = new HashMap();

    public a(c cVar) {
    }

    public float a(int i16) {
        return ((Float) ((HashMap) this.f304853a).get(Integer.valueOf(i16))).floatValue();
    }

    public void b(int i16, float f16) {
        ((HashMap) this.f304853a).put(Integer.valueOf(i16), Float.valueOf(f16));
    }
}
