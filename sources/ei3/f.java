package ei3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public long f221626f;

    /* renamed from: g, reason: collision with root package name */
    public long f221627g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f221628h;

    /* renamed from: i, reason: collision with root package name */
    public int f221629i;

    /* renamed from: m, reason: collision with root package name */
    public AudioCacheInfo f221630m;

    /* renamed from: n, reason: collision with root package name */
    public int f221631n;

    /* renamed from: d, reason: collision with root package name */
    public String f221624d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f221625e = "";

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f221632o = new ArrayList();

    public final ArrayList a() {
        return this.f221632o;
    }

    public final String b() {
        return this.f221625e;
    }

    public final String c() {
        return this.f221624d;
    }

    public final long d() {
        return this.f221626f;
    }

    public final boolean e() {
        return this.f221628h;
    }

    public String toString() {
        return "CaptureInfo(sourceVideoPath='" + this.f221624d + "', sourceThumb='" + this.f221625e + "', remuxStart=" + this.f221626f + ", remuxEnd=" + this.f221627g + ", isCaptureVideo=" + this.f221628h + ", audioMixType=" + this.f221629i + ", audioInfo=" + this.f221630m + ", videoRotate=" + this.f221631n + ')';
    }
}
