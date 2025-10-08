package mc4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wq4.c40;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f303869a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f303870b = new HashMap();

    public final long a(byte[] info, VideoCompositionPlayView playView, boolean z16) {
        o.g(info, "info");
        o.g(playView, "playView");
        c40 c40Var = new c40();
        try {
            c40Var.parseFrom(info);
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.SnsFakeVideoPlayManager", "key: " + jCurrentTimeMillis, null);
            if (z16) {
                c40Var.f396130h = "";
                c40Var.f396129g = false;
            }
            f303870b.put(Long.valueOf(jCurrentTimeMillis), new h(c40Var, playView));
            return jCurrentTimeMillis;
        } catch (IOException unused) {
            m2.e("MicroMsg.SnsFakeVideoPlayManager", "parse byte error", null);
            return -1L;
        }
    }
}
