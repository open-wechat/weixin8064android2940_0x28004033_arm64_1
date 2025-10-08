package tq4;

/* loaded from: classes4.dex */
public class sg extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public wq4.eg f366667a = new wq4.eg();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        wq4.eg egVar = (wq4.eg) new wq4.eg().parseFrom(bArr);
        this.f366667a = egVar;
        return egVar.f398185d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000312;
    }

    @Override // tq4.pg, tq4.ng
    public boolean isRawData() {
        return true;
    }
}
