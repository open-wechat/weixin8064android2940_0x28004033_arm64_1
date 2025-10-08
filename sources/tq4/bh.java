package tq4;

import wq4.iz;

/* loaded from: classes4.dex */
public class bh extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public final iz f366583a = new iz();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        iz izVar = this.f366583a;
        izVar.parseFrom(bArr);
        return izVar.BaseResponse.f403044d;
    }
}
