package tq4;

/* loaded from: classes7.dex */
public class ug extends pg implements ng {

    /* renamed from: a */
    public wq4.wg f366672a = new wq4.wg();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        wq4.wg wgVar = (wq4.wg) new wq4.wg().parseFrom(bArr);
        this.f366672a = wgVar;
        qg.b(this, wgVar.getBaseResponse());
        return this.f366672a.getBaseResponse().f403044d;
    }
}
