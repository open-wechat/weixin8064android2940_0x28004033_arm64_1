package c22;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.a51;

/* loaded from: classes2.dex */
public final class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f19098d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f19099e;

    public c(String shortUrl) {
        kotlin.jvm.internal.o.g(shortUrl, "shortUrl");
        a51 a51Var = new a51();
        a51Var.set(1, i4.f235504a.a(6277));
        a51Var.set(7, shortUrl);
        this.f19098d = b.f19096u.a(a51Var);
        m2.j("NetSceneFinderGetTopicInfo", "[init] shortUrl:".concat(shortUrl), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f19099e = u0Var;
        return dispatch(sVar, this.f19098d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6277;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("NetSceneFinderGetTopicInfo", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        u0 u0Var = this.f19099e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
