package fs2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final t f233126a;

    /* renamed from: b, reason: collision with root package name */
    public c f233127b;

    /* renamed from: c, reason: collision with root package name */
    public int f233128c;

    /* renamed from: d, reason: collision with root package name */
    public q f233129d;

    /* renamed from: e, reason: collision with root package name */
    public List f233130e = new ArrayList();

    public u(t tVar) {
        this.f233126a = tVar;
    }

    public String toString() {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(this.f233128c);
        List list = this.f233130e;
        objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
        return String.format("{resultCode: %d, resultSize: %d}", objArr);
    }
}
