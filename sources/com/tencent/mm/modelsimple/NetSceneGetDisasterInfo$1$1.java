package com.tencent.mm.modelsimple;

import com.tencent.mm.autogen.events.APPHasInitEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
class NetSceneGetDisasterInfo$1$1 extends IListener<APPHasInitEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f67139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f67140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetSceneGetDisasterInfo$1$1(m0 m0Var, androidx.lifecycle.y yVar, String str, String str2) {
        super(yVar);
        this.f67140f = m0Var;
        this.f67138d = str;
        this.f67139e = str2;
        this.__eventId = -1206899071;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        m0 m0Var = this.f67140f;
        m0Var.f67229f.f67238g.dead();
        m0Var.f67229f.f67238g = null;
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdize NetSceneGetDisasterInfo onGYNetEnd manualauthSucc showtony after 5s[%b]", Boolean.valueOf(a3.f181962c));
        x3.i(new l0(this), 5000L);
        return true;
    }
}
