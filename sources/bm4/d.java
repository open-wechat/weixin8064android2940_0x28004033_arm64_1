package bm4;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.b1;
import com.tencent.mm.modelbase.c1;
import com.tencent.mm.modelbase.d1;
import com.tencent.mm.modelbase.x0;
import com.tencent.mm.modelbase.y0;
import com.tencent.mm.modelbase.z0;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import vk.j;

/* loaded from: classes13.dex */
public class d implements x0, y0, z0, b1, s7 {

    /* renamed from: d */
    public String f17006d;

    /* renamed from: f */
    public boolean f17008f;

    /* renamed from: h */
    public u7 f17010h;

    /* renamed from: m */
    public int f17012m;

    /* renamed from: n */
    public SensorController f17013n;

    /* renamed from: p */
    public c1 f17015p;

    /* renamed from: e */
    public boolean f17007e = true;

    /* renamed from: g */
    public boolean f17009g = false;

    /* renamed from: i */
    public long f17011i = -1;

    /* renamed from: o */
    public final List f17014o = new LinkedList();

    public d() {
        if (this.f17013n == null) {
            this.f17013n = new SensorController(a3.f181960a);
        }
        if (this.f17010h == null) {
            this.f17010h = new u7(a3.f181960a);
        }
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        g();
    }

    public void b(c cVar) {
        if (cVar == null) {
            return;
        }
        List list = this.f17014o;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (cVar == ((c) it.next())) {
                return;
            }
        }
        ((LinkedList) list).add(cVar);
    }

    public void c() {
        g();
        this.f17013n = null;
        this.f17010h = null;
        ((LinkedList) this.f17014o).clear();
        c1 c1Var = this.f17015p;
        if (c1Var != null) {
            j jVar = (j) c1Var;
            jVar.f383675p = null;
            jVar.f383674o = null;
            jVar.f383672m.getClass();
            nf1.f.f310832h.m("music");
            this.f17015p = null;
        }
    }

    public final c1 d() {
        if (this.f17015p == null) {
            ((f7) ((d1) n0.c(d1.class))).getClass();
            this.f17015p = new j(a3.f181960a, 0);
            Boolean bool = (Boolean) n8.b().q().l(26, Boolean.FALSE);
            this.f17008f = bool.booleanValue();
            boolean z16 = !bool.booleanValue();
            this.f17007e = z16;
            c1 c1Var = this.f17015p;
            if (c1Var != null) {
                j jVar = (j) c1Var;
                jVar.f383675p = this;
                jVar.f383674o = this;
                jVar.f383664e = this;
                jVar.f383665f = this;
                jVar.e(z16);
            } else {
                m2.s("MicroMsg.NoteEditorVoiceHelper", "get voice player fail, it is null", null);
            }
        }
        return this.f17015p;
    }

    public boolean e() {
        return this.f17015p != null && ((j) d()).b();
    }

    public boolean f(String str, int i16) {
        ((j) d()).g(false);
        SensorController sensorController = this.f17013n;
        if (sensorController != null && !sensorController.f181941h) {
            sensorController.b(this);
            if (this.f17010h.a(new b(this))) {
                this.f17011i = 0L;
            } else {
                this.f17011i = -1L;
            }
        }
        this.f17006d = str;
        this.f17012m = i16;
        if (!x8.K0(str)) {
            if (((j) d()).f(str, this.f17007e, true, i16)) {
                f3.a("keep_app_silent");
                for (c cVar : this.f17014o) {
                    if (cVar != null) {
                        cVar.d(str);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void g() {
        m2.j("MicroMsg.NoteEditorVoiceHelper", "stop play", null);
        f3.b("keep_app_silent");
        if (this.f17015p != null) {
            ((j) d()).g(false);
        }
        for (c cVar : this.f17014o) {
            if (cVar != null) {
                cVar.c();
            }
        }
        SensorController sensorController = this.f17013n;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = this.f17010h;
        if (u7Var != null) {
            u7Var.b();
        }
    }

    @Override // com.tencent.mm.modelbase.z0
    public void k(boolean z16) {
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        if (x8.K0(this.f17006d)) {
            return;
        }
        if (this.f17009g) {
            this.f17009g = !z16;
            return;
        }
        if (!z16) {
            long j16 = this.f17011i;
            if (j16 != -1 && SystemClock.elapsedRealtime() - j16 > 400) {
                this.f17009g = true;
                return;
            }
        }
        this.f17009g = false;
        c1 c1Var = this.f17015p;
        if (c1Var != null) {
            c1Var.getClass();
        }
        d().getClass();
        if (this.f17008f) {
            ((j) d()).e(false);
            this.f17007e = false;
        } else {
            if (!((j) d()).b()) {
                ((j) d()).e(true);
                this.f17007e = true;
                return;
            }
            ((j) d()).e(z16);
            this.f17007e = z16;
            if (z16) {
                return;
            }
            f(this.f17006d, this.f17012m);
        }
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        if (this.f17015p != null) {
            g();
        }
    }

    @Override // com.tencent.mm.modelbase.b1
    public void onStop() {
        for (c cVar : this.f17014o) {
            if (cVar != null) {
                cVar.c();
            }
        }
        SensorController sensorController = this.f17013n;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = this.f17010h;
        if (u7Var != null) {
            u7Var.b();
        }
    }
}
