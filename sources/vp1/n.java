package vp1;

import android.content.Context;
import android.os.Looper;
import aw0.t2;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.pluginsdk.model.n2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import rg0.j1;

/* loaded from: classes10.dex */
public class n extends Thread implements Runnable {

    /* renamed from: r */
    public static final HashMap f385331r = new HashMap();

    /* renamed from: s */
    public static final Object f385332s = new byte[0];

    /* renamed from: t */
    public static m6 f385333t;

    /* renamed from: d */
    public final List f385334d;

    /* renamed from: i */
    public final o f385339i;

    /* renamed from: m */
    public final qp1.i f385340m;

    /* renamed from: n */
    public final String f385341n;

    /* renamed from: o */
    public final String f385342o;

    /* renamed from: p */
    public final n2 f385343p = new n2();

    /* renamed from: q */
    public boolean f385344q = false;

    /* renamed from: e */
    public final List f385335e = new ArrayList();

    /* renamed from: f */
    public final List f385336f = new ArrayList();

    /* renamed from: h */
    public final List f385338h = new ArrayList();

    /* renamed from: g */
    public final List f385337g = new ArrayList();

    public n(List list, String str, String str2, qp1.i iVar, o oVar) {
        this.f385334d = list;
        this.f385339i = oVar;
        this.f385340m = iVar;
        this.f385342o = str2;
        this.f385341n = str;
    }

    public final void a(int i16, String str, String str2, int i17, VideoTransPara videoTransPara, Context context, String str3) {
        m2.j("MicroMsg.EditorVideoCompress", "finish to import %s to %s | ret %d | duration %d", str2, str, Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this) {
            ((ArrayList) this.f385335e).add(Integer.valueOf(i16));
            ((ArrayList) this.f385336f).add(str);
            ((ArrayList) this.f385337g).add(str2);
            ((ArrayList) this.f385338h).add(Integer.valueOf(i17));
        }
        if (i16 != -50002 && i16 != -50008) {
            if (i16 == -50006) {
                if (x8.K0(str)) {
                    m2.s("MicroMsg.EditorVideoCompress", "do insertVideoStorage, but file name is null", null);
                } else {
                    t2 t2Var = new t2();
                    t2Var.f9961a = str;
                    t2Var.f9976m = 1;
                    t2Var.f9980q = null;
                    t2Var.f9982s = (String) j1.u().d().l(2, "");
                    t2Var.f9973j = x8.i1();
                    t2Var.f9974k = x8.i1();
                    t2Var.f9986w = null;
                    t2Var.f9985v = str2;
                    if (!x8.K0(str2)) {
                        t2Var.f9983t = 1;
                    }
                    t2Var.f9969f = 0;
                    aw0.m2.ya().u(t2Var);
                }
                if (f385333t == null) {
                    f385333t = new m6(10, "remuxing-thread-" + System.currentTimeMillis(), 1, Looper.getMainLooper());
                }
                m mVar = new m(null);
                synchronized (f385332s) {
                    f385331r.put(str, mVar);
                }
                mVar.f179100d = str;
                mVar.f179101e = str2;
                mVar.f179102f = this.f385342o;
                mVar.f179107n = videoTransPara;
                mVar.f179105i = 1;
                mVar.f385330z = this.f385339i;
                mVar.f385329y = this.f385340m;
                mVar.f179115v = com.tencent.mm.modelvideoh265toh264.j.h(str2);
                new ArrayList();
                new ArrayList();
                mVar.f179108o = this.f385343p.f179088a;
                f385333t.a(mVar);
            } else if (i16 >= 0) {
                this.f385344q = true;
            }
        }
        if (this.f385339i != null) {
            x3.h(new l(this, i16, str3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0397  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.n.run():void");
    }
}
