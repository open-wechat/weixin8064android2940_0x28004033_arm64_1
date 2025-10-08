package ub0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.AffNewLifeSyncManager;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f371779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f371781f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f371782g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(boolean z16, int i16, int i17, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f371779d = z16;
        this.f371780e = i16;
        this.f371781f = i17;
        this.f371782g = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f371779d, this.f371780e, this.f371781f, this.f371782g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f371779d;
        int i16 = this.f371781f;
        int i17 = this.f371780e;
        if (z16) {
            AffNewLifeSyncManager.getInstance().doSyncWithConfig(9, i17, i16);
        } else {
            byte[] bArr = this.f371782g;
            com.tencent.mm.protobuf.g gVar = bArr != null ? new com.tencent.mm.protobuf.g(bArr, 0, bArr.length) : null;
            String strI = gVar != null ? gVar.i() : null;
            if (strI == null) {
                strI = "";
            }
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "nativeSync, contextBuffer String: ".concat(strI), null);
            AffNewLifeSyncManager.getInstance().doSync(9, i17, strI, i16);
        }
        return f0.f319900a;
    }
}
