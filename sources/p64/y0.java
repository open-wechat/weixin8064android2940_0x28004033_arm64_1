package p64;

import com.tencent.mm.sdk.platformtools.m2;
import f74.j4;
import vj.u8;

/* loaded from: classes9.dex */
public final class y0 {

    /* renamed from: b */
    public static boolean f325512b = true;

    /* renamed from: c */
    public static boolean f325513c;

    /* renamed from: a */
    public static final y0 f325511a = new y0();

    /* renamed from: d */
    public static final x0 f325514d = new x0();

    public final void a(boolean z16) {
        m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "showTingFloatBall show: " + z16 + ", shouldShow: " + f325512b + ", tingFloatBallState: " + f325513c, null);
        if (!z16) {
            m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "hideTingFloatBall", null);
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(false);
            ((j4) ((u8) bv4.n0.c(u8.class))).ga(false);
        } else if (f325512b && f325513c) {
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(true);
            ((j4) ((u8) bv4.n0.c(u8.class))).ga(true);
        }
    }
}
