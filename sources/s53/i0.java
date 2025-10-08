package s53;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes7.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public int f351958a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f351959b;

    /* renamed from: c, reason: collision with root package name */
    public long f351960c;

    /* renamed from: d, reason: collision with root package name */
    public int f351961d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f351962e;

    /* renamed from: f, reason: collision with root package name */
    public int f351963f;

    /* renamed from: g, reason: collision with root package name */
    public long f351964g;

    /* renamed from: h, reason: collision with root package name */
    public String f351965h;

    /* renamed from: i, reason: collision with root package name */
    public String f351966i;

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.protobuf.f f351967j;

    public i0(int i16) {
        this.f351961d = i16;
    }

    public byte[] a() {
        com.tencent.mm.protobuf.f fVar;
        if (this.f351962e == null && (fVar = this.f351967j) != null) {
            try {
                this.f351962e = fVar.toByteArray();
            } catch (IOException e16) {
                m2.e("MicroMsg.OpLog.Operation", "summeroplog Operation toByteArray err: " + e16.getMessage(), null);
            }
        }
        return this.f351962e;
    }

    public int b() {
        return this.f351961d;
    }
}
