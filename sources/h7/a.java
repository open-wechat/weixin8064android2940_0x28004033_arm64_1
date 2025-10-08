package h7;

import java.io.File;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f259498a;

    /* renamed from: b, reason: collision with root package name */
    public long f259499b;

    /* renamed from: c, reason: collision with root package name */
    public int f259500c;

    /* renamed from: d, reason: collision with root package name */
    public int f259501d;

    /* renamed from: e, reason: collision with root package name */
    public int f259502e;

    /* renamed from: f, reason: collision with root package name */
    public e7.c f259503f;

    /* renamed from: g, reason: collision with root package name */
    public i7.a f259504g;

    /* renamed from: h, reason: collision with root package name */
    public int f259505h;

    /* renamed from: i, reason: collision with root package name */
    public int f259506i;

    /* renamed from: j, reason: collision with root package name */
    public File f259507j;

    public static boolean a(e7.c cVar) {
        g7.a aVar;
        ArrayList arrayList;
        if (cVar == null) {
            return false;
        }
        if (1 != cVar.getVersion()) {
            return 2 == cVar.getVersion() && (arrayList = (aVar = (g7.a) cVar).f236436b) != null && arrayList.size() >= 1 && ((g7.c) aVar.f236436b.get(0)).f236438b != null && ((g7.c) aVar.f236436b.get(0)).f236438b.size() >= 1 && ((e7.e) ((g7.c) aVar.f236436b.get(0)).f236438b.get(0)).f219476a != null;
        }
        f7.a aVar2 = (f7.a) cVar;
        ArrayList arrayList2 = aVar2.f226163b;
        return (arrayList2 == null || arrayList2.size() < 1 || ((e7.e) aVar2.f226163b.get(0)).f219476a == null) ? false : true;
    }

    public void b() {
        this.f259498a = null;
        this.f259499b = 0L;
        this.f259500c = 0;
        this.f259501d = 0;
        this.f259502e = 0;
        this.f259503f = null;
        this.f259504g = null;
        this.f259505h = 0;
        this.f259506i = 0;
    }

    public String toString() {
        return "CurrentPlayingHeInfo{mHeString='" + this.f259498a + "', mStartTime=" + this.f259499b + ", mLoop=" + this.f259500c + ", mAmplitude=" + this.f259501d + ", mFreq=" + this.f259502e + ", mHeRoot=" + this.f259503f + ", mSyncCallback=" + this.f259504g + ", mStartPosition=" + this.f259505h + ", mStatus:" + this.f259506i + '}';
    }
}
