package i74;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f268078d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }
}
