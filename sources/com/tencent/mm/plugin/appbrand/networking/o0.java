package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;
import wq4.mo3;

/* loaded from: classes8.dex */
public class o0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f81140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f81141b;

    public o0(p0 p0Var, e65.b bVar) {
        this.f81141b = p0Var;
        this.f81140a = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        p pVar;
        m2.j("MicroMsg.WxaCgiServiceWC", "syncPipeline cgi[%s] errType[%d] errCode[%d] errMsg[%s]", this.f81141b.f81147b, Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        boolean z16 = fVar instanceof mo3;
        e65.b bVar = this.f81140a;
        if (!z16) {
            bVar.a(new Exception(String.format(Locale.ENGLISH, "Invalid ResponseProtoBuf, %d %d %s", Integer.valueOf(i16), Integer.valueOf(i17), str)));
            return;
        }
        boolean zA = ha1.a.a(i16, i17, fVar);
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        if (zA) {
            bVar.c(nVar.f66604a);
            return;
        }
        switch (i16) {
            case 0:
            case 4:
                pVar = new p(o.SERVER, i17, str, nVar.f66604a);
                break;
            case 1:
            case 2:
            case 7:
            case 8:
                pVar = new p(o.NETWORK, i17, str, null);
                break;
            case 3:
            default:
                pVar = new p(o.SEND, i17, str, null);
                break;
            case 5:
                pVar = new p(o.DECODE, i17, str, null);
                break;
            case 6:
                pVar = new p(o.ENCODE, i17, str, null);
                break;
        }
        bVar.a(pVar);
    }
}
