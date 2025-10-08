package am0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public volatile j f4314a;

    /* renamed from: b, reason: collision with root package name */
    public volatile j f4315b;

    /* renamed from: c, reason: collision with root package name */
    public volatile j f4316c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f4317d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f4318e;

    public k(j surfaceSize, j cameraSize, j outputSize, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        surfaceSize = (i17 & 1) != 0 ? new j(0, 0) : surfaceSize;
        cameraSize = (i17 & 2) != 0 ? new j(0, 0) : cameraSize;
        outputSize = (i17 & 4) != 0 ? new j(0, 0) : outputSize;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        z16 = (i17 & 16) != 0 ? false : z16;
        o.g(surfaceSize, "surfaceSize");
        o.g(cameraSize, "cameraSize");
        o.g(outputSize, "outputSize");
        this.f4314a = surfaceSize;
        this.f4315b = cameraSize;
        this.f4316c = outputSize;
        this.f4317d = i16;
        this.f4318e = z16;
    }

    public final void a() {
        m2.j("MicroMsg.Camera.CameraKitModel", "updateOutputSize before >> origin >> " + this, null);
        j jVar = this.f4314a;
        boolean z16 = false;
        if (jVar.f4312a > 0 && jVar.f4313b > 0) {
            j jVar2 = this.f4315b;
            if (jVar2.f4312a > 0 && jVar2.f4313b > 0) {
                z16 = true;
            }
            if (z16) {
                if (this.f4317d == 90 || this.f4317d == 270) {
                    if (1 / this.f4315b.a() > this.f4314a.a()) {
                        this.f4316c.f4312a = this.f4315b.f4313b;
                        this.f4316c.f4313b = (int) (this.f4316c.f4312a * this.f4314a.a());
                    } else {
                        this.f4316c.f4313b = this.f4315b.f4312a;
                        this.f4316c.f4312a = (int) (this.f4316c.f4313b / this.f4314a.a());
                    }
                } else if (this.f4315b.a() > this.f4314a.a()) {
                    this.f4316c.f4312a = this.f4315b.f4312a;
                    this.f4316c.f4313b = (int) (this.f4316c.f4312a * this.f4314a.a());
                } else {
                    this.f4316c.f4313b = this.f4315b.f4313b;
                    this.f4316c.f4312a = (int) (this.f4316c.f4313b / this.f4314a.a());
                }
            }
        }
        m2.j("MicroMsg.Camera.CameraKitModel", "updateOutputSize after >>  " + this, null);
    }

    public final boolean b(int i16, int i17) {
        m2.j("MicroMsg.Camera.CameraKitModel", "updateSurfaceSize >> param: " + i16 + ' ' + i17 + " origin >> " + this, null);
        if (this.f4314a.f4312a == i16 && this.f4314a.f4313b == i17) {
            return false;
        }
        this.f4314a.f4312a = i16;
        this.f4314a.f4313b = i17;
        a();
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return o.b(this.f4314a, kVar.f4314a) && o.b(this.f4315b, kVar.f4315b) && o.b(this.f4316c, kVar.f4316c) && this.f4317d == kVar.f4317d && this.f4318e == kVar.f4318e;
    }

    public int hashCode() {
        return (((((((this.f4314a.hashCode() * 31) + this.f4315b.hashCode()) * 31) + this.f4316c.hashCode()) * 31) + Integer.hashCode(this.f4317d)) * 31) + Boolean.hashCode(this.f4318e);
    }

    public String toString() {
        return "surfaceSize: " + this.f4314a + " cameraSize: " + this.f4315b + " outputSize: " + this.f4316c + " preview: " + this.f4317d + " mirror: " + this.f4318e;
    }
}
