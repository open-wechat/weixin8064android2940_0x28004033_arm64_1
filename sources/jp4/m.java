package jp4;

import com.tencent.mm.pluginsdk.model.app.y3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class m implements y3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i8 f281868a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f281869b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ us4.n f281870c;

    public m(i8 i8Var, o oVar, us4.n nVar) {
        this.f281868a = i8Var;
        this.f281869b = oVar;
        this.f281870c = nVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.y3
    public final void a(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("NetSceneSendAppMsgForCdn, msgId:");
        i8 i8Var = this.f281868a;
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        m2.j("MicroMsg.SendFilePPC.SendFileAppMsgForCdnPPC", sb6.toString(), null);
        o oVar = this.f281869b;
        oVar.f281880e = i17;
        oVar.f281881f = i16;
        this.f281870c.a(null);
    }
}
