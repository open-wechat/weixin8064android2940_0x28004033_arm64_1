package h81;

import com.tencent.mm.plugin.appbrand.w0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public enum g {
    /* JADX INFO: Fake field, exist only in values array */
    HIDE(w0.HIDE, 1),
    /* JADX INFO: Fake field, exist only in values array */
    LAUNCH_NATIVE_PAGE(w0.LAUNCH_NATIVE_PAGE, 2),
    /* JADX INFO: Fake field, exist only in values array */
    BACK(w0.BACK, 3),
    /* JADX INFO: Fake field, exist only in values array */
    CLOSE(w0.CLOSE, 4),
    /* JADX INFO: Fake field, exist only in values array */
    LAUNCH_MINI_PROGRAM(w0.LAUNCH_MINI_PROGRAM, 5),
    /* JADX INFO: Fake field, exist only in values array */
    HOME_PRESSED(w0.HOME_PRESSED, 6),
    /* JADX INFO: Fake field, exist only in values array */
    RECENT_APPS_PRESSED(w0.RECENT_APPS_PRESSED, 7),
    /* JADX INFO: Fake field, exist only in values array */
    HANG(w0.HANG, 8);


    /* renamed from: f, reason: collision with root package name */
    public static Map f259800f = null;

    /* renamed from: g, reason: collision with root package name */
    public static Map f259801g = null;

    /* renamed from: d, reason: collision with root package name */
    public final w0 f259803d;

    /* renamed from: e, reason: collision with root package name */
    public final int f259804e;

    g(w0 w0Var, int i16) {
        this.f259803d = w0Var;
        this.f259804e = i16;
    }

    public static void h() {
        g[] gVarArrValues = values();
        f259800f = new HashMap(gVarArrValues.length * 2);
        f259801g = new HashMap(gVarArrValues.length * 2);
        for (g gVar : gVarArrValues) {
            Map map = f259800f;
            w0 w0Var = gVar.f259803d;
            int i16 = gVar.f259804e;
            map.put(w0Var, Integer.valueOf(i16));
            f259801g.put(Integer.valueOf(i16), gVar.f259803d);
        }
    }
}
