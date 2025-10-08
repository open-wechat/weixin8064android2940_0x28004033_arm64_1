package tq4;

import wq4.pk4;

/* loaded from: classes9.dex */
public class mh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final pk4 f366637a = new pk4();

    @Override // tq4.og
    public int getCmdId() {
        return 121;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 138;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        return this.f366637a.toByteArray();
    }
}
