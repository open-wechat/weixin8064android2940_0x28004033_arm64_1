package q12;

import kotlin.jvm.internal.o;
import wq4.au0;
import wq4.t60;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f332203a;

    /* renamed from: b, reason: collision with root package name */
    public String f332204b;

    /* renamed from: c, reason: collision with root package name */
    public String f332205c;

    /* renamed from: d, reason: collision with root package name */
    public String f332206d;

    /* renamed from: e, reason: collision with root package name */
    public au0 f332207e;

    /* renamed from: f, reason: collision with root package name */
    public au0 f332208f;

    /* renamed from: g, reason: collision with root package name */
    public int f332209g;

    /* renamed from: h, reason: collision with root package name */
    public int f332210h;

    /* renamed from: i, reason: collision with root package name */
    public int f332211i;

    /* renamed from: j, reason: collision with root package name */
    public int f332212j;

    /* renamed from: k, reason: collision with root package name */
    public t60 f332213k;

    public a(String clientId) {
        o.g(clientId, "clientId");
        this.f332203a = clientId;
        this.f332204b = "";
        this.f332205c = "";
        this.f332206d = "";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f332203a, ((a) obj).f332203a);
    }

    public int hashCode() {
        return this.f332203a.hashCode();
    }

    public String toString() {
        return "CreateFinderAccountArgs(clientId=" + this.f332203a + ')';
    }
}
