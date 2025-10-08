package tl4;

import android.content.Context;
import android.os.Looper;
import aw0.t2;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gb0.g1;
import hb0.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nt0.n8;

/* loaded from: classes10.dex */
public class s extends Thread {

    /* renamed from: r, reason: collision with root package name */
    public static final HashMap f365703r = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public static final Object f365704s = new byte[0];

    /* renamed from: t, reason: collision with root package name */
    public static m6 f365705t;

    /* renamed from: d, reason: collision with root package name */
    public final List f365706d;

    /* renamed from: i, reason: collision with root package name */
    public final q f365711i;

    /* renamed from: m, reason: collision with root package name */
    public final pl4.k f365712m;

    /* renamed from: n, reason: collision with root package name */
    public final String f365713n;

    /* renamed from: o, reason: collision with root package name */
    public final String f365714o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f365715p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f365716q = false;

    /* renamed from: e, reason: collision with root package name */
    public final List f365707e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List f365708f = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final List f365710h = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final List f365709g = new ArrayList();

    public s(List list, String str, String str2, pl4.k kVar, q qVar) {
        this.f365706d = list;
        this.f365711i = qVar;
        this.f365712m = kVar;
        this.f365714o = str2;
        this.f365713n = str;
    }

    public final void a(int i16, String str, String str2, int i17, VideoTransPara videoTransPara, Context context, String str3) {
        m2.j("MicroMsg.NoteVideoCompress", "finish to import %s to %s | ret %d | duration %d", str2, str, Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this) {
            ((ArrayList) this.f365707e).add(Integer.valueOf(i16));
            ((ArrayList) this.f365708f).add(str);
            ((ArrayList) this.f365709g).add(str2);
            ((ArrayList) this.f365710h).add(Integer.valueOf(i17));
        }
        if (i16 == -50002) {
            x3.h(new p(this, context, context.getString(R.string.k76)));
        } else if (i16 == -50008) {
            x3.h(new p(this, context, context.getString(R.string.f49181k74)));
        } else if (i16 == -50006) {
            if (x8.K0(str)) {
                m2.s("MicroMsg.NoteVideoCompress", "do insertVideoStorage, but file name is null", null);
            } else {
                t2 t2Var = new t2();
                t2Var.f9961a = str;
                t2Var.f9976m = 1;
                t2Var.f9980q = null;
                t2Var.f9982s = (String) n8.b().q().l(2, "");
                t2Var.f9973j = x8.i1();
                t2Var.f9974k = x8.i1();
                t2Var.f9986w = null;
                t2Var.f9985v = str2;
                if (!x8.K0(str2)) {
                    t2Var.f9983t = 1;
                }
                t2Var.f9969f = 0;
                ((g1) ((o0) bv4.n0.c(o0.class))).getClass();
                aw0.m2.ya().u(t2Var);
            }
            if (f365705t == null) {
                f365705t = new m6(5, "remuxing-thread-" + System.currentTimeMillis(), 1, Looper.getMainLooper());
            }
            r rVar = new r(null);
            synchronized (f365704s) {
                f365703r.put(str, rVar);
            }
            rVar.f365693d = str;
            rVar.f365694e = str2;
            rVar.f365695f = this.f365714o;
            rVar.f365697h = videoTransPara;
            rVar.f365702p = this.f365711i;
            rVar.f365698i = this.f365712m;
            f365705t.a(rVar);
        } else if (i16 < 0) {
            x3.h(new p(this, context, context.getString(R.string.f49182k75)));
        } else {
            this.f365716q = true;
        }
        if (this.f365711i == null || this.f365715p) {
            return;
        }
        x3.h(new o(this, str3, i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b4  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 864
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.s.run():void");
    }
}
