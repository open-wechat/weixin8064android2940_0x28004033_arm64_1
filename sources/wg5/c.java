package wg5;

import java.net.URL;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f391940a;

    /* renamed from: b, reason: collision with root package name */
    public String f391941b;

    public c(String str) {
        this.f391940a = str;
    }

    public final URL a() {
        try {
            return new URL(this.f391940a);
        } catch (Exception unused) {
            return null;
        }
    }
}
