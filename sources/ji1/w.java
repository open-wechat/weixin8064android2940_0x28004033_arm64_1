package ji1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* loaded from: classes13.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f280213a;

    /* renamed from: b, reason: collision with root package name */
    public static Integer f280214b;

    /* renamed from: c, reason: collision with root package name */
    public static final Integer f280215c;

    static {
        Integer numValueOf = Integer.valueOf(qy1.d.g().i("clicfg_float_ball_message_ball_time_limit_in_ms", 3000, true, true));
        f280215c = numValueOf;
        if (numValueOf.intValue() <= 0) {
            f280215c = 3000;
        } else if (numValueOf.intValue() > 10000) {
            f280215c = 10000;
        }
        m2.j("MicroMsg.FloatBallUtil", "addMessageBallTimeLimitInMs %s", f280215c);
    }

    public static boolean a(Collection collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    public static boolean b(List list, BallInfo ballInfo) {
        return (a(list) && list.size() == 1) && list.contains(ballInfo);
    }

    public static List c(List list) {
        List listE = e(list);
        if (!a(listE)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = ((Vector) listE).iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (!ballInfo.I) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List d(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (q(ballInfo)) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List e(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (!ballInfo.f87633J) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List f(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (q(ballInfo) && !ballInfo.f87633J) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List g(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if ((ballInfo.f87636f == 2) && !ballInfo.f87633J) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List h(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (!s(ballInfo)) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static List i(List list) {
        if (!a(list)) {
            return new Vector();
        }
        Vector vector = new Vector();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (ballInfo.I) {
                vector.add(ballInfo);
            }
        }
        return vector;
    }

    public static BallInfo j(List list) {
        if (!a(list)) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (s(ballInfo)) {
                return ballInfo;
            }
        }
        return null;
    }

    public static int k() {
        j4.f().getClass();
        return j4.f87753f;
    }

    public static int l(List list) {
        int i16 = 0;
        if (a(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((BallInfo) it.next()).f87636f == 1) {
                    i16++;
                }
            }
        }
        return i16;
    }

    public static int m(Context context) {
        if (f280213a == null) {
            f280213a = Boolean.valueOf(oj.u(context, false));
        }
        if (!f280213a.booleanValue()) {
            return 0;
        }
        if (f280214b == null) {
            f280214b = Integer.valueOf(oj.p(context));
        }
        return f280214b.intValue();
    }

    public static int n(BallInfo ballInfo) {
        int i16 = ballInfo.f87634d;
        return (i16 == 20 && (i16 = ballInfo.f87635e) == 5) ? R.raw.float_ball_icon_game_center_default : i16 != 1 ? i16 != 6 ? i16 != 8 ? i16 != 3 ? i16 != 4 ? R.raw.float_ball_icon_webpage_default : R.raw.float_ball_icon_files_default : R.raw.float_ball_icon_fav_default : R.raw.float_ball_icon_topstory_default : R.raw.float_ball_icon_music_default : R.raw.float_ball_icon_appbrand_default;
    }

    public static int o(BallInfo ballInfo) {
        int i16 = ballInfo.H;
        if (p(i16, 1)) {
            return R.raw.location_filled;
        }
        if (p(i16, 2) || p(i16, 128)) {
            return ((vt.i0) ((wt.e0) n0.c(wt.e0.class))).fa() ? R.raw.float_ball_music_filled : R.raw.float_ball_state_music;
        }
        if (p(i16, 16)) {
            return R.raw.float_ball_download_filled;
        }
        if (p(i16, 32) || p(i16, 64)) {
            return R.raw.voip_filled;
        }
        if (p(i16, 256)) {
            return ballInfo.f87635e == 32 ? ballInfo.f87648u : R.raw.float_ball_state_message;
        }
        if (p(i16, 4096)) {
            return R.raw.bluetooth_filled;
        }
        return -1;
    }

    public static boolean p(int i16, int i17) {
        return (i16 & i17) != 0;
    }

    public static boolean q(BallInfo ballInfo) {
        return ballInfo != null && ballInfo.f87636f == 1;
    }

    public static boolean r(BallInfo ballInfo) {
        int i16 = ballInfo.f87641n;
        return (i16 == 2 || i16 == 1) && ballInfo.f87642o.f87657d;
    }

    public static boolean s(BallInfo ballInfo) {
        if (ballInfo == null) {
            return false;
        }
        if ((ballInfo.f87636f == 2) || q(ballInfo)) {
            return false;
        }
        int i16 = ballInfo.f87634d;
        if (i16 == 20) {
            i16 = ballInfo.f87635e;
        }
        return i16 == 9 || i16 == 21 || i16 == 48 || i16 == 22 || i16 == 32 || i16 == 23 || i16 == 24 || i16 == 35 || i16 == 36 || i16 == 39 || i16 == 53 || i16 == 52 || i16 == 64 || i16 == 66 || i16 == 67 || i16 == 68 || i16 == 65 || i16 == 40;
    }
}
