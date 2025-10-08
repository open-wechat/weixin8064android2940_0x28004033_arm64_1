package j82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.kw1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final xa1 f278516a;

    /* renamed from: b, reason: collision with root package name */
    public Long f278517b;

    /* renamed from: c, reason: collision with root package name */
    public final kw1 f278518c;

    /* renamed from: d, reason: collision with root package name */
    public long f278519d;

    public a(xa1 msg) {
        o.g(msg, "msg");
        this.f278516a = msg;
        kw1 kw1Var = null;
        if (msg.getInteger(1) == 20096) {
            kw1 kw1Var2 = new kw1();
            com.tencent.mm.protobuf.g byteString = msg.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    kw1Var2.parseFrom(bArrG);
                    kw1Var = kw1Var2;
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
        }
        this.f278518c = kw1Var;
    }

    @Override // j82.f
    public void a(long j16) {
        this.f278519d = j16;
    }

    @Override // j82.f
    public e b() {
        return e.f278529f;
    }

    @Override // j82.f
    public long c() {
        return this.f278519d;
    }

    @Override // j82.f
    public d priority() {
        return d.f278524d;
    }
}
