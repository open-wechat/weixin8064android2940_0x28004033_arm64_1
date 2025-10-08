package gs;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigForwardNewRecordDetail;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigNewRecordDetail;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.r6;
import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.flow.m2;
import rg0.j1;
import yt.u2;

@cv4.b
/* loaded from: classes7.dex */
public final class m extends ug0.o implements hs.b0 {

    /* renamed from: m */
    public final oh5.g f255559m = oh5.h.a(j.f255555d);

    /* renamed from: n */
    public final oh5.g f255560n = oh5.h.a(i.f255554d);

    /* renamed from: o */
    public final oh5.g f255561o = oh5.h.a(l.f255558d);

    public void Ca(String mediaId) {
        LifecycleScope lifecycleScope;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        is.f.f272253f.a();
        m2 m2VarDa = ((wv.f) ((xv.x) n0.c(xv.x.class))).da(mediaId);
        rg0.b bVar = j1.b().f345549g;
        if (bVar == null || (lifecycleScope = bVar.f345451e) == null) {
            return;
        }
        us4.i.d(lifecycleScope, null, new is.c(m2VarDa, mediaId, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String Fa(xn4.w r15) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gs.m.Fa(xn4.w):java.lang.String");
    }

    public String Ia(g73.f msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        int i16 = msgInfo.f236587d;
        if (msgInfo.getInteger(i16 + 4) == 1) {
            String strJ = a3.j(R.string.ys);
            kotlin.jvm.internal.o.f(strJ, "getString(...)");
            return strJ;
        }
        if (msgInfo.getInteger(i16 + 4) == 3) {
            String strJ2 = a3.j(R.string.xd);
            kotlin.jvm.internal.o.f(strJ2, "getString(...)");
            return strJ2;
        }
        if (msgInfo.getInteger(i16 + 4) == 43) {
            String strJ3 = a3.j(R.string.zi);
            kotlin.jvm.internal.o.f(strJ3, "getString(...)");
            return strJ3;
        }
        if (msgInfo.getInteger(i16 + 4) == 49) {
            int integer = msgInfo.getInteger(i16 + 5);
            if (integer == 1) {
                String strJ4 = a3.j(R.string.ys);
                kotlin.jvm.internal.o.f(strJ4, "getString(...)");
                return strJ4;
            }
            if (integer == 2) {
                String strJ5 = a3.j(R.string.xd);
                kotlin.jvm.internal.o.f(strJ5, "getString(...)");
                return strJ5;
            }
            if (integer == 6) {
                String strJ6 = a3.j(R.string.uv);
                kotlin.jvm.internal.o.f(strJ6, "getString(...)");
                return strJ6;
            }
            if (integer == 16) {
                String strJ7 = a3.j(R.string.xl);
                kotlin.jvm.internal.o.f(strJ7, "getString(...)");
                return strJ7;
            }
            if (integer == 48) {
                String strJ8 = a3.j(R.string.ve);
                kotlin.jvm.internal.o.f(strJ8, "getString(...)");
                return strJ8;
            }
            if (integer == 75) {
                String strJ9 = a3.j(R.string.za);
                kotlin.jvm.internal.o.f(strJ9, "getString(...)");
                return strJ9;
            }
            if (integer == 2000 || integer == 2011) {
                String strJ10 = a3.j(R.string.x6);
                kotlin.jvm.internal.o.f(strJ10, "getString(...)");
                return strJ10;
            }
        }
        String string = a3.f181960a.getString(R.string.wb);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public void Ka(xn4.w recordInfoItem, AtomicLong maxSingleFileSize, AtomicLong totalFileSize) {
        xn4.w wVarK;
        kotlin.jvm.internal.o.g(recordInfoItem, "recordInfoItem");
        kotlin.jvm.internal.o.g(maxSingleFileSize, "maxSingleFileSize");
        kotlin.jvm.internal.o.g(totalFileSize, "totalFileSize");
        for (xn4.h hVar : recordInfoItem.k()) {
            long j16 = hVar.getLong(hVar.f329097d + 7);
            long j17 = maxSingleFileSize.get();
            int i16 = hVar.f329097d;
            if (j16 > j17) {
                maxSingleFileSize.set(hVar.getLong(i16 + 7));
            }
            if (hVar.getLong(i16 + 11) > maxSingleFileSize.get()) {
                maxSingleFileSize.set(hVar.getLong(i16 + 11));
            }
            if (hVar.getInteger(i16 + 2) == 17 || hVar.getInteger(i16 + 2) == 21) {
                xn4.h0 h0VarL = hVar.L();
                if (h0VarL != null && (wVarK = h0VarL.k()) != null) {
                    Ka(wVarK, maxSingleFileSize, totalFileSize);
                }
            } else {
                totalFileSize.set(totalFileSize.get() + hVar.getLong(i16 + 11) + hVar.getLong(i16 + 7));
            }
        }
    }

    public r6 Ma() {
        return vj0.b.i0(j1.b().j() + "_BaseRecordSendApi");
    }

    public final HashMap Na() {
        return (HashMap) ((oh5.n) this.f255561o).getValue();
    }

    public boolean Pa(xn4.h recordDataItem) {
        kotlin.jvm.internal.o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        return (wk5.n0.K(recordDataItem.getString(i16 + 4)) ^ true) || (wk5.n0.K(recordDataItem.getString(i16 + 8)) ^ true) || (wk5.n0.K(recordDataItem.g0()) ^ true) || (wk5.n0.K(recordDataItem.e0()) ^ true);
    }

    public boolean Ra(String fromTalker) {
        kotlin.jvm.internal.o.g(fromTalker, "fromTalker");
        if (qy1.d.g().c(new RepairerConfigForwardNewRecordDetail()) == 1) {
            ((xt.o) ((u2) n0.c(u2.class))).getClass();
            if (!bu0.z.f(fromTalker)) {
                return true;
            }
        }
        return false;
    }

    public boolean Sa(String fromTalker) {
        kotlin.jvm.internal.o.g(fromTalker, "fromTalker");
        if (qy1.d.g().c(new RepairerConfigNewRecordDetail()) == 1) {
            ((xt.o) ((u2) n0.c(u2.class))).getClass();
            if (!bu0.z.f(fromTalker)) {
                return true;
            }
        }
        return false;
    }

    public void Ta(int i16, Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        ((HashMap) ((oh5.n) this.f255559m).getValue()).put(Integer.valueOf(i16), clazz);
    }

    public void cb(int i16, Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        ((HashMap) ((oh5.n) this.f255560n).getValue()).put(Integer.valueOf(i16), clazz);
    }

    public void hb(int i16, Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        Na().put(Integer.valueOf(i16), clazz);
    }

    @Override // ug0.o, bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        Ta(1, us.h.class);
        Ta(34, us.k.class);
        Ta(48, us.f.class);
        Ta(3, us.e.class);
        Ta(43, us.j.class);
        Ta(42, us.d.class);
        Ta(66, us.d.class);
        Ta(67, us.g.class);
        Ta(47, us.c.class);
        Ta(49, vs.d.class);
        cb(8, us.c.class);
        cb(2000, us.i.class);
        cb(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, us.i.class);
        cb(57, vs.c.class);
        cb(1, vs.c.class);
        cb(53, vs.c.class);
        cb(74, vs.g.class);
        cb(2, vs.b.class);
        cb(3, xs.a.class);
        cb(76, xs.c.class);
        cb(92, xs.c.class);
        cb(93, xs.b.class);
        cb(4, vs.j.class);
        cb(5, vs.j.class);
        cb(129, ws.i.class);
        cb(51, ws.i.class);
        cb(63, ws.d.class);
        cb(88, ws.d.class);
        cb(82, ws.h.class);
        cb(94, ws.j.class);
        cb(111, ws.j.class);
        cb(113, ws.e.class);
        cb(72, ws.k.class);
        cb(59, ws.k.class);
        cb(50, ws.g.class);
        cb(105, ws.f.class);
        cb(73, ws.c.class);
        cb(6, vs.f.class);
        cb(7, us.i.class);
        cb(46, us.i.class);
        cb(36, vs.a.class);
        cb(33, vs.a.class);
        cb(44, us.b.class);
        cb(48, us.i.class);
        cb(68, vs.h.class);
        cb(19, vs.i.class);
        cb(24, vs.i.class);
        cb(16, us.i.class);
        cb(75, ws.a.class);
        cb(101, vs.e.class);
        cb(119, ws.b.class);
        cb(120, ws.b.class);
        hb(2, ss.n.class);
        hb(15, ss.x.class);
        hb(4, ss.x.class);
        hb(8, ss.j.class);
        hb(36, ss.t.class);
        hb(5, ss.t.class);
        hb(19, ss.t.class);
        hb(29, ss.t.class);
        hb(32, ss.t.class);
        hb(33, ss.t.class);
        hb(7, ss.t.class);
        hb(17, ss.r.class);
        Na().put(10044, ss.t.class);
    }
}
