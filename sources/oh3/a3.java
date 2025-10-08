package oh3;

import android.os.SystemClock;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.record.ui.RecordVoiceBaseView;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public class a3 implements com.tencent.mm.modelbase.x0, com.tencent.mm.modelbase.y0, s7 {

    /* renamed from: p, reason: collision with root package name */
    public static SensorController f319617p;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.c1 f319618d;

    /* renamed from: e, reason: collision with root package name */
    public String f319619e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f319620f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f319621g;

    /* renamed from: i, reason: collision with root package name */
    public final u7 f319623i;

    /* renamed from: n, reason: collision with root package name */
    public int f319625n;

    /* renamed from: h, reason: collision with root package name */
    public boolean f319622h = false;

    /* renamed from: m, reason: collision with root package name */
    public long f319624m = -1;

    /* renamed from: o, reason: collision with root package name */
    public final List f319626o = new LinkedList();

    public a3() {
        this.f319620f = true;
        ((f7) ((com.tencent.mm.modelbase.d1) bv4.n0.c(com.tencent.mm.modelbase.d1.class))).getClass();
        vk.j jVar = new vk.j(com.tencent.mm.sdk.platformtools.a3.f181960a, 0);
        this.f319618d = jVar;
        Boolean bool = (Boolean) n8.b().q().l(26, Boolean.FALSE);
        this.f319621g = bool.booleanValue();
        this.f319620f = true ^ bool.booleanValue();
        jVar.f383675p = this;
        jVar.f383674o = this;
        if (nf1.f.sa() || nf1.f.ma()) {
            jVar.e(false);
        } else {
            jVar.e(this.f319620f);
        }
        if (f319617p == null) {
            f319617p = new SensorController(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        if (this.f319623i == null) {
            this.f319623i = new u7(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        c();
        Iterator it = this.f319626o.iterator();
        while (it.hasNext()) {
            RecordVoiceBaseView recordVoiceBaseView = (RecordVoiceBaseView) ((z2) it.next());
            recordVoiceBaseView.c();
            recordVoiceBaseView.f146114h.c();
        }
    }

    public boolean b(String str, int i16) {
        com.tencent.mm.modelbase.c1 c1Var = this.f319618d;
        if (c1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordVoiceHelper", "start play error, path %s, voiceType %d, player is null", str, Integer.valueOf(i16));
            return false;
        }
        ((vk.j) c1Var).g(false);
        Iterator it = this.f319626o.iterator();
        while (it.hasNext()) {
            RecordVoiceBaseView recordVoiceBaseView = (RecordVoiceBaseView) ((z2) it.next());
            recordVoiceBaseView.getClass();
            boolean z16 = x8.f182599a;
            if (!(str == null ? "" : str).equals(recordVoiceBaseView.f146116m)) {
                recordVoiceBaseView.c();
            }
        }
        SensorController sensorController = f319617p;
        if (sensorController != null && !sensorController.f181941h) {
            sensorController.b(this);
            if (this.f319623i.a(new y2(this))) {
                this.f319624m = 0L;
            } else {
                this.f319624m = -1L;
            }
        }
        this.f319619e = str;
        this.f319625n = i16;
        if (!x8.K0(str)) {
            if (((vk.j) c1Var).f(str, this.f319620f, true, i16)) {
                com.tencent.mm.sdk.platformtools.f3.a("keep_app_silent");
                return true;
            }
        }
        return false;
    }

    public void c() {
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        com.tencent.mm.modelbase.c1 c1Var = this.f319618d;
        if (c1Var != null) {
            ((vk.j) c1Var).g(false);
        }
        SensorController sensorController = f319617p;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = this.f319623i;
        if (u7Var != null) {
            u7Var.b();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        if (x8.K0(this.f319619e)) {
            return;
        }
        if (this.f319622h) {
            this.f319622h = !z16;
            return;
        }
        if (!z16) {
            long j16 = this.f319624m;
            if (j16 != -1 && SystemClock.elapsedRealtime() - j16 > 400) {
                this.f319622h = true;
                return;
            }
        }
        this.f319622h = false;
        com.tencent.mm.modelbase.c1 c1Var = this.f319618d;
        if (c1Var != null) {
            c1Var.getClass();
        }
        if (this.f319621g) {
            if (c1Var != null) {
                ((vk.j) c1Var).e(false);
            }
            this.f319620f = false;
        } else {
            if (c1Var != null && !((vk.j) c1Var).b()) {
                ((vk.j) c1Var).e(true);
                this.f319620f = true;
                return;
            }
            if (c1Var != null) {
                ((vk.j) c1Var).e(z16);
            }
            this.f319620f = z16;
            if (z16) {
                return;
            }
            b(this.f319619e, this.f319625n);
        }
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        c();
        Iterator it = this.f319626o.iterator();
        while (it.hasNext()) {
            RecordVoiceBaseView recordVoiceBaseView = (RecordVoiceBaseView) ((z2) it.next());
            recordVoiceBaseView.c();
            recordVoiceBaseView.f146114h.c();
        }
    }
}
