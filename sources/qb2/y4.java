package qb2;

import wq4.ac1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class y4 extends g4 implements id {

    /* renamed from: b, reason: collision with root package name */
    public boolean f335152b;

    /* renamed from: c, reason: collision with root package name */
    public int f335153c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f335154d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f335155e;

    /* renamed from: f, reason: collision with root package name */
    public String f335156f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20124) {
            return null;
        }
        ac1 ac1Var = new ac1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            return null;
        }
        try {
            ac1Var.parseFrom(bArrG);
            return ac1Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            return null;
        }
    }

    @Override // qb2.kd
    public void b(boolean z16) {
        this.f335152b = z16;
    }

    @Override // qb2.id
    public void c(boolean z16) {
        this.f335154d = z16;
    }

    @Override // qb2.id
    public boolean f() {
        return this.f335155e;
    }

    @Override // qb2.id
    public boolean n() {
        return this.f335154d;
    }

    @Override // qb2.id
    public int q() {
        return this.f335153c;
    }

    @Override // qb2.id
    public void u(int i16) {
        this.f335153c = i16;
    }

    @Override // qb2.kd
    public boolean y() {
        return this.f335152b;
    }

    @Override // qb2.id
    public void z(boolean z16) {
        this.f335155e = z16;
    }
}
