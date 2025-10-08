package w84;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.jvm.internal.o;
import pp2.f5;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a */
    public static boolean f389852a = y84.a.f432916a.a("key_show_audio_red_dot", false);

    static {
        m2.j("MicroMsg.TingRedDotManager", "initDataFromLocal showAudioRedDot: " + f389852a, null);
    }

    public static final void a(String path) {
        o.g(path, "path");
        m2.j("MicroMsg.TingRedDotManager", "disposeRedDotAtPath path: ".concat(path), null);
        ((w6) ((f5) n0.c(f5.class))).ke().Q(path);
    }
}
