package y33;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f429394a;

    /* renamed from: b, reason: collision with root package name */
    public final String f429395b;

    /* renamed from: c, reason: collision with root package name */
    public long f429396c;

    /* renamed from: d, reason: collision with root package name */
    public long f429397d;

    /* renamed from: e, reason: collision with root package name */
    public long f429398e;

    /* renamed from: f, reason: collision with root package name */
    public long f429399f;

    /* renamed from: g, reason: collision with root package name */
    public long f429400g;

    /* renamed from: h, reason: collision with root package name */
    public long f429401h;

    /* renamed from: i, reason: collision with root package name */
    public long f429402i;

    /* renamed from: j, reason: collision with root package name */
    public long f429403j;

    public n(String bizName, String str, long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, int i16, kotlin.jvm.internal.i iVar) {
        String sessionID = (i16 & 2) != 0 ? String.valueOf(System.currentTimeMillis()) : str;
        long j36 = (i16 & 4) != 0 ? 0L : j16;
        long j37 = (i16 & 8) != 0 ? 0L : j17;
        long j38 = (i16 & 16) != 0 ? 0L : j18;
        long j39 = (i16 & 32) != 0 ? 0L : j19;
        long j46 = (i16 & 64) != 0 ? 0L : j26;
        long j47 = (i16 & 128) != 0 ? 0L : j27;
        long j48 = (i16 & 256) != 0 ? 0L : j28;
        long j49 = (i16 & 512) != 0 ? 0L : j29;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(sessionID, "sessionID");
        this.f429394a = bizName;
        this.f429395b = sessionID;
        this.f429396c = j36;
        this.f429397d = j37;
        this.f429398e = j38;
        this.f429399f = j39;
        this.f429400g = j46;
        this.f429401h = j47;
        this.f429402i = j48;
        this.f429403j = j49;
    }

    public final void a() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f429403j = jElapsedRealtime;
        i.H9(j.f429387e, this.f429395b, this.f429394a, IMagicBrushMonitor$TimeCostScene.DESTROY, jElapsedRealtime - this.f429402i, null, 0.0f, 48, null);
    }

    public final void b() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f429399f = jElapsedRealtime;
        i.H9(j.f429387e, this.f429395b, this.f429394a, IMagicBrushMonitor$TimeCostScene.SETUP, jElapsedRealtime - this.f429398e, null, 0.0f, 48, null);
    }

    public final void c() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f429401h = jElapsedRealtime;
        i.H9(j.f429387e, this.f429395b, this.f429394a, IMagicBrushMonitor$TimeCostScene.START, jElapsedRealtime - this.f429400g, null, 0.0f, 48, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(this.f429394a, nVar.f429394a) && kotlin.jvm.internal.o.b(this.f429395b, nVar.f429395b) && this.f429396c == nVar.f429396c && this.f429397d == nVar.f429397d && this.f429398e == nVar.f429398e && this.f429399f == nVar.f429399f && this.f429400g == nVar.f429400g && this.f429401h == nVar.f429401h && this.f429402i == nVar.f429402i && this.f429403j == nVar.f429403j;
    }

    public int hashCode() {
        return (((((((((((((((((this.f429394a.hashCode() * 31) + this.f429395b.hashCode()) * 31) + Long.hashCode(this.f429396c)) * 31) + Long.hashCode(this.f429397d)) * 31) + Long.hashCode(this.f429398e)) * 31) + Long.hashCode(this.f429399f)) * 31) + Long.hashCode(this.f429400g)) * 31) + Long.hashCode(this.f429401h)) * 31) + Long.hashCode(this.f429402i)) * 31) + Long.hashCode(this.f429403j);
    }

    public String toString() {
        return "MagicBrushRuntimeInfo(bizName=" + this.f429394a + ", sessionID=" + this.f429395b + ", bindServiceStartTime=" + this.f429396c + ", bindServiceEndTime=" + this.f429397d + ", setupStartTime=" + this.f429398e + ", setupEndTime=" + this.f429399f + ", startStartTime=" + this.f429400g + ", startEndTime=" + this.f429401h + ", destroyStartTime=" + this.f429402i + ", destroyEndTime=" + this.f429403j + ')';
    }
}
