package qm2;

import com.tencent.mm.plugin.vlog.model.z;
import wq4.c40;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final c40 f338113a;

    /* renamed from: b, reason: collision with root package name */
    public z f338114b;

    /* renamed from: c, reason: collision with root package name */
    public float f338115c;

    /* renamed from: d, reason: collision with root package name */
    public int f338116d;

    /* renamed from: e, reason: collision with root package name */
    public int f338117e;

    /* renamed from: f, reason: collision with root package name */
    public int f338118f;

    public o(c40 compositionInfo, z exportResult, float f16, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        f16 = (i19 & 4) != 0 ? 0.0f : f16;
        i16 = (i19 & 8) != 0 ? -1 : i16;
        i17 = (i19 & 16) != 0 ? 0 : i17;
        i18 = (i19 & 32) != 0 ? 0 : i18;
        kotlin.jvm.internal.o.g(compositionInfo, "compositionInfo");
        kotlin.jvm.internal.o.g(exportResult, "exportResult");
        this.f338113a = compositionInfo;
        this.f338114b = exportResult;
        this.f338115c = f16;
        this.f338116d = i16;
        this.f338117e = i17;
        this.f338118f = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.o.b(this.f338113a, oVar.f338113a) && kotlin.jvm.internal.o.b(this.f338114b, oVar.f338114b) && Float.compare(this.f338115c, oVar.f338115c) == 0 && this.f338116d == oVar.f338116d && this.f338117e == oVar.f338117e && this.f338118f == oVar.f338118f;
    }

    public int hashCode() {
        return (((((((((this.f338113a.hashCode() * 31) + this.f338114b.hashCode()) * 31) + Float.hashCode(this.f338115c)) * 31) + Integer.hashCode(this.f338116d)) * 31) + Integer.hashCode(this.f338117e)) * 31) + Integer.hashCode(this.f338118f);
    }

    public String toString() {
        return "ProcessResult(compositionInfo=" + this.f338113a + ", exportResult=" + this.f338114b + ", videoQuality=" + this.f338115c + ", retCode=" + this.f338116d + ", zipRetCode=" + this.f338117e + ", zipTime=" + this.f338118f + ')';
    }
}
