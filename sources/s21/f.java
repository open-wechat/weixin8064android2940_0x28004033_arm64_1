package s21;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class f implements d {

    /* renamed from: c, reason: collision with root package name */
    public final String f351484c;

    /* renamed from: d, reason: collision with root package name */
    public final String f351485d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f351486e = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final String f351483b = b();

    /* renamed from: a, reason: collision with root package name */
    public e f351482a = e.POST;

    public f(String str, String str2) {
        this.f351484c = str;
        this.f351485d = str2;
    }

    public abstract String b();

    public void c(String str, String str2) {
        ((HashMap) this.f351486e).put(str, str2);
    }

    public void d() {
        c("Content-Type", "text/xml;charset=\"utf-8\"");
        c("Connection", "close");
    }
}
