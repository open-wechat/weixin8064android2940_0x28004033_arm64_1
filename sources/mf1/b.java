package mf1;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.z;
import eo.e0;
import kotlin.jvm.internal.q;
import tq4.lf;

/* loaded from: classes13.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f304730d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (Build.VERSION.SDK_INT >= 31 && e0.i()) {
            String str = z.f182616a;
            z = lf.f366630k || qy1.d.g().l("clicfg_xiaomi_audio_manager_cache", false, true, true);
            if (z) {
                ef1.e.f220820e.a();
            }
        }
        return Boolean.valueOf(z);
    }
}
