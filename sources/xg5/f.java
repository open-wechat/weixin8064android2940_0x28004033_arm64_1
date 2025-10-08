package xg5;

import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: e, reason: collision with root package name */
    public static f f423589e;

    /* renamed from: a, reason: collision with root package name */
    public String f423590a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f423591b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f423592c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f423593d = "";

    public static f a() {
        if (f423589e == null) {
            f423589e = Locale.getDefault().toString().startsWith("zh") ? new g() : new h();
        }
        return f423589e;
    }
}
