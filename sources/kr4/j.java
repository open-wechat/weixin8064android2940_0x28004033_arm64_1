package kr4;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Map f293810a;

    /* renamed from: b, reason: collision with root package name */
    public final int f293811b;

    /* renamed from: c, reason: collision with root package name */
    public String f293812c;

    /* renamed from: d, reason: collision with root package name */
    public final String f293813d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f293814e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f293815f;

    /* renamed from: g, reason: collision with root package name */
    public int f293816g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f293817h;

    public j(String reportKey, String entryKey, int i16) {
        o.g(reportKey, "reportKey");
        o.g(entryKey, "entryKey");
        this.f293810a = new LinkedHashMap();
        this.f293811b = i16;
        this.f293812c = reportKey;
        this.f293813d = entryKey;
        this.f293817h = new LinkedHashMap();
    }
}
