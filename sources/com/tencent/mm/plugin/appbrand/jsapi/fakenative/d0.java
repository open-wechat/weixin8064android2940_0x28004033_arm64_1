package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.io.IOException;
import wq4.b27;
import wq4.hv3;
import wq4.qj;

/* loaded from: classes8.dex */
public class d0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f76171a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f76172b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76173c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76174d;

    public d0(i0 i0Var, boolean z16, String str, String str2) {
        this.f76171a = i0Var;
        this.f76172b = z16;
        this.f76173c = str;
        this.f76174d = str2;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        qj qjVar;
        boolean z16;
        boolean z17 = this.f76172b;
        i0 i0Var = this.f76171a;
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof hv3)) {
            m2.e("MicroMsg.OpenBusinessViewUtil", "fetchBusinessAppInfoFromService, request fail errType\uff1a%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (i0Var == null || !z17) {
                return;
            }
            i0Var.b(i17, str, false, null);
            return;
        }
        hv3 hv3Var = (hv3) fVar;
        m2.j("MicroMsg.OpenBusinessViewUtil", "fetchBusinessAppInfoFromService, request success, appId:%s, path:%s", hv3Var.f401089d, hv3Var.f401090e);
        if (i0Var != null && z17) {
            b27 b27Var = hv3Var.f401095m;
            if (b27Var != null) {
                qj qjVar2 = b27Var.f395262e;
                z16 = b27Var.f395261d;
                qjVar = qjVar2;
            } else {
                qjVar = null;
                z16 = false;
            }
            if (!hv3Var.f401092g || x8.K0(hv3Var.f401094i)) {
                this.f76171a.a(hv3Var.f401089d, hv3Var.f401090e, hv3Var.f401091f, z16, qjVar);
            } else {
                this.f76171a.a(hv3Var.f401089d, hv3Var.f401094i + "?" + this.f76173c, hv3Var.f401091f, z16, qjVar);
            }
        }
        String str2 = this.f76174d;
        m2.j("MicroMsg.OpenBusinessViewUtil", "parseBusinessAppInfoResp cacheKey:%s, appId:%s, path:%s, need_cache:%b, cache_duration:%d, can_use_transparent_background:%b, path_and_query:%s", str2, hv3Var.f401089d, hv3Var.f401094i, Boolean.valueOf(hv3Var.f401092g), Integer.valueOf(hv3Var.f401093h), Boolean.valueOf(hv3Var.f401091f), hv3Var.f401090e);
        if (!hv3Var.f401092g) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "delete cache", null);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(str2), j0.class, new b0());
            return;
        }
        m2.j("MicroMsg.OpenBusinessViewUtil", "update cache", null);
        OpenBusinessViewUtil$BusinessAppInfoParcel openBusinessViewUtil$BusinessAppInfoParcel = new OpenBusinessViewUtil$BusinessAppInfoParcel();
        openBusinessViewUtil$BusinessAppInfoParcel.f76116e = hv3Var.f401093h;
        openBusinessViewUtil$BusinessAppInfoParcel.f76115d = str2;
        try {
            openBusinessViewUtil$BusinessAppInfoParcel.f76118g = hv3Var.toByteArray();
        } catch (IOException e16) {
            m2.n("MicroMsg.OpenBusinessViewUtil", e16, "parse resp to ByteArray", new Object[0]);
        }
        openBusinessViewUtil$BusinessAppInfoParcel.f76117f = x8.i1();
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, openBusinessViewUtil$BusinessAppInfoParcel, k0.class, new c0());
    }
}
