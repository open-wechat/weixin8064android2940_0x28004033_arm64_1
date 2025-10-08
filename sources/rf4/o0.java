package rf4;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes10.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f345080a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public List f345081b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public Vector f345082c = new Vector();

    /* renamed from: d, reason: collision with root package name */
    public List f345083d = new LinkedList();

    public abstract String a(Vector vector, int i16);

    public void b(int i16, m0 m0Var) {
        ((n0) this.f345082c.get(i16)).f345076b = m0Var;
    }
}
