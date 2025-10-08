package p94;

import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h94.z;
import java.util.LinkedList;
import mh4.l2;
import wa0.f0;
import wq4.ja6;
import wq4.la6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class a extends m4 {
    public static void w2(BallInfo ballInfo) {
        byte[] byteArray;
        if (ballInfo != null) {
            synchronized (ballInfo) {
                byteArray = ballInfo.i("key_context") ? ballInfo.G.getByteArray("key_context") : null;
            }
            la6 la6Var = new la6();
            try {
                la6Var.parseFrom(byteArray);
            } catch (Exception e16) {
                m2.n("MicroMsg.TopStory.TopStoryFloatBallHelper", e16, "handleBallInfoClicked exception:%s", e16);
            }
            LinkedList linkedList = la6Var.f403921r;
            if (linkedList.size() <= 0) {
                m2.e("MicroMsg.TopStory.TopStoryFloatBallHelper", "handleBallInfoClicked, cache video list size == 0", null);
                return;
            }
            ja6 ja6Var = new ja6();
            ja6Var.f402224i = la6Var.f403919p;
            ja6Var.f402228p = la6Var.f403914h;
            ma6 ma6Var = (ma6) linkedList.get(0);
            ja6Var.f402227o = ma6Var;
            String str = ma6Var.f404806h;
            ja6Var.f402219d = str;
            ja6Var.f402221f = la6Var.f403912f;
            ja6Var.f402220e = la6Var.f403911e;
            ja6Var.f402222g = la6Var.f403913g;
            ja6Var.f402223h = la6Var.f403915i;
            String str2 = la6Var.f403916m;
            ja6Var.f402230r = str2;
            ja6Var.A = la6Var.f403918o;
            ja6Var.f402231s = la6Var.f403917n;
            ja6Var.f402226n = la6Var.f403920q;
            ja6Var.f402229q = la6Var.f403922s;
            m2.j("MicroMsg.TopStory.TopStoryFloatBallHelper", "handleBallInfoClicked, contextId:%s videoId:%s", str2, str);
            l2.r(((f0) ((z) n0.c(z.class))).aa(), ja6Var);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        A1().f87673f = 7;
    }

    public void x2(ja6 ja6Var, ma6 ma6Var) {
        m2.j("MicroMsg.TopStory.TopStoryFloatBallHelper", "updateFloatBallData contextId:%s videoId:%s", ja6Var.f402230r, ma6Var.f404806h);
        la6 la6Var = new la6();
        la6Var.f403910d = ja6Var.f402219d;
        la6Var.f403911e = ja6Var.f402220e;
        if (x8.K0(ja6Var.f402225m)) {
            la6Var.f403912f = ja6Var.f402221f;
        } else {
            la6Var.f403912f = ja6Var.f402225m;
        }
        la6Var.f403913g = ja6Var.f402222g;
        la6Var.f403914h = ja6Var.f402228p;
        la6Var.f403916m = ja6Var.f402230r;
        la6Var.f403918o = ja6Var.A;
        la6Var.f403917n = ja6Var.f402231s;
        la6Var.f403915i = ja6Var.f402223h;
        la6Var.f403919p = ja6Var.f402224i;
        la6Var.f403920q = ja6Var.f402226n;
        la6Var.f403922s = ja6Var.f402229q;
        la6Var.f403921r.add(ma6Var);
        try {
            b2(ma6Var.f404802d);
            X1("key_context", la6Var.toByteArray());
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryFloatBallHelper", e16, "updateFloatBallData exception:%s", e16);
        }
        A1().f87674g = la6Var.f403912f;
        A1().f87675h = ma6Var.f404806h;
        A1().f87672e = la6Var.f403919p;
        G0();
    }
}
