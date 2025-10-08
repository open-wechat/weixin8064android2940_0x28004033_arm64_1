package pk3;

import android.os.Vibrator;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gj4.j;
import gj4.y2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d extends jj4.a {

    /* renamed from: d */
    public static final d f327992d = new d();

    @Override // gj4.q2
    public boolean a(j env, y2 msg) {
        o.g(env, "env");
        o.g(msg, "msg");
        Object systemService = env.f247396a.getSystemService("vibrator");
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return CodecError.CONFIG_SURFACE_NOT_VALID;
    }

    @Override // gj4.q2
    public String c() {
        return "shake";
    }
}
