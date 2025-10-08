package cf1;

import android.os.Build;
import tq4.lf;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f23322d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (Build.VERSION.SDK_INT >= 31 && eo.e0.i()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!lf.f366630k && !qy1.d.g().l("clicfg_xiaomi_audio_manager_cache", false, true, true)) {
                return Boolean.FALSE;
            }
            ef1.e.f220820e.a();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
