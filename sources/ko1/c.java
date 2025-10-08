package ko1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f291856a;

    /* renamed from: b, reason: collision with root package name */
    public long f291857b;

    /* renamed from: c, reason: collision with root package name */
    public long f291858c;

    /* renamed from: d, reason: collision with root package name */
    public long f291859d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f291860e;

    /* renamed from: f, reason: collision with root package name */
    public Set f291861f;

    /* renamed from: g, reason: collision with root package name */
    public long f291862g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f291863h;

    public c(String username, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f291856a = username;
        this.f291863h = new ArrayList();
        if (!z16) {
            this.f291860e = null;
        } else {
            this.f291860e = new HashSet();
            this.f291861f = new HashSet();
        }
    }
}
