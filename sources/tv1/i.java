package tv1;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.exdevice.model.l3;
import java.lang.ref.WeakReference;
import wq4.p80;
import wq4.q80;

/* loaded from: classes7.dex */
public class i extends lv1.a {

    /* renamed from: f, reason: collision with root package name */
    public final String f367165f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f367166g;

    public i(String str, lv1.b bVar) {
        this.f367165f = str;
        this.f367166g = new WeakReference(bVar);
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f L() {
        return new p80();
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f M() {
        return new q80();
    }

    @Override // lv1.a
    public void N(com.tencent.mm.protobuf.f fVar) {
        ((p80) fVar).f407183d = this.f367165f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1792;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmoc-bin/hardware/delfollow";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        if (i17 == 0 && i18 == 0) {
            l3.sa().G0(this.f367165f);
        }
        lv1.b bVar = (lv1.b) this.f367166g.get();
        if (bVar != null) {
            bVar.a(i17, i18, str, this);
        }
    }
}
