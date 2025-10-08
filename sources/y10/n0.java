package y10;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public String f428716a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f428717b;

    /* renamed from: c, reason: collision with root package name */
    public String f428718c;

    /* renamed from: d, reason: collision with root package name */
    public int f428719d;

    /* renamed from: e, reason: collision with root package name */
    public int f428720e;

    /* renamed from: f, reason: collision with root package name */
    public int f428721f;

    /* renamed from: g, reason: collision with root package name */
    public int f428722g;

    public n0() {
        int dimension = (int) a3.f181964e.getDimension(R.dimen.a1x);
        this.f428719d = dimension;
        this.f428720e = dimension;
        this.f428721f = 80;
    }

    public final void a(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (wk5.p0.x0(value) != '/') {
            value = value.concat("/");
        }
        this.f428716a = value;
    }
}
