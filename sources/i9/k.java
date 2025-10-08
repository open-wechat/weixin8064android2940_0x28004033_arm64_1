package i9;

import java.io.File;

/* loaded from: classes8.dex */
public abstract class k implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f268438d;

    /* renamed from: e, reason: collision with root package name */
    public final long f268439e;

    /* renamed from: f, reason: collision with root package name */
    public final long f268440f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f268441g;

    /* renamed from: h, reason: collision with root package name */
    public final File f268442h;

    /* renamed from: i, reason: collision with root package name */
    public final long f268443i;

    public k(String str, long j16, long j17, long j18, File file) {
        this.f268438d = str;
        this.f268439e = j16;
        this.f268440f = j17;
        this.f268441g = file != null;
        this.f268442h = file;
        this.f268443i = j18;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        String str = kVar.f268438d;
        String str2 = this.f268438d;
        if (!str2.equals(str)) {
            return str2.compareTo(kVar.f268438d);
        }
        long j16 = this.f268439e - kVar.f268439e;
        if (j16 == 0) {
            return 0;
        }
        return j16 < 0 ? -1 : 1;
    }
}
