package com.tencent.mm.plugin.webview.permission;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sz2;

/* loaded from: classes6.dex */
public class g implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public boolean f173357a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f173358b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f173359c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f173360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f173361e;

    public g(d dVar, String str, int i16, a aVar) {
        this.f173361e = dVar;
        this.f173358b = str;
        this.f173359c = i16;
        this.f173360d = aVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        if (this.f173357a) {
            m2.e("MicroMsg.LuggageGetA8Key", "ipcGetA8Key callbackCalled", null);
            g0.INSTANCE.idkeyStat(1653L, 13L, 1L, false);
            return;
        }
        this.f173357a = true;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        d dVar = this.f173361e;
        m2.j("MicroMsg.LuggageGetA8Key", "ipcGetA8Key errType:%d, errCode:%d, errMsg:%s, destroyCalled:%b", numValueOf, numValueOf2, str, Boolean.valueOf(dVar.f173342p));
        dVar.f173327a.remove(this.f173358b);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (!(fVar instanceof sz2)) {
            d.a(this.f173361e, this.f173358b, this.f173359c, i16, i17, str, null, this.f173360d);
            m2.e("MicroMsg.LuggageGetA8Key", "ipcGetA8Key call back resp is null", null);
        } else {
            d.a(this.f173361e, this.f173358b, this.f173359c, i16, i17, str, (sz2) fVar, this.f173360d);
        }
    }
}
