package hr4;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes11.dex */
public class p0 {

    /* renamed from: f, reason: collision with root package name */
    public static final f4.g f264609f = new f4.g(20);

    /* renamed from: g, reason: collision with root package name */
    public static final SimpleDateFormat f264610g = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);

    /* renamed from: a, reason: collision with root package name */
    public int f264611a;

    /* renamed from: b, reason: collision with root package name */
    public long f264612b;

    /* renamed from: c, reason: collision with root package name */
    public String f264613c;

    /* renamed from: d, reason: collision with root package name */
    public String f264614d;

    /* renamed from: e, reason: collision with root package name */
    public String f264615e;

    public String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f264610g.format(Long.valueOf(this.f264612b)));
        sb6.append("  ");
        int i16 = this.f264611a;
        sb6.append(i16 != 4 ? i16 != 5 ? "UNKNOWN" : "WARN" : "INFO");
        sb6.append("/");
        sb6.append(this.f264613c);
        sb6.append("  [");
        sb6.append(this.f264615e);
        sb6.append("]  ");
        sb6.append(this.f264614d);
        return sb6.toString();
    }
}
