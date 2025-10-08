package tq4;

import wq4.vi4;

/* loaded from: classes4.dex */
public class kh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public vi4 f366619a = new vi4();

    @Override // tq4.og
    public int getCmdId() {
        return 27;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 139;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        this.f366619a.setBaseRequest(qg.a(this));
        return this.f366619a.toByteArray();
    }
}
