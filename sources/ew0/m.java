package ew0;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f224339a;

    /* renamed from: b, reason: collision with root package name */
    public final int f224340b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f224341c;

    /* renamed from: d, reason: collision with root package name */
    public final int f224342d;

    /* renamed from: e, reason: collision with root package name */
    public final long f224343e;

    /* renamed from: f, reason: collision with root package name */
    public final float f224344f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f224345g;

    public m(String filePath, int i16, ByteBuffer bufferData, int i17, long j16, float f16, boolean z16) {
        o.g(filePath, "filePath");
        o.g(bufferData, "bufferData");
        this.f224339a = filePath;
        this.f224340b = i16;
        this.f224341c = bufferData;
        this.f224342d = i17;
        this.f224343e = j16;
        this.f224344f = f16;
        this.f224345g = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.f224339a, mVar.f224339a) && this.f224340b == mVar.f224340b && o.b(this.f224341c, mVar.f224341c) && this.f224342d == mVar.f224342d && this.f224343e == mVar.f224343e && Float.compare(this.f224344f, mVar.f224344f) == 0 && this.f224345g == mVar.f224345g;
    }

    public int hashCode() {
        return (((((((((((this.f224339a.hashCode() * 31) + Integer.hashCode(this.f224340b)) * 31) + this.f224341c.hashCode()) * 31) + Integer.hashCode(this.f224342d)) * 31) + Long.hashCode(this.f224343e)) * 31) + Float.hashCode(this.f224344f)) * 31) + Boolean.hashCode(this.f224345g);
    }

    public String toString() {
        return "RawAudioInfo(filePath=" + this.f224339a + ", indexPos=" + this.f224340b + ", bufferData=" + this.f224341c + ", sampleRate=" + this.f224342d + ", pts=" + this.f224343e + ", progress=" + this.f224344f + ", comp=" + this.f224345g + ')';
    }
}
