package wm4;

import com.tencent.mm.xeffect.WeEffectRender;
import com.tencent.mm.xeffect.XEffectLog;
import java.util.HashSet;

/* loaded from: classes13.dex */
public final class d5 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f393737a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f393738b = new HashSet();

    public static final void a() {
        if (f393737a) {
            return;
        }
        f393737a = true;
        XEffectLog.f201425a = new c5();
        try {
            qa5.k.a("xeffect_xlog");
            WeEffectRender.nSetNativeLog(XEffectLog.a());
        } catch (Throwable th6) {
            XEffectLog.f201425a.e("XEffectLog", "init xlog error %s", th6.getMessage());
        }
    }
}
