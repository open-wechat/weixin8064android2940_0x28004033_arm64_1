package wk5;

import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes8.dex */
public final class q implements m {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f393304a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f393305b;

    /* renamed from: c, reason: collision with root package name */
    public final l f393306c;

    /* renamed from: d, reason: collision with root package name */
    public List f393307d;

    public q(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.o.g(matcher, "matcher");
        kotlin.jvm.internal.o.g(input, "input");
        this.f393304a = matcher;
        this.f393305b = input;
        this.f393306c = new p(this);
    }

    public List a() {
        if (this.f393307d == null) {
            this.f393307d = new n(this);
        }
        List list = this.f393307d;
        kotlin.jvm.internal.o.d(list);
        return list;
    }

    public ji5.k b() {
        Matcher matcher = this.f393304a;
        return ji5.p.l(matcher.start(), matcher.end());
    }

    public String c() {
        String strGroup = this.f393304a.group();
        kotlin.jvm.internal.o.f(strGroup, "group(...)");
        return strGroup;
    }

    public m d() {
        Matcher matcher = this.f393304a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f393305b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.o.f(matcher2, "matcher(...)");
        return u.a(matcher2, iEnd, charSequence);
    }
}
