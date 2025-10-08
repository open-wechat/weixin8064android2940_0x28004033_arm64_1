package xb3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.wechat.aff.newlife.AffNewLifeActionManagerBase;
import com.tencent.wechat.aff.newlife.NewLifeActionPlatformProto;
import com.tencent.wechat.aff.newlife.NewLifeActionResponse;
import kotlin.jvm.internal.o;
import nt0.kc;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: a */
    public final a f422212a;

    /* renamed from: b */
    public final AffNewLifeActionManagerBase.Callback f422213b;

    /* renamed from: c */
    public boolean f422214c;

    public d(a handler, AffNewLifeActionManagerBase.Callback callback) {
        o.g(handler, "handler");
        this.f422212a = handler;
        this.f422213b = callback;
    }

    public static /* synthetic */ void b(d dVar, com.tencent.mm.protobuf.f fVar, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callback");
        }
        if ((i17 & 1) != 0) {
            fVar = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        if ((i17 & 4) != 0) {
            str = "";
        }
        dVar.a(fVar, i16, str);
    }

    public void a(com.tencent.mm.protobuf.f fVar, int i16, String errMsg) {
        o.g(errMsg, "errMsg");
        if (this.f422214c) {
            String str = z.f182616a;
            return;
        }
        NewLifeActionResponse newLifeActionResponseNewBuilder = NewLifeActionResponse.newBuilder();
        a aVar = this.f422212a;
        newLifeActionResponseNewBuilder.cmdId = aVar.f422205a;
        newLifeActionResponseNewBuilder.errCode = i16;
        newLifeActionResponseNewBuilder.errMsg = errMsg;
        if (fVar != null) {
            newLifeActionResponseNewBuilder.proto = NewLifeActionPlatformProto.newBuilder().setByteArray(com.tencent.mm.protobuf.g.b(fVar.toByteArray())).build();
        }
        AffNewLifeActionManagerBase.Callback callback = this.f422213b;
        if (callback != null) {
            callback.onDoActionComplete(aVar.f422206b, newLifeActionResponseNewBuilder.build());
        }
        aVar.getClass();
        this.f422214c = true;
        m2.j("MicroMsg.NewLife.NewLifeAffAsyncCallback", "taskId:" + aVar.f422206b + " cmdId:" + aVar.f422205a + " cost:" + (kc.c() - aVar.f422207c), null);
    }
}
