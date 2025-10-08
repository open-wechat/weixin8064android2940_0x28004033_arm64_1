package wy4;

import java.util.LinkedHashMap;
import java.util.Map;
import wk5.n0;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f418191a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f418192b = new LinkedHashMap();

    public final int a(String str) {
        if (str.length() == 0) {
            return 4;
        }
        if (n0.y(str, "LauncherUI", true)) {
            return 1;
        }
        if (n0.y(str, "finder", true)) {
            return 3;
        }
        return n0.y(str, "appbrand", true) ? 2 : 4;
    }
}
