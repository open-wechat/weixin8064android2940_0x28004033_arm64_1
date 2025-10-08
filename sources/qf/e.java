package qf;

import com.tencent.maas.camstudio.frame.Plane;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class e implements Plane {

    /* renamed from: a, reason: collision with root package name */
    public final int f336402a;

    /* renamed from: b, reason: collision with root package name */
    public final int f336403b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f336404c;

    public e(int i16, int i17, ByteBuffer byteBuffer) {
        this.f336402a = i16;
        this.f336403b = i17;
        this.f336404c = byteBuffer;
    }

    @Override // com.tencent.maas.camstudio.frame.Plane
    public ByteBuffer getBuffer() {
        return this.f336404c;
    }

    @Override // com.tencent.maas.camstudio.frame.Plane
    public int getPixelStride() {
        return this.f336403b;
    }

    @Override // com.tencent.maas.camstudio.frame.Plane
    public int getRowStride() {
        return this.f336402a;
    }
}
