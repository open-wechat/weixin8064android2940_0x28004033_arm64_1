package nv1;

import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import lv1.b;
import wq4.d50;
import wq4.e50;

/* loaded from: classes4.dex */
public class a extends lv1.a {

    /* renamed from: f */
    public final String f314796f;

    /* renamed from: g */
    public final String f314797g;

    /* renamed from: h */
    public final String f314798h;

    /* renamed from: i */
    public final String f314799i;

    /* renamed from: m */
    public final WeakReference f314800m;

    public a(String str, String str2, String str3, String str4, b bVar) {
        boolean z16 = x8.f182599a;
        this.f314796f = str == null ? "" : str;
        this.f314797g = str2 == null ? "" : str2;
        this.f314798h = str3 == null ? "" : str3;
        this.f314799i = str4 == null ? "" : str4;
        this.f314800m = new WeakReference(bVar);
    }

    @Override // lv1.a
    public f L() {
        return new d50();
    }

    @Override // lv1.a
    public f M() {
        return new e50();
    }

    @Override // lv1.a
    public void N(f fVar) {
        d50 d50Var = (d50) fVar;
        d50Var.f397127d = this.f314796f;
        d50Var.f397128e = this.f314797g;
        d50Var.f397129f = this.f314798h;
        d50Var.f397130g = this.f314799i;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1799;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmoc-bin/hardware/mydevice/connectedrouter";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        v0Var.toString();
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        b bVar = (b) this.f314800m.get();
        if (bVar != null) {
            bVar.a(i17, i18, str, this);
        }
    }
}
