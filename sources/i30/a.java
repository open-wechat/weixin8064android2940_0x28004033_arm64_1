package i30;

import d30.o0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f266523a;

    /* renamed from: b, reason: collision with root package name */
    public final int f266524b;

    /* renamed from: c, reason: collision with root package name */
    public final String f266525c;

    /* renamed from: d, reason: collision with root package name */
    public final o0 f266526d;

    /* renamed from: e, reason: collision with root package name */
    public String f266527e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f266528f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f266529g;

    /* renamed from: h, reason: collision with root package name */
    public wn4.b f266530h;

    public a(String imgPath, int i16, String toUsername, o0 crossParams) {
        o.g(imgPath, "imgPath");
        o.g(toUsername, "toUsername");
        o.g(crossParams, "crossParams");
        this.f266523a = imgPath;
        this.f266524b = i16;
        this.f266525c = toUsername;
        this.f266526d = crossParams;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f266527e = string;
        this.f266528f = new HashMap();
    }
}
