package sm2;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import qp2.u;
import wq4.k72;

/* loaded from: classes2.dex */
public final class p extends u {

    /* renamed from: g, reason: collision with root package name */
    public final FinderItem f357491g;

    /* renamed from: h, reason: collision with root package name */
    public final k72 f357492h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f357493i;

    /* renamed from: m, reason: collision with root package name */
    public u0 f357494m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderObject f357495n;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p(com.tencent.mm.plugin.finder.storage.FinderItem r18, wq4.k72 r19, wq4.al2 r20, int r21, kotlin.jvm.internal.i r22) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sm2.p.<init>(com.tencent.mm.plugin.finder.storage.FinderItem, wq4.k72, wq4.al2, int, kotlin.jvm.internal.i):void");
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f357494m = u0Var;
        return dispatch(sVar, this.f357493i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6649;
    }

    @Override // qp2.u, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("Finder.NetSceneFinderDraftPost", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        u0 u0Var = this.f357494m;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
