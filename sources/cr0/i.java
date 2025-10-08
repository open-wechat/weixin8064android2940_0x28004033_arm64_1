package cr0;

import com.tencent.tavkit.component.TAVExporter;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public yf.c f205486a;

    /* renamed from: b, reason: collision with root package name */
    public final am0.j f205487b;

    /* renamed from: c, reason: collision with root package name */
    public int f205488c;

    /* renamed from: d, reason: collision with root package name */
    public int f205489d;

    /* renamed from: e, reason: collision with root package name */
    public int f205490e;

    public i(yf.c level, am0.j outputSize, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        level = (i19 & 1) != 0 ? yf.c.DIMENSION_LEVEL_720 : level;
        outputSize = (i19 & 2) != 0 ? new am0.j(TAVExporter.VIDEO_EXPORT_WIDTH, 1280) : outputSize;
        i16 = (i19 & 4) != 0 ? 233333 : i16;
        i17 = (i19 & 8) != 0 ? 41000 : i17;
        i18 = (i19 & 16) != 0 ? 30 : i18;
        o.g(level, "level");
        o.g(outputSize, "outputSize");
        this.f205486a = level;
        this.f205487b = outputSize;
        this.f205488c = i16;
        this.f205489d = i17;
        this.f205490e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f205486a == iVar.f205486a && o.b(this.f205487b, iVar.f205487b) && this.f205488c == iVar.f205488c && this.f205489d == iVar.f205489d && this.f205490e == iVar.f205490e;
    }

    public int hashCode() {
        return (((((((this.f205486a.hashCode() * 31) + this.f205487b.hashCode()) * 31) + Integer.hashCode(this.f205488c)) * 31) + Integer.hashCode(this.f205489d)) * 31) + Integer.hashCode(this.f205490e);
    }

    public String toString() {
        return "TemplateOutputInfo(level=" + this.f205486a + ", outputSize=" + this.f205487b + ", videoBitsPerFrame=" + this.f205488c + ", averageAudioBitRate=" + this.f205489d + ", maxKeyframeInterval=" + this.f205490e + ')';
    }
}
