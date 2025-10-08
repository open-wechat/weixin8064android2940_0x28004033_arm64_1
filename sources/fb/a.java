package fb;

import com.luggage.trace.Frame;
import com.luggage.trace.MemoryUsages;
import com.luggage.trace.ProfileInfo;
import com.luggage.trace.ScreenShotInfo;
import com.luggage.trace.TracerJni;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements b {

    /* renamed from: b */
    public ProfileInfo f227654b;

    /* renamed from: a */
    public final TracerJni f227653a = new TracerJni();

    /* renamed from: c */
    public final ArrayList f227655c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f227656d = new ArrayList();

    @Override // fb.b
    public void a(long j16, long j17, double d16) {
        ArrayList arrayList = this.f227656d;
        TracerJni tracerJni = this.f227653a;
        arrayList.add(new MemoryUsages(tracerJni != null ? tracerJni.getJsHeapSizeUsed() : 0L, j17, d16));
    }

    @Override // fb.b
    public void b(String data, double d16) {
        o.g(data, "data");
        this.f227655c.add(new ScreenShotInfo(data, d16));
    }

    @Override // fb.b
    public void c(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.traceBegin(category, name);
        }
    }

    @Override // fb.b
    public void d(long j16, long j17) {
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.initTraceBinding(j16, j17);
        }
    }

    @Override // fb.b
    public void e(String filePath) {
        o.g(filePath, "filePath");
        TracerJni tracerJni = this.f227653a;
        this.f227654b = tracerJni != null ? tracerJni.profileStop() : null;
    }

    @Override // fb.b
    public void f(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.traceFrame(category, name, d16, d17);
        }
    }

    @Override // fb.b
    public void g() {
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.traceEnd();
        }
    }

    @Override // fb.b
    public ProfileInfo h() {
        ProfileInfo profileInfo = this.f227654b;
        o.d(profileInfo);
        double startTime = profileInfo.getStartTime();
        ProfileInfo profileInfo2 = this.f227654b;
        o.d(profileInfo2);
        double endTime = profileInfo2.getEndTime();
        ProfileInfo profileInfo3 = this.f227654b;
        o.d(profileInfo3);
        ArrayList<Frame> frameList = profileInfo3.getFrameList();
        ProfileInfo profileInfo4 = this.f227654b;
        o.d(profileInfo4);
        return new ProfileInfo(startTime, endTime, frameList, profileInfo4.getEventList(), this.f227655c, this.f227656d);
    }

    @Override // fb.b
    public void i() {
        this.f227654b = null;
        this.f227655c.clear();
        this.f227656d.clear();
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.profileStart();
        }
    }

    @Override // fb.b
    public void init() {
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.init();
        }
    }

    @Override // fb.b
    /* renamed from: isTracing */
    public boolean getF27432a() {
        return true;
    }

    @Override // fb.b
    public void j(int i16) {
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.traceEnd2(i16);
        }
    }

    @Override // fb.b
    public int k(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            return tracerJni.traceBegin2(category, name);
        }
        return -1;
    }

    @Override // fb.b
    public void release() {
        TracerJni tracerJni = this.f227653a;
        if (tracerJni != null) {
            tracerJni.release();
        }
    }
}
